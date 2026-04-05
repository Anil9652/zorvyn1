package com.zorvyn.finance.config;

import com.zorvyn.finance.entity.FinancialRecord;
import com.zorvyn.finance.entity.Stock;
import com.zorvyn.finance.entity.User;
import com.zorvyn.finance.enums.RecordType;
import com.zorvyn.finance.enums.Role;
import com.zorvyn.finance.enums.UserStatus;
import com.zorvyn.finance.repository.FinancialRecordRepository;
import com.zorvyn.finance.repository.StockRepository;
import com.zorvyn.finance.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final FinancialRecordRepository financialRecordRepository;
    private final StockRepository stockRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.existsByEmail("admin@zorvyn.com")) {
            return;
        }

        // Create Admin User
        User admin = User.builder()
                .name("Admin User")
                .email("admin@zorvyn.com")
                .password(passwordEncoder.encode("admin123"))
                .role(Role.ADMIN)
                .status(UserStatus.ACTIVE)
                .build();
        userRepository.save(admin);

        // Create Analyst User
        User analyst = User.builder()
                .name("Analyst User")
                .email("analyst@zorvyn.com")
                .password(passwordEncoder.encode("analyst123"))
                .role(Role.ANALYST)
                .status(UserStatus.ACTIVE)
                .build();
        userRepository.save(analyst);

        // Create Viewer User
        User viewer = User.builder()
                .name("Viewer User")
                .email("viewer@zorvyn.com")
                .password(passwordEncoder.encode("viewer123"))
                .role(Role.VIEWER)
                .status(UserStatus.ACTIVE)
                .build();
        userRepository.save(viewer);

        // Add additional test users
        User testUser1 = User.builder()
                .name("John Doe")
                .email("john.doe@zorvyn.com")
                .password(passwordEncoder.encode("password123"))
                .role(Role.ANALYST)
                .status(UserStatus.ACTIVE)
                .build();
        userRepository.save(testUser1);

        User testUser2 = User.builder()
                .name("Jane Smith")
                .email("jane.smith@zorvyn.com")
                .password(passwordEncoder.encode("password123"))
                .role(Role.VIEWER)
                .status(UserStatus.ACTIVE)
                .build();
        userRepository.save(testUser2);

        // Create mock financial records and stocks for all users
        createMockRecords(admin);
        createMockStocks(admin);
        createMockRecords(analyst);
        createMockStocks(analyst);
        createMockRecords(viewer);
        createMockStocks(viewer);
        createMockRecords(testUser1);
        createMockStocks(testUser1);
        createMockRecords(testUser2);
        createMockStocks(testUser2);

        System.out.println("✓ Default users and comprehensive mock data created successfully!");
    }

    private void createMockRecords(User user) {
        LocalDate today = LocalDate.now();

        // Income records
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("5000.00"))
                .type(RecordType.INCOME)
                .category("Salary")
                .date(today)
                .notes("Monthly salary")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("500.00"))
                .type(RecordType.INCOME)
                .category("Freelance")
                .date(today.minusDays(5))
                .notes("Project payment")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("200.00"))
                .type(RecordType.INCOME)
                .category("Investments")
                .date(today.minusDays(10))
                .notes("Dividend payment")
                .createdBy(user)
                .deleted(false)
                .build());

        // Expense records
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("150.00"))
                .type(RecordType.EXPENSE)
                .category("Groceries")
                .date(today)
                .notes("Weekly shopping")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("800.00"))
                .type(RecordType.EXPENSE)
                .category("Rent")
                .date(today.minusDays(1))
                .notes("Monthly rent")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("100.00"))
                .type(RecordType.EXPENSE)
                .category("Utilities")
                .date(today.minusDays(3))
                .notes("Electricity bill")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("50.00"))
                .type(RecordType.EXPENSE)
                .category("Entertainment")
                .date(today.minusDays(7))
                .notes("Movie tickets")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("120.00"))
                .type(RecordType.EXPENSE)
                .category("Transportation")
                .date(today.minusDays(2))
                .notes("Gas for car")
                .createdBy(user)
                .deleted(false)
                .build());
    }
}
