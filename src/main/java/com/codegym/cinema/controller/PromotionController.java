package com.codegym.cinema.controller;

import com.codegym.cinema.model.Promotion;
import com.codegym.cinema.service.IPromotionService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDate;

@Controller
@RequestMapping("/promotions")
public class PromotionController {

    private final IPromotionService promotionService;

    public PromotionController(IPromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @GetMapping
    public ModelAndView list() {
        ModelAndView mav = new ModelAndView("promotion/list");
        mav.addObject("promotions", promotionService.findAll());
        return mav;
    }

    @GetMapping("/search")
    public ModelAndView search(
            @RequestParam(required = false) Long discount,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate
    ) {
        ModelAndView mav = new ModelAndView("promotion/list");
        mav.addObject("promotions", promotionService.search(discount, startDate, endDate));
        mav.addObject("discount", discount);
        mav.addObject("startDate", startDate);
        mav.addObject("endDate", endDate);
        return mav;
    }

    @GetMapping("/create")
    public ModelAndView showCreateForm() {
        ModelAndView mav = new ModelAndView("promotion/create");
        mav.addObject("promotion", new Promotion());
        return mav;
    }

    @PostMapping("/create")
    public ModelAndView create(
            @Valid @ModelAttribute("promotion") Promotion promotion,
            BindingResult bindingResult
    ) {
        if (promotion.getStartDate() != null && promotion.getEndDate() != null
                && !promotion.getEndDate().isAfter(promotion.getStartDate())) {
            bindingResult.rejectValue(
                    "endDate",
                    "error.endDate",
                    "Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày"
            );
        }

        if (bindingResult.hasErrors()) {
            return new ModelAndView("promotion/create");
        }

        promotionService.save(promotion);
        ModelAndView mav = new ModelAndView("promotion/list");
        mav.addObject("promotions", promotionService.findAll());
        mav.addObject("message", "Thêm khuyến mãi thành công!");
        return mav;
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        promotionService.remove(id);
        return "redirect:/promotions";
    }
}
