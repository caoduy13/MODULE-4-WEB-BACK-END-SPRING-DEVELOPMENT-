package com.codegym.cinema.service;

import com.codegym.cinema.model.Promotion;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IPromotionService {
    Iterable<Promotion> findAll();

    Optional<Promotion> findById(Long id);

    Promotion save(Promotion promotion);

    void remove(Long id);

    List<Promotion> search(Long discount, LocalDate startDate, LocalDate endDate);
}
