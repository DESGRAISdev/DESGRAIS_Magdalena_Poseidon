package com.nnk.springboot.controller;

import com.nnk.springboot.controllers.BidListController;
import com.nnk.springboot.domain.BidList;
import com.nnk.springboot.repositories.BidListRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BidListControllerTest {

    @Mock
    private BidListRepository bidListRepository;

    @InjectMocks
    private BidListController bidListController;

    @Test
    void home_shouldReturnListViewWithBidLists() {
        BidList bid = new BidList("Account Test", "Type Test", 10d);
        when(bidListRepository.findAll()).thenReturn(List.of(bid));
        Model model = new ExtendedModelMap();

        String view = bidListController.home(model);

        assertEquals("bidList/list", view);
        assertEquals(List.of(bid), model.getAttribute("bidLists"));
        verify(bidListRepository, times(1)).findAll();
    }

    @Test
    void validate_whenValidBid_shouldSaveAndRedirect() {
        BidList bid = new BidList("Account Test", "Type Test", 10d);
        BindingResult result = new BeanPropertyBindingResult(bid, "bidList");
        Model model = new ExtendedModelMap();

        String view = bidListController.validate(bid, result, model);

        assertEquals("redirect:/bidList/list", view);
        verify(bidListRepository, times(1)).save(bid);
    }

    @Test
    void validate_whenErrors_shouldReturnAddViewWithoutSaving() {
        BidList bid = new BidList("", "Type Test", 10d);
        BindingResult result = new BeanPropertyBindingResult(bid, "bidList");
        result.rejectValue("account", "NotBlank", "Account is mandatory");
        Model model = new ExtendedModelMap();

        String view = bidListController.validate(bid, result, model);

        assertEquals("bidList/add", view);
        verify(bidListRepository, never()).save(any());
    }
}

