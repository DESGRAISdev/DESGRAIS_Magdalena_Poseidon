package com.nnk.springboot.service;

import com.nnk.springboot.domain.Trade;
import com.nnk.springboot.repositories.TradeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class TradeService {

    private final TradeRepository tradeRepository;

    public TradeService(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }

    @Transactional(readOnly = true)
    public List<Trade> findAll() {
        return tradeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Trade findById(Integer id) {
        return tradeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid trade Id: " + id));
    }

    public Trade save(Trade trade) {
        if (trade.getTradeId() == null && trade.getCreationDate() == null) {
            trade.setCreationDate(LocalDateTime.now());
        }
        return tradeRepository.save(trade);
    }

    public void deleteById(Integer id) {
        Trade trade = findById(id);
        tradeRepository.delete(trade);
    }
}

