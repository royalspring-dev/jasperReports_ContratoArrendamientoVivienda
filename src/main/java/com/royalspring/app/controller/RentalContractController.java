package com.royalspring.app.controller;

import com.royalspring.app.entity.RentalContract;
import com.royalspring.app.service.RentalContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/rental-contracts")
@RequiredArgsConstructor
public class RentalContractController {

    private final RentalContractService rentalContractService;

    @GetMapping
    public String index(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        Pageable pageable = PageRequest.of(page, size);
        Page<RentalContract> contractsPage = rentalContractService.findAll(pageable);

        model.addAttribute("contracts", contractsPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", contractsPage.getTotalPages());
        model.addAttribute("totalItems", contractsPage.getTotalElements());
        model.addAttribute("pageSize", size);

        return "index";
    }

//    @GetMapping("/{id}/report/pdf")
//    public ResponseEntity<byte[]> downloadPdfReport(@PathVariable Long id) {
//        try {
//            byte[] pdfBytes = rentalContractService.generateRentalContractReport(id);
//
//            HttpHeaders headers = new HttpHeaders();
//            headers.setContentType(MediaType.APPLICATION_PDF);
//            headers.setContentDisposition(
//                    ContentDisposition.attachment()
//                            .filename("rental_contract_" + id + ".pdf")
//                            .build()
//            );
//
//            return ResponseEntity.ok()
//                    .headers(headers)
//                    .body(pdfBytes);
//
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//        }
//    }
}