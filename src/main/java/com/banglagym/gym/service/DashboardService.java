package com.banglagym.gym.service;

import com.banglagym.gym.dto.DashboardSummary;
import com.banglagym.gym.model.Expense;
import com.banglagym.gym.model.Member;
import com.banglagym.gym.model.PaymentRecord;
import com.banglagym.gym.model.Trainer;
import com.banglagym.gym.repository.ExpenseRepository;
import com.banglagym.gym.repository.MemberRepository;
import com.banglagym.gym.repository.PaymentRepository;
import com.banglagym.gym.repository.TrainerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class DashboardService {

    private final MemberRepository memberRepository;
    private final TrainerRepository trainerRepository;
    private final PaymentRepository paymentRepository;
    private final ExpenseRepository expenseRepository;

    public DashboardService(MemberRepository memberRepository,
                            TrainerRepository trainerRepository,
                            PaymentRepository paymentRepository,
                            ExpenseRepository expenseRepository) {
        this.memberRepository = memberRepository;
        this.trainerRepository = trainerRepository;
        this.paymentRepository = paymentRepository;
        this.expenseRepository = expenseRepository;
    }

    public DashboardSummary summary(Long gymId) {
        LocalDate now = LocalDate.now();
        String today = now.toString();
        String month = now.format(DateTimeFormatter.ofPattern("yyyy-MM"));

        List<Member> members = memberRepository.findByGymId(gymId);
        int totalMembers = members.size();
        int activeMembers = (int) members.stream().filter(m -> "Active".equals(m.getStatus())).count();
        int expiredMembers = (int) members.stream().filter(m -> "Expired".equals(m.getStatus())).count();

        int expiringSoon = 0;
        for (Member m : members) {
            if (!"Active".equals(m.getStatus()) || m.getExpiryDate() == null || m.getExpiryDate().isBlank()) {
                continue;
            }
            try {
                LocalDate exp = LocalDate.parse(m.getExpiryDate());
                if (!exp.isBefore(now) && !exp.isAfter(now.plusDays(3))) {
                    expiringSoon++;
                }
            } catch (Exception ignored) {
                // skip unparseable dates
            }
        }

        List<PaymentRecord> payments = paymentRepository.findByGymId(gymId);
        long todaysRevenue = payments.stream()
                .filter(p -> today.equals(p.getDate()))
                .mapToLong(PaymentRecord::getAmount).sum();
        long monthlyRevenue = payments.stream()
                .filter(p -> p.getDate() != null && p.getDate().startsWith(month))
                .mapToLong(PaymentRecord::getAmount).sum();

        List<Trainer> trainers = trainerRepository.findByGymId(gymId);
        int totalTrainers = trainers.size();
        long salaryExpense = trainers.stream()
                .filter(t -> "Active".equals(t.getStatus()))
                .mapToLong(Trainer::getMonthlySalary).sum();

        List<Expense> expenses = expenseRepository.findByGymIdOrderByDateDesc(gymId);
        long operatingExpenses = expenses.stream()
                .filter(e -> e.getDate() != null && e.getDate().startsWith(month))
                .mapToLong(Expense::getAmount).sum();

        long netProfit = monthlyRevenue - salaryExpense - operatingExpenses;

        return new DashboardSummary(
                totalMembers, activeMembers, expiredMembers,
                todaysRevenue, monthlyRevenue, expiringSoon,
                totalTrainers, salaryExpense, operatingExpenses, netProfit
        );
    }
}
