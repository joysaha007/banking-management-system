package com.example.demo.Reports;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class ReportService {

    @Autowired
    private DataSource dataSource;

    public byte[] transactionReport(String accNum) throws Exception {

        InputStream inputStream =
                getClass().getResourceAsStream("/reports/transaction_history.jrxml");

        JasperReport jasperReport =
                JasperCompileManager.compileReport(inputStream);

        Map<String, Object> params = new HashMap<>();
        params.put("acc_num", accNum);

        Connection connection = dataSource.getConnection();

        JasperPrint jasperPrint =
                JasperFillManager.fillReport(jasperReport, params, connection);

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

    public byte[] transactionExcelReport(String accNum) throws Exception {

        InputStream inputStream =
                getClass().getResourceAsStream("/reports/transaction_history.jrxml");

        JasperReport jasperReport =
                JasperCompileManager.compileReport(inputStream);

        Map<String, Object> params = new HashMap<>();
        params.put("acc_num", accNum);

        Connection connection = dataSource.getConnection();

        JasperPrint jasperPrint =
                JasperFillManager.fillReport(jasperReport, params, connection);

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        JRXlsxExporter exporter = new JRXlsxExporter();

        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(out));

        SimpleXlsxReportConfiguration config = new SimpleXlsxReportConfiguration();
        config.setOnePagePerSheet(false);
        config.setDetectCellType(true);
        config.setRemoveEmptySpaceBetweenRows(true);
        config.setWhitePageBackground(false);
        config.setIgnoreGraphics(true);
        config.setCollapseRowSpan(true);
        config.setIgnoreCellBorder(false);

        exporter.setConfiguration(config);
        exporter.exportReport();

        return out.toByteArray();
    }


    public byte[] fdExcelReport() throws Exception {

        InputStream inputStream =
                getClass().getResourceAsStream("/reports/FD_Report.jrxml");

        JasperReport jasperReport =
                JasperCompileManager.compileReport(inputStream);

        Map<String, Object> params = new HashMap<>();


        Connection connection = dataSource.getConnection();

        JasperPrint jasperPrint =
                JasperFillManager.fillReport(jasperReport, params, connection);

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        JRXlsxExporter exporter = new JRXlsxExporter();

        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(out));

        SimpleXlsxReportConfiguration config = new SimpleXlsxReportConfiguration();
        config.setOnePagePerSheet(false);
        config.setDetectCellType(true);
        config.setRemoveEmptySpaceBetweenRows(true);
        config.setWhitePageBackground(false);
        config.setIgnoreGraphics(true);
        config.setCollapseRowSpan(true);
        config.setIgnoreCellBorder(false);

        exporter.setConfiguration(config);
        exporter.exportReport();

        return out.toByteArray();
    }

    public byte[] fdPdfReport() throws Exception {

        InputStream inputStream =
                getClass().getResourceAsStream("/reports/FD_Report.jrxml");

        JasperReport jasperReport =
                JasperCompileManager.compileReport(inputStream);

        Map<String, Object> params = new HashMap<>();


        Connection connection = dataSource.getConnection();

        JasperPrint jasperPrint =
                JasperFillManager.fillReport(jasperReport, params, connection);

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
    public byte[] statementExcelReport(
            String accNum,
            LocalDate fromDate,
            LocalDate toDate
    ) throws Exception {

        InputStream inputStream =
                getClass().getResourceAsStream("/reports/bankstatement.jrxml");

        JasperReport jasperReport =
                JasperCompileManager.compileReport(inputStream);

        Map<String, Object> params = new HashMap<>();

        params.put("acc_num", accNum);
        params.put("from_date", java.sql.Date.valueOf(fromDate));
        params.put("to_date", java.sql.Date.valueOf(toDate));

        Connection connection = dataSource.getConnection();

        JasperPrint jasperPrint =
                JasperFillManager.fillReport(
                        jasperReport,
                        params,
                        connection
                );

        ByteArrayOutputStream byteArrayOutputStream =
                new ByteArrayOutputStream();

        JRXlsxExporter exporter = new JRXlsxExporter();

        exporter.setExporterInput(
                new SimpleExporterInput(jasperPrint)
        );

        exporter.setExporterOutput(
                new SimpleOutputStreamExporterOutput(byteArrayOutputStream)
        );

        SimpleXlsxReportConfiguration configuration =
                new SimpleXlsxReportConfiguration();

        configuration.setOnePagePerSheet(false);
        configuration.setDetectCellType(true);
        configuration.setCollapseRowSpan(false);

        exporter.setConfiguration(configuration);

        exporter.exportReport();

        return byteArrayOutputStream.toByteArray();
    }
    public byte[] statementPdfReport(
            String accNum,
            LocalDate fromDate,
            LocalDate toDate

    ) throws Exception {

        InputStream inputStream =
                getClass().getResourceAsStream("/reports/bankstatement.jrxml");

        JasperReport jasperReport =
                JasperCompileManager.compileReport(inputStream);

        Map<String, Object> params = new HashMap<>();

        params.put("acc_num", accNum);
        params.put("from_date", java.sql.Date.valueOf(fromDate));
        params.put("to_date", java.sql.Date.valueOf(toDate));

        Connection connection = dataSource.getConnection();

        JasperPrint jasperPrint =
                JasperFillManager.fillReport(jasperReport, params, connection);

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
    public byte[] accStatementPdfReport(String account_number) throws Exception {

        InputStream inputStream =
                getClass().getResourceAsStream("/reports/AccountStatement.jrxml");

        JasperReport jasperReport =
                JasperCompileManager.compileReport(inputStream);

        Map<String, Object> params = new HashMap<>();
        params.put("account_number", account_number);

        Connection connection = dataSource.getConnection();

        JasperPrint jasperPrint =
                JasperFillManager.fillReport(jasperReport, params, connection);

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
    public byte[] accStatementExcelReport(String account_number) throws Exception {

        InputStream inputStream =
                getClass().getResourceAsStream("/reports/AccountStatement.jrxml");

        JasperReport jasperReport =
                JasperCompileManager.compileReport(inputStream);

        Map<String, Object> params = new HashMap<>();
        params.put("account_number", account_number);

        Connection connection = dataSource.getConnection();

        JasperPrint jasperPrint =
                JasperFillManager.fillReport(jasperReport, params, connection);

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        JRXlsxExporter exporter = new JRXlsxExporter();

        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(out));

        SimpleXlsxReportConfiguration config = new SimpleXlsxReportConfiguration();
        config.setOnePagePerSheet(false);
        config.setDetectCellType(true);
        config.setRemoveEmptySpaceBetweenRows(true);
        config.setWhitePageBackground(false);
        config.setIgnoreGraphics(true);
        config.setCollapseRowSpan(true);
        config.setIgnoreCellBorder(false);

        exporter.setConfiguration(config);
        exporter.exportReport();

        return out.toByteArray();
    }
}