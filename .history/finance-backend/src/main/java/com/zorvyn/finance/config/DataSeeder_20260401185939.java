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
        System.out.println("\n========== DATA SEEDER STARTED ==========");
        
        try {
            if (userRepository.existsByEmail("admin@zorvyn.com")) {
                System.out.println("✓ Mock data already exists, skipping seeding");
                System.out.println("========== DATA SEEDER COMPLETED ==========\n");
                return;
            }

            System.out.println("Creating mock users...");
            
            // Create Admin User
            User admin = User.builder()
                    .name("Admin User")
                    .email("admin@zorvyn.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .status(UserStatus.ACTIVE)
                    .build();
            userRepository.save(admin);
            System.out.println("✓ Created Admin (admin@zorvyn.com / admin123)");

            // Create Analyst User
            User analyst = User.builder()
                    .name("Analyst User")
                    .email("analyst@zorvyn.com")
                    .password(passwordEncoder.encode("analyst123"))
                    .role(Role.ANALYST)
                    .status(UserStatus.ACTIVE)
                    .build();
            userRepository.save(analyst);
            System.out.println("✓ Created Analyst (analyst@zorvyn.com / analyst123)");

            // Create Viewer User
            User viewer = User.builder()
                    .name("Viewer User")
                    .email("viewer@zorvyn.com")
                    .password(passwordEncoder.encode("viewer123"))
                    .role(Role.VIEWER)
                    .status(UserStatus.ACTIVE)
                    .build();
            userRepository.save(viewer);
            System.out.println("✓ Created Viewer (viewer@zorvyn.com / viewer123)");

            // Create mock financial records and stocks for all users
            System.out.println("\nCreating mock financial records...");
            createMockRecords(admin);
            createMockStocks(admin);
            System.out.println("✓ Created mock data for Admin");
            
            createMockRecords(analyst);
            createMockStocks(analyst);
            System.out.println("✓ Created mock data for Analyst");
            
            createMockRecords(viewer);
            createMockStocks(viewer);
            System.out.println("✓ Created mock data for Viewer");

            System.out.println("\n✓ Default users and comprehensive mock data created successfully!");
            System.out.println("\n--- USE THESE CREDENTIALS TO LOGIN ---");
            System.out.println("Admin:    admin@zorvyn.com / admin123");
            System.out.println("Analyst:  analyst@zorvyn.com / analyst123");
            System.out.println("Viewer:   viewer@zorvyn.com / viewer123");
            System.out.println("========== DATA SEEDER COMPLETED ==========\n");
        } catch (Exception e) {
            System.err.println("✗ ERROR during data seeding: " + e.getMessage());
            e.printStackTrace();
            System.out.println("========== DATA SEEDER FAILED ==========\n");
            throw e;
        }
    }

    private void createMockRecords(User user) {
        LocalDate today = LocalDate.now();

        // ============= INCOME RECORDS =============
        
        // Monthly Salary - Last 6 months
        for (int i = 0; i < 6; i++) {
            financialRecordRepository.save(FinancialRecord.builder()
                    .amount(new BigDecimal("5500.00"))
                    .type(RecordType.INCOME)
                    .category("Salary")
                    .date(today.minusMonths(i).withDayOfMonth(1))
                    .notes("Monthly salary")
                    .createdBy(user)
                    .deleted(false)
                    .build());
        }

        // Freelance income
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("1500.00"))
                .type(RecordType.INCOME)
                .category("Freelance")
                .date(today.minusDays(3))
                .notes("Web development project")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("2200.00"))
                .type(RecordType.INCOME)
                .category("Freelance")
                .date(today.minusDays(15))
                .notes("Consulting services")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("800.00"))
                .type(RecordType.INCOME)
                .category("Freelance")
                .date(today.minusDays(25))
                .notes("Technical writing")
                .createdBy(user)
                .deleted(false)
                .build());

        // Investment dividends
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("450.00"))
                .type(RecordType.INCOME)
                .category("Investments")
                .date(today.minusDays(8))
                .notes("Dividend from mutual funds")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("320.00"))
                .type(RecordType.INCOME)
                .category("Investments")
                .date(today.minusDays(20))
                .notes("Interest from savings account")
                .createdBy(user)
                .deleted(false)
                .build());

        // Bonus
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("3000.00"))
                .type(RecordType.INCOME)
                .category("Bonus")
                .date(today.minusDays(35))
                .notes("Performance bonus - Q1")
                .createdBy(user)
                .deleted(false)
                .build());

        // Rental income
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("1200.00"))
                .type(RecordType.INCOME)
                .category("Rental")
                .date(today.minusDays(10))
                .notes("Monthly rental income")
                .createdBy(user)
                .deleted(false)
                .build());

        // ============= EXPENSE RECORDS =============

        // Housing (Rent/Mortgage) - Last 6 months
        for (int i = 0; i < 6; i++) {
            financialRecordRepository.save(FinancialRecord.builder()
                    .amount(new BigDecimal("1200.00"))
                    .type(RecordType.EXPENSE)
                    .category("Housing")
                    .date(today.minusMonths(i).withDayOfMonth(1))
                    .notes("Monthly mortgage payment")
                    .createdBy(user)
                    .deleted(false)
                    .build());
        }

        // Utilities
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("150.00"))
                .type(RecordType.EXPENSE)
                .category("Utilities")
                .date(today.minusDays(2))
                .notes("Electric bill")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("80.00"))
                .type(RecordType.EXPENSE)
                .category("Utilities")
                .date(today.minusDays(5))
                .notes("Water bill")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("60.00"))
                .type(RecordType.EXPENSE)
                .category("Utilities")
                .date(today.minusDays(12))
                .notes("Internet and phone bill")
                .createdBy(user)
                .deleted(false)
                .build());

        // Groceries
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("320.00"))
                .type(RecordType.EXPENSE)
                .category("Groceries")
                .date(today)
                .notes("Weekly grocery shopping")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("285.00"))
                .type(RecordType.EXPENSE)
                .category("Groceries")
                .date(today.minusDays(7))
                .notes("Weekly grocery shopping")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("175.00"))
                .type(RecordType.EXPENSE)
                .category("Groceries")
                .date(today.minusDays(14))
                .notes("Weekly grocery shopping")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("240.00"))
                .type(RecordType.EXPENSE)
                .category("Groceries")
                .date(today.minusDays(21))
                .notes("Weekly grocery shopping")
                .createdBy(user)
                .deleted(false)
                .build());

        // Transportation
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("85.00"))
                .type(RecordType.EXPENSE)
                .category("Transportation")
                .date(today.minusDays(1))
                .notes("Gas for vehicle")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("120.00"))
                .type(RecordType.EXPENSE)
                .category("Transportation")
                .date(today.minusDays(8))
                .notes("Car maintenance and oil change")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("45.00"))
                .type(RecordType.EXPENSE)
                .category("Transportation")
                .date(today.minusDays(18))
                .notes("Public transport monthly pass")
                .createdBy(user)
                .deleted(false)
                .build());

        // Healthcare
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("60.00"))
                .type(RecordType.EXPENSE)
                .category("Healthcare")
                .date(today.minusDays(3))
                .notes("Pharmacy - medications")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("200.00"))
                .type(RecordType.EXPENSE)
                .category("Healthcare")
                .date(today.minusDays(22))
                .notes("Dental checkup and cleaning")
                .createdBy(user)
                .deleted(false)
                .build());

        // Entertainment
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("50.00"))
                .type(RecordType.EXPENSE)
                .category("Entertainment")
                .date(today.minusDays(4))
                .notes("Movie tickets")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("35.00"))
                .type(RecordType.EXPENSE)
                .category("Entertainment")
                .date(today.minusDays(11))
                .notes("Concert ticket")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("15.99"))
                .type(RecordType.EXPENSE)
                .category("Entertainment")
                .date(today.minusDays(16))
                .notes("Streaming service subscription")
                .createdBy(user)
                .deleted(false)
                .build());

        // Dining Out
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("65.00"))
                .type(RecordType.EXPENSE)
                .category("Dining")
                .date(today.minusDays(2))
                .notes("Restaurant dinner")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("28.50"))
                .type(RecordType.EXPENSE)
                .category("Dining")
                .date(today.minusDays(6))
                .notes("Lunch with colleagues")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("42.00"))
                .type(RecordType.EXPENSE)
                .category("Dining")
                .date(today.minusDays(13))
                .notes("Coffee and brunch")
                .createdBy(user)
                .deleted(false)
                .build());

        // Shopping
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("189.99"))
                .type(RecordType.EXPENSE)
                .category("Shopping")
                .date(today.minusDays(7))
                .notes("Clothing and shoes")
                .createdBy(user)
                .deleted(false)
                .build());

        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("75.00"))
                .type(RecordType.EXPENSE)
                .category("Shopping")
                .date(today.minusDays(19))
                .notes("Books and stationery")
                .createdBy(user)
                .deleted(false)
                .build());

        // Insurance
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("150.00"))
                .type(RecordType.EXPENSE)
                .category("Insurance")
                .date(today.minusDays(30))
                .notes("Monthly car insurance")
                .createdBy(user)
                .deleted(false)
                .build());

        // Personal Care
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("55.00"))
                .type(RecordType.EXPENSE)
                .category("Personal Care")
                .date(today.minusDays(9))
                .notes("Haircut and grooming")
                .createdBy(user)
                .deleted(false)
                .build());

        // Fitness
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("60.00"))
                .type(RecordType.EXPENSE)
                .category("Fitness")
                .date(today.minusDays(10))
                .notes("Gym membership monthly")
                .createdBy(user)
                .deleted(false)
                .build());

        // Education
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("299.00"))
                .type(RecordType.EXPENSE)
                .category("Education")
                .date(today.minusDays(25))
                .notes("Online course subscription")
                .createdBy(user)
                .deleted(false)
                .build());

        // Gifts
        financialRecordRepository.save(FinancialRecord.builder()
                .amount(new BigDecimal("85.00"))
                .type(RecordType.EXPENSE)
                .category("Gifts")
                .date(today.minusDays(12))
                .notes("Birthday gift for friend")
                .createdBy(user)
                .deleted(false)
                .build());
    }

    private void createMockStocks(User user) {
        // Apple
        stockRepository.save(Stock.builder()
                .symbol("AAPL")
                .companyName("Apple Inc.")
                .quantity(new BigDecimal("50.5"))
                .purchasePrice(new BigDecimal("125.50"))
                .currentPrice(new BigDecimal("182.30"))
                .notes("Tech stocks")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Microsoft
        stockRepository.save(Stock.builder()
                .symbol("MSFT")
                .companyName("Microsoft Corporation")
                .quantity(new BigDecimal("30.0"))
                .purchasePrice(new BigDecimal("250.00"))
                .currentPrice(new BigDecimal("375.50"))
                .notes("Enterprise software")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Google
        stockRepository.save(Stock.builder()
                .symbol("GOOGL")
                .companyName("Alphabet Inc.")
                .quantity(new BigDecimal("20.25"))
                .purchasePrice(new BigDecimal("140.00"))
                .currentPrice(new BigDecimal("156.75"))
                .notes("Search and advertising")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Tesla
        stockRepository.save(Stock.builder()
                .symbol("TSLA")
                .companyName("Tesla Inc.")
                .quantity(new BigDecimal("15.0"))
                .purchasePrice(new BigDecimal("180.00"))
                .currentPrice(new BigDecimal("245.60"))
                .notes("Electric vehicles")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Amazon
        stockRepository.save(Stock.builder()
                .symbol("AMZN")
                .companyName("Amazon.com Inc.")
                .quantity(new BigDecimal("10.0"))
                .purchasePrice(new BigDecimal("160.00"))
                .currentPrice(new BigDecimal("195.35"))
                .notes("E-commerce and cloud")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Meta
        stockRepository.save(Stock.builder()
                .symbol("META")
                .companyName("Meta Platforms Inc.")
                .quantity(new BigDecimal("25.0"))
                .purchasePrice(new BigDecimal("320.00"))
                .currentPrice(new BigDecimal("475.85"))
                .notes("Social media")
                .ownedBy(user)
                .deleted(false)
                .build());

        // NVIDIA
        stockRepository.save(Stock.builder()
                .symbol("NVDA")
                .companyName("NVIDIA Corporation")
                .quantity(new BigDecimal("12.5"))
                .purchasePrice(new BigDecimal("285.00"))
                .currentPrice(new BigDecimal("875.00"))
                .notes("AI and GPU technology")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Visa
        stockRepository.save(Stock.builder()
                .symbol("V")
                .companyName("Visa Inc.")
                .quantity(new BigDecimal("35.0"))
                .purchasePrice(new BigDecimal("200.00"))
                .currentPrice(new BigDecimal("285.50"))
                .notes("Payment processing")
                .ownedBy(user)
                .deleted(false)
                .build());

        // JPMorgan Chase
        stockRepository.save(Stock.builder()
                .symbol("JPM")
                .companyName("JPMorgan Chase & Co.")
                .quantity(new BigDecimal("40.0"))
                .purchasePrice(new BigDecimal("110.00"))
                .currentPrice(new BigDecimal("198.75"))
                .notes("Banking services")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Berkshire Hathaway
        stockRepository.save(Stock.builder()
                .symbol("BRK.B")
                .companyName("Berkshire Hathaway Inc.")
                .quantity(new BigDecimal("8.0"))
                .purchasePrice(new BigDecimal("320.00"))
                .currentPrice(new BigDecimal("425.50"))
                .notes("Conglomerate")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Coca-Cola
        stockRepository.save(Stock.builder()
                .symbol("KO")
                .companyName("The Coca-Cola Company")
                .quantity(new BigDecimal("100.0"))
                .purchasePrice(new BigDecimal("45.00"))
                .currentPrice(new BigDecimal("62.35"))
                .notes("Beverages")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Procter & Gamble
        stockRepository.save(Stock.builder()
                .symbol("PG")
                .companyName("Procter & Gamble Co.")
                .quantity(new BigDecimal("60.0"))
                .purchasePrice(new BigDecimal("138.00"))
                .currentPrice(new BigDecimal("165.45"))
                .notes("Consumer products")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Johnson & Johnson
        stockRepository.save(Stock.builder()
                .symbol("JNJ")
                .companyName("Johnson & Johnson")
                .quantity(new BigDecimal("45.0"))
                .purchasePrice(new BigDecimal("155.00"))
                .currentPrice(new BigDecimal("198.60"))
                .notes("Healthcare")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Chevron
        stockRepository.save(Stock.builder()
                .symbol("CVX")
                .companyName("Chevron Corporation")
                .quantity(new BigDecimal("22.0"))
                .purchasePrice(new BigDecimal("142.00"))
                .currentPrice(new BigDecimal("165.80"))
                .notes("Oil and gas")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Netflix
        stockRepository.save(Stock.builder()
                .symbol("NFLX")
                .companyName("Netflix Inc.")
                .quantity(new BigDecimal("18.0"))
                .purchasePrice(new BigDecimal("355.00"))
                .currentPrice(new BigDecimal("485.50"))
                .notes("Streaming entertainment")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Shopify
        stockRepository.save(Stock.builder()
                .symbol("SHOP")
                .companyName("Shopify Inc.")
                .quantity(new BigDecimal("12.0"))
                .purchasePrice(new BigDecimal("600.00"))
                .currentPrice(new BigDecimal("725.45"))
                .notes("E-commerce platform")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Intel
        stockRepository.save(Stock.builder()
                .symbol("INTC")
                .companyName("Intel Corporation")
                .quantity(new BigDecimal("50.0"))
                .purchasePrice(new BigDecimal("45.00"))
                .currentPrice(new BigDecimal("38.25"))
                .notes("Semiconductors")
                .ownedBy(user)
                .deleted(false)
                .build());

        // IBM
        stockRepository.save(Stock.builder()
                .symbol("IBM")
                .companyName("International Business Machines")
                .quantity(new BigDecimal("25.0"))
                .purchasePrice(new BigDecimal("145.00"))
                .currentPrice(new BigDecimal("168.95"))
                .notes("Enterprise technology")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Oracle
        stockRepository.save(Stock.builder()
                .symbol("ORCL")
                .companyName("Oracle Corporation")
                .quantity(new BigDecimal("28.0"))
                .purchasePrice(new BigDecimal("110.00"))
                .currentPrice(new BigDecimal("148.50"))
                .notes("Database and enterprise software")
                .ownedBy(user)
                .deleted(false)
                .build());

        // Salesforce
        stockRepository.save(Stock.builder()
                .symbol("CRM")
                .companyName("Salesforce Inc.")
                .quantity(new BigDecimal("16.0"))
                .purchasePrice(new BigDecimal("220.00"))
                .currentPrice(new BigDecimal("298.75"))
                .notes("CRM and cloud computing")
                .ownedBy(user)
                .deleted(false)
                .build());
    }
}
