package com.example.demo.Reports;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v2/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping(
            value = "/transaction/pdf/{accNum}",
            produces = MediaType.APPLICATION_PDF_VALUE
    )
    public ResponseEntity<byte[]> transactionReport(
            @PathVariable String accNum
    ) throws Exception {

        byte[] pdf =
                reportService
                        .transactionReport(accNum);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=transaction_report.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @GetMapping(
            value = "/transaction/excel/{accNum}",
            produces =
                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
    )
    public ResponseEntity<byte[]> transactionExcelReport(
            @PathVariable String accNum
    ) throws Exception {

        byte[] excel =
                reportService.transactionExcelReport(accNum);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=transaction_report.xlsx"
                )
                .body(excel);
    }
    @GetMapping(
            value = "/transaction/excel/fdreport",
            produces =
                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
    )
    public ResponseEntity<byte[]> fdExcelReport(

    ) throws Exception {

        byte[] excel =
                reportService
                        .fdExcelReport();

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=FD_Report.xlsx"
                )
                .body(excel);
    }
    @GetMapping(
            value = "/transaction/pdf/fdreport",
            produces = MediaType.APPLICATION_PDF_VALUE
    )
    public ResponseEntity<byte[]> transactionReport(

    ) throws Exception {

        byte[] pdf =
                reportService
                        .fdPdfReport();

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=FD_Report.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @GetMapping(
            value = "/statement/excel/{accNum}/{fromDate}/{toDate}",
            produces =
                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
    )
    public ResponseEntity<byte[]> statementExcelReport(
            @PathVariable String accNum,
            @PathVariable LocalDate fromDate,
            @PathVariable LocalDate toDate
    ) throws Exception {

        byte[] excel =
                reportService.statementExcelReport(accNum,fromDate,toDate);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=bankstatement.xlsx"
                )
                .body(excel);
    }
    @GetMapping(
            value = "/statement/pdf/{accNum}/{fromDate}/{toDate}",
            produces = MediaType.APPLICATION_PDF_VALUE
    )
    public ResponseEntity<byte[]> statementPdfReport(
            @PathVariable String accNum,
            @PathVariable LocalDate fromDate,
            @PathVariable LocalDate toDate
    ) throws Exception {

        byte[] pdf =
                reportService
                        .statementPdfReport(accNum,fromDate,toDate);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=bankstatement.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @GetMapping(
            value = "/statement/pdf/{account_number}",
            produces = MediaType.APPLICATION_PDF_VALUE
    )
    public ResponseEntity<byte[]> accStatementPdfReport(
            @PathVariable String account_number
    ) throws Exception {

        byte[] pdf =
                reportService
                        .accStatementPdfReport(account_number);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=AccountStatement.pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @GetMapping(
            value = "/statement/excel/{account_number}",
            produces =
                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
    )
    public ResponseEntity<byte[]> accStatementExcelReport(
            @PathVariable String account_number
    ) throws Exception {

        byte[] excel =
                reportService.accStatementExcelReport(account_number);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=AccountStatement.xlsx"
                )
                .body(excel);
    }
}