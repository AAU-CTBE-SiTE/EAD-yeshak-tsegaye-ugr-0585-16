package com.site.reporting_service.controller;

import com.site.reporting_service.service.ReportingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reports")
public class ReportingController {

    private final ReportingService reportingService;

    public ReportingController(ReportingService reportingService) {
        this.reportingService = reportingService;
    }

    // Overall order statistics
    @GetMapping("/overview")
    public Map<String, Object> getOverview() {
        return reportingService.getOverview();
    }

    // Product-wise sales report
    @GetMapping("/products")
    public List<Map<String, Object>> getProductReport() {
        return reportingService.getProductReport();
    }

    // Customer-specific order report
    @GetMapping("/customer/{customerId}")
    public Map<String, Object> getCustomerReport(
            @PathVariable String customerId) {

        return reportingService.getCustomerReport(customerId);
    }
}
