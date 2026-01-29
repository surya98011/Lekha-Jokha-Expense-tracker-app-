package com.example.backend.service; // Defines the package for PDF generation logic

import com.lowagie.text.*; // Imports core OpenPDF text classes (Paragraph, Font, etc.)
import com.lowagie.text.pdf.PdfPTable; // Imports PdfPTable for structured tabular data in PDF
import com.lowagie.text.pdf.PdfWriter; // Imports PdfWriter to bridge the Document and output stream
import com.example.backend.model.Expense; // Imports Expense model for report data
import com.example.backend.model.Income; // Imports Income model for report data
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.stereotype.Service; // Marks this class as a Spring Service component

import java.awt.Color; // Imports Color class for text styling
import java.io.ByteArrayInputStream; // Imports ByteArrayInputStream to return the PDF as readable stream
import java.io.ByteArrayOutputStream; // Imports ByteArrayOutputStream to hold the PDF bytes in memory
import java.time.LocalDate; // Imports LocalDate for date-based filtering
import java.util.List; // Imports List for handling collections of transctions

@Service // Tells Spring to manage this class as a service bean
public class PdfReportService { // Declares the PdfReportService class

    @Autowired // Injects the IncomeService bean automatically
    private IncomeService incomeService; // Service used to fetch income records for the report

    @Autowired // Injects the ExpenseService bean automatically
    private ExpenseService expenseService; // Service used to fetch expense records for the report

    public ByteArrayInputStream generateMonthlyReport(Long userId, LocalDate startDate, LocalDate endDate) { // Method
                                                                                                             // to
                                                                                                             // generate
                                                                                                             // a PDF
                                                                                                             // report
                                                                                                             // for a
                                                                                                             // user
        Document document = new Document(); // Creates a new OpenPDF Document instance
        ByteArrayOutputStream out = new ByteArrayOutputStream(); // Initializes a buffer to store the PDF bytes

        try { // Wraps PDF generation in a try-catch for DocumentExceptions
            PdfWriter.getInstance(document, out); // Connects the document to the output stream via PdfWriter
            document.open(); // Opens the document to start adding content

            // Title section
            Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, Color.BLUE); // Defines a large bold blue
                                                                                         // font for the title
            Paragraph title = new Paragraph("Lekha Jokha - Financial Report", font); // Creates the report title
                                                                                     // paragraph
            title.setAlignment(Element.ALIGN_CENTER); // Centers the title on the page
            document.add(title); // Adds the title paragraph to the document

            document.add(new Paragraph(" ")); // Adds an empty line for spacing
            document.add(new Paragraph("Report Period: " + startDate + " to " + endDate)); // Adds the date range
                                                                                           // information
            document.add(new Paragraph(" ")); // Adds another empty line

            // Income Table section
            document.add(new Paragraph("Income", FontFactory.getFont(FontFactory.HELVETICA_BOLD))); // Adds the "Income"
                                                                                                    // heading in bold
            document.add(new Paragraph(" ")); // Adds spacing before the table

            PdfPTable incomeTable = new PdfPTable(3); // Creates a table with 3 columns (Date, Source, Amount)
            incomeTable.setWidthPercentage(100); // Makes the table span the full width of the page
            incomeTable.addCell("Date"); // Adds header cell for Date
            incomeTable.addCell("Source"); // Adds header cell for Source
            incomeTable.addCell("Amount"); // Adds header cell for Amount

            List<Income> incomes = incomeService.getIncomesByDateRange(userId, startDate, endDate); // Fetches income
                                                                                                    // data within the
                                                                                                    // range
            for (Income income : incomes) { // Iterates through each income record
                incomeTable.addCell(income.getDate().toString()); // Adds the income date to the table
                incomeTable.addCell(income.getSource()); // Adds the income source name to the table
                incomeTable.addCell(income.getAmount().toString()); // Adds the income value to the table
            }
            document.add(incomeTable); // Adds the completed income table to the document

            document.add(new Paragraph(" ")); // Adds spacing between tables

            // Expense Table section
            document.add(new Paragraph("Expenses", FontFactory.getFont(FontFactory.HELVETICA_BOLD))); // Adds the
                                                                                                      // "Expenses"
                                                                                                      // heading in bold
            document.add(new Paragraph(" ")); // Adds spacing before the table

            PdfPTable expenseTable = new PdfPTable(4); // Creates a table with 4 columns (Date, Description, Category,
                                                       // Amount)
            expenseTable.setWidthPercentage(100); // Makes the table span the full width
            expenseTable.addCell("Date"); // Adds header cell for Date
            expenseTable.addCell("Description"); // Adds header cell for Description
            expenseTable.addCell("Category"); // Adds header cell for Category
            expenseTable.addCell("Amount"); // Adds header cell for Amount

            List<Expense> expenses = expenseService.getExpensesByDateRange(userId, startDate, endDate); // Fetches
                                                                                                        // expense data
                                                                                                        // within the
                                                                                                        // range
            for (Expense expense : expenses) { // Iterates through each expense record
                expenseTable.addCell(expense.getDate().toString()); // Adds the expense date to the table
                expenseTable.addCell(expense.getDescription()); // Adds the expense description to the table
                expenseTable.addCell(expense.getCategory() != null ? expense.getCategory().getName() : "-"); // Adds
                                                                                                             // category
                                                                                                             // name or
                                                                                                             // "-" if
                                                                                                             // null
                expenseTable.addCell(expense.getAmount().toString()); // Adds the expense value to the table
            }
            document.add(expenseTable); // Adds the completed expense table to the document

            document.close(); // Closes the document to finalize the PDF stream

        } catch (DocumentException ex) { // Catches exceptions related to document construction
            throw new RuntimeException("Error occurred: " + ex); // Rethrows as a runtime exception with context
        }

        return new ByteArrayInputStream(out.toByteArray()); // Returns the generated PDF bytes as an input stream
    }
}
