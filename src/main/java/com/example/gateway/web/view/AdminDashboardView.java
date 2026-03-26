package com.example.gateway.web.view;

import java.util.List;

public record AdminDashboardView(
        long deviceCount,
        long runningTaskCount,
        List<String> latestErrors
) {
}
