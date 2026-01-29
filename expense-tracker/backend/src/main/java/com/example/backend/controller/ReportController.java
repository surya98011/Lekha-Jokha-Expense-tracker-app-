package com.example.backend.controller; // Defines the package for report-related controllers

import com.example.backend.service.PdfReportService; // Imports the PdfReportService for generating PDF files
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.core.io.InputStreamResource; // Imports InputStreamResource for returning file streams
import org.springframework.http.HttpHeaders; // Imports HttpHeaders for setting response headers
import org.springframework.http.MediaType; // Imports MediaType for setting content types (like PDF)
import org.springframework.http.ResponseEntity; // Imports ResponseEntity for HTTP status and body control
import org.springframework.web.bind.annotation.*; // Imports Spring Web annotations

import java.io.ByteArrayInputStream; // Imports ByteArrayInputStream for handling binary stream data
import java.time.LocalDate; // Imports LocalDate for date parsing and handling

@RestController // Marks this class as a REST controller
@RequestMapping("/api/reports") // Base URL mapping for report endpoints
@CrossOrigin(origins = "http://localhost:4200") // CORS configuration for Angular frontend
public class ReportController { // Declares the ReportController class

    @Autowired // Automatically injects the PdfReportService bean
    private PdfReportService pdfReportService; // Service that generates the actual PDF report

    @GetMapping("/pdf") // Maps GET requests for /api/reports/pdf
    public ResponseEntity<InputStreamResource> generatePdfReport( // Method to generate and return a PDF report
            @RequestHeader("X-User-ID") Long userId, // Retrieves the user ID from the request header
            @RequestParam("startDate") String startDate, // Retrieves the start date from query parameters
            @RequestParam("endDate") String endDate) { // Retrieves the end date from query parameters

        LocalDate start = LocalDate.parse(startDate); // Parses the start date string into a LocalDate object
        LocalDate end = LocalDate.parse(endDate); // Parses the end date string into a LocalDate object

        ByteArrayInputStream bis = pdfReportService.generateMonthlyReport(userId, start, end); // Calls the service to
                                                                                               // generate the PDF as a
                                                                                               // byte stream

        HttpHeaders headers = new HttpHeaders(); // Initializes HTTP headers for the response
        headers.add("Content-Disposition", "inline; filename=report.pdf"); // Sets the header to display the PDF inline
                                                                           // in the browser

        return ResponseEntity // Builds and returns the HTTP response
                .ok() // Sets the status to 200 OK
                .headers(headers) // Sets the custom headers (content-disposition)
                .contentType(MediaType.APPLICATION_PDF) // Sets the content type to PDF
                .body(new InputStreamResource(bis)); // Attaches the PDF byte stream as the response body
    }
}
