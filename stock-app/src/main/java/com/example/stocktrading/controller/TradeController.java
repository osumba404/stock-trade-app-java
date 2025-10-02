package com.example.stocktrading.controller;

import com.example.stocktrading.model.Trade;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/trades")
public class TradeController {
    private List<Trade> trades = new ArrayList<>();
    
    @PostMapping(consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
                produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public Trade addTrade(
            @RequestParam String stock_symbol,
            @RequestParam int shares,
            @RequestParam String action) {
        
        // Validate input
        if (stock_symbol == null || stock_symbol.length() > 8) {
            throw new IllegalArgumentException("Stock symbol must be 1-8 characters");
        }
        if (shares <= 0) {
            throw new IllegalArgumentException("Number of shares must be positive");
        }
        if (!"buy".equalsIgnoreCase(action) && !"sell".equalsIgnoreCase(action)) {
            throw new IllegalArgumentException("Action must be either 'buy' or 'sell'");
        }
        
        Trade trade = new Trade(stock_symbol, shares, action);
        trades.add(trade);
        return trade;
    }
    
    @GetMapping(produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<Trade> getAllTrades() {
        return trades;
    }
}
