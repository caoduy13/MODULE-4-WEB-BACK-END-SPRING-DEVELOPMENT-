package com.codegym.cinema.repository;

import com.codegym.cinema.model.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IPromotionRepository extends JpaRepository<Promotion, Long> {

    List<Promotion> findByDiscount(Long discount);

    List<Promotion> findByStartDate(LocalDate startDate);

    List<Promotion> findByEndDate(LocalDate endDate);

    List<Promotion> findByDiscountAndStartDateAndEndDate(Long discount, LocalDate startDate, LocalDate endDate);
}
