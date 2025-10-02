package com.example.stocktrading.model;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Trade {
    private String stockSymbol;
    private int shares;
    private String action;

    // Default constructor for JAXB
    public Trade() {}

    public Trade(String stockSymbol, int shares, String action) {
        this.stockSymbol = stockSymbol;
        this.shares = shares;
        this.action = action;
    }

    // Getters and Setters
    public String getStockSymbol() {
        return stockSymbol;
    }

    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }

    public int getShares() {
        return shares;
    }

    public void setShares(int shares) {
        this.shares = shares;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
}
