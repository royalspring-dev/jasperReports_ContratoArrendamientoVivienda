package com.royalspring.app.service;

import com.royalspring.app.entity.RentalContract;
import com.royalspring.app.repository.RentalContractRepository;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RentalContractService {

    private final RentalContractRepository rentalContractRepository;

    @Value("${reports.path:classpath:reports/}")
    private String reportsPath;

    public Page<RentalContract> findAll(Pageable pageable) {
        return rentalContractRepository.findAll(pageable);
    }

    public RentalContract findById(Long id) {
        return rentalContractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental contract not found with id: " + id));
    }

    public byte[] generateRentalContractReport(Long id) throws Exception {
        RentalContract contract = findById(id);

        // Load JRXML file
        InputStream reportStream = getClass().getResourceAsStream("/reports/rental_contract.jrxml");

        if (reportStream == null) {
            throw new RuntimeException("Report template not found");
        }

        // Compile report
        JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

        // Parameters
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("contractId", contract.getId());
        parameters.put("landlord", contract.getLandlord());
        parameters.put("tenant", contract.getTenant());
        parameters.put("address", contract.getAddress());
        parameters.put("rent", contract.getRent());
        parameters.put("paymentDay", contract.getPaymentDay());
        parameters.put("termMonths", contract.getTermMonths());
        parameters.put("deposit", contract.getDeposit());
        parameters.put("utilities", contract.getUtilities());
        parameters.put("clauses", contract.getClauses());
        parameters.put("contractDate", contract.getContractDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        // Fill report
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

        // Export to PDF
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}
