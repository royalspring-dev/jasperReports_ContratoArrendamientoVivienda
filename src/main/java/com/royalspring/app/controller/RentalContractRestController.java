package com.royalspring.app.controller;

import com.royalspring.app.service.RentalContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rental-contracts")
@RequiredArgsConstructor
public class RentalContractRestController {

    private final RentalContractService rentalContractService;

    @GetMapping("/{id}/report/pdf")
    public ResponseEntity<byte[]> downloadPdfReport(@PathVariable Long id) {
        try {
            byte[] pdfBytes = rentalContractService.generateRentalContractReport(id);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDisposition(
                    ContentDisposition.attachment()
                            .filename("rental_contract_" + id + ".pdf")
                            .build()
            );

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfBytes);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
