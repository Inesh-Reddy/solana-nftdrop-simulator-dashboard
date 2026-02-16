package com.example.nftdropsimulator.model;

import java.util.ArrayList;
import java.util.List;

public class Auction {
    private Long id;
    private String name;
    private int totalSupply;
    private List<Bid> bids = new ArrayList<>();

    public void processBid(Bid bid) {
        System.out.println("Processing Bid in Auction...");
        bids.add(bid);
    }

//    public int getRemainingSupply() {
//        return totalSupply - bids.size();
//    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotalSupply() {
        return totalSupply;
    }

    public void setTotalSupply(int totalSupply) {
        this.totalSupply = totalSupply;
    }

    public List<Bid> getBids() {
        return bids;
    }

    public void setBids(List<Bid> bids) {
        this.bids = bids;
    }
}
