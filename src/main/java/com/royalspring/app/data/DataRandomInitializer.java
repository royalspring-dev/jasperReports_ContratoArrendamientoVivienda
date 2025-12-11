package com.royalspring.app.data;

import com.royalspring.app.entity.RentalContract;
import com.royalspring.app.repository.RentalContractRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
@RequiredArgsConstructor
@Transactional
public class DataRandomInitializer implements CommandLineRunner {

    private final RentalContractRepository rentalContractRepository;

    @Override
    public void run(String... args) throws Exception {
        // Verificar si ya existen datos
        if (rentalContractRepository.count() == 0) {
            initialData();
        }
    }

    private void initialData() {
        Random random = new Random();
        List<RentalContract> contracts = new ArrayList<>();

        // Arrays de datos para generar información aleatoria
        String[] landlords = {
                "John Smith", "Maria Garcia", "Robert Johnson", "Emma Wilson",
                "James Brown", "Sophia Martinez", "Michael Davis", "Olivia Taylor",
                "David Anderson", "Isabella Thomas", "William Jackson", "Charlotte White"
        };

        String[] tenants = {
                "Alex Johnson", "Sophie Williams", "Daniel Miller", "Emily Moore",
                "Christopher Lee", "Amanda Clark", "Matthew Rodriguez", "Elizabeth Lewis",
                "Andrew Walker", "Megan Hall", "Joshua Allen", "Jessica Young"
        };

        String[] addresses = {
                "123 Main St, New York", "456 Oak Ave, Los Angeles", "789 Pine Rd, Chicago",
                "321 Elm St, Houston", "654 Maple Dr, Phoenix", "987 Cedar Ln, Philadelphia",
                "147 Birch Blvd, San Antonio", "258 Walnut Way, San Diego",
                "369 Spruce Ct, Dallas", "741 Cherry St, San Jose", "852 Willow Ave, Austin",
                "963 Palm Blvd, Jacksonville"
        };

        String[] utilitiesList = {
                "Water, electricity, and gas included",
                "Water and trash collection included",
                "All utilities included up to $100",
                "Tenant pays all utilities separately",
                "Water included, electricity and gas separate",
                "Basic utilities included (water, trash)",
                "No utilities included - all paid by tenant",
                "Water, sewer, and trash included"
        };

        String[] clausesList = {
                "Pets allowed with additional deposit of $300",
                "No pets allowed under any circumstances",
                "Smoking strictly prohibited inside the property",
                "Tenant responsible for minor repairs under $100",
                "Landlord handles all maintenance and repairs",
                "Tenant must maintain garden and lawn",
                "Parking space included for one vehicle",
                "Quiet hours from 10 PM to 7 AM",
                "No subletting allowed without written consent",
                "Early termination requires 60-day notice"
        };

        // Generar 48 contratos aleatorios
        for (int i = 0; i < 48; i++) {
            String landlord = landlords[random.nextInt(landlords.length)];
            String tenant = tenants[random.nextInt(tenants.length)];
            String address = addresses[random.nextInt(addresses.length)];

            // Generar valores aleatorios para los campos
            BigDecimal rent = BigDecimal.valueOf(800 + random.nextInt(2200)) // $800 - $3000
                    .add(BigDecimal.valueOf(random.nextDouble() * 99))
                    .setScale(2, RoundingMode.HALF_UP);

            Integer paymentDay = 1 + random.nextInt(28); // Día 1-28 del mes
            Integer termMonths = 6 + random.nextInt(19) * 6; // 6, 12, 18, 24 meses

            BigDecimal deposit = rent.multiply(BigDecimal.valueOf(1 + random.nextDouble()))
                    .setScale(2, RoundingMode.HALF_UP);

            String utilities = utilitiesList[random.nextInt(utilitiesList.length)];
            String clauses = clausesList[random.nextInt(clausesList.length)];

            // Generar fecha de contrato aleatoria (últimos 2 años)
            LocalDate contractDate = LocalDate.now()
                    .minusMonths(random.nextInt(24))
                    .minusDays(random.nextInt(30));

            RentalContract contract = RentalContract.builder()
                    .landlord(landlord)
                    .tenant(tenant)
                    .address(address)
                    .rent(rent)
                    .paymentDay(paymentDay)
                    .termMonths(termMonths)
                    .deposit(deposit)
                    .utilities(utilities)
                    .clauses(clauses)
                    .contractDate(contractDate)
                    .build();

            contracts.add(contract);
        }

        // Guardar todos los contratos
        rentalContractRepository.saveAll(contracts);
        System.out.println("✓ 48 contratos de alquiler generados exitosamente");
    }
}