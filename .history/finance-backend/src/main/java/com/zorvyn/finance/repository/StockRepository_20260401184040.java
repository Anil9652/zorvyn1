package com.zorvyn.finance.repository;

import com.zorvyn.finance.entity.Stock;
import com.zorvyn.finance.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {
    List<Stock> findByOwnedByAndDeletedFalse(User ownedBy);
    List<Stock> findBySymbolAndDeletedFalse(String symbol);
    Optional<Stock> findByIdAndOwnedByAndDeletedFalse(Long id, User ownedBy);
    Optional<Stock> findBySymbolAndOwnedByAndDeletedFalse(String symbol, User ownedBy);
}
