package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class ReportController {

    private ReportService reportService;

    @Autowired
    public ReportController(@Qualifier("pdfReportService") ReportService reportService) {
        this.reportService = reportService;
    }

    public void generate() {
        System.out.println("Controller: Starting report generation...");
        reportService.generateReport();
        System.out.println("Controller: Report generation finished.");
    }
}