package com.banglagym.gym.dto;

// Matches the app's DashboardSummary. Money values are whole taka.
public record DashboardSummary(
        int totalMembers,
        int activeMembers,
        int expiredMembers,
        long todaysRevenue,
        long monthlyRevenue,
        int expiringSoonCount,
        int totalTrainers,
        long monthlySalaryExpense,
        long monthlyOperatingExpenses,
        long netProfit
) {}
