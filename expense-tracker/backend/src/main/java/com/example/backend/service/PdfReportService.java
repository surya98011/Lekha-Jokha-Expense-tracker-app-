package com.example.backend.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.example.backend.model.Expense;
import com.example.backend.model.Income;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.List;

@Service
public class PdfReportService {

    @Autowired
    private IncomeService incomeService;

    @Autowired
    private ExpenseService expenseService;

    public ByteArrayInputStream generateMonthlyReport(Long userId, LocalDate startDate, LocalDate endDate) {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Title
            Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, Color.BLUE);
            Paragraph title = new Paragraph("Lekha Jokha - Financial Report", font);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Report Period: " + startDate + " to " + endDate));
            document.add(new Paragraph(" "));

            // Income Table
            document.add(new Paragraph("Income", FontFactory.getFont(FontFactory.HELVETICA_BOLD)));
            document.add(new Paragraph(" "));

            PdfPTable incomeTable = new PdfPTable(3);
            incomeTable.setWidthPercentage(100);
            incomeTable.addCell("Date");
            incomeTable.addCell("Source");
            incomeTable.addCell("Amount");

            List<Income> incomes = incomeService.getIncomesByDateRange(userId, startDate, endDate);
            for (Income income : incomes) {
                incomeTable.addCell(income.getDate().toString());
                incomeTable.addCell(income.getSource());
                incomeTable.addCell(income.getAmount().toString());
            }
            document.add(incomeTable);

            document.add(new Paragraph(" "));

            // Expense Table
            document.add(new Paragraph("Expenses", FontFactory.getFont(FontFactory.HELVETICA_BOLD)));
            document.add(new Paragraph(" "));

            PdfPTable expenseTable = new PdfPTable(4);
            expenseTable.setWidthPercentage(100);
            expenseTable.addCell("Date");
            expenseTable.addCell("Description");
            expenseTable.addCell("Category");
            expenseTable.addCell("Amount");

            List<Expense> expenses = expenseService.getExpensesByDateRange(userId, startDate, endDate);
            for (Expense expense : expenses) {
                expenseTable.addCell(expense.getDate().toString());
                expenseTable.addCell(expense.getDescription());
                expenseTable.addCell(expense.getCategory() != null ? expense.getCategory().getName() : "-");
                expenseTable.addCell(expense.getAmount().toString());
            }
            document.add(expenseTable);

            document.close();

        } catch (DocumentException ex) {
            throw new RuntimeException("Error occurred: " + ex);
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
