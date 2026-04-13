package com.codegym.cinema.service.impl;

import com.codegym.cinema.model.Promotion;
import com.codegym.cinema.repository.IPromotionRepository;
import com.codegym.cinema.service.IPromotionService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PromotionService implements IPromotionService {

    private final IPromotionRepository promotionRepository;

    public PromotionService(IPromotionRepository promotionRepository) {
        this.promotionRepository = promotionRepository;
    }

    @Override
    public Iterable<Promotion> findAll() {
        return promotionRepository.findAll();
    }

    @Override
    public Optional<Promotion> findById(Long id) {
        return promotionRepository.findById(id);
    }

    @Override
    public Promotion save(Promotion promotion) {
        return promotionRepository.save(promotion);
    }

    @Override
    public void remove(Long id) {
        promotionRepository.deleteById(id);
    }

    @Override
    public List<Promotion> search(Long discount, LocalDate startDate, LocalDate endDate) {
        if (discount != null && startDate != null && endDate != null) {
            return promotionRepository.findByDiscountAndStartDateAndEndDate(discount, startDate, endDate);
        }
        if (discount != null) {
            return promotionRepository.findByDiscount(discount);
        }
        if (startDate != null) {
            return promotionRepository.findByStartDate(startDate);
        }
        if (endDate != null) {
            return promotionRepository.findByEndDate(endDate);
        }
        return promotionRepository.findAll();
    }
}
