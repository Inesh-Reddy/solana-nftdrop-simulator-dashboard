package com.example.nftdropsimulator.model;

public class FixedDrop extends Auction {

    @Override
    public void processBid(Bid bid) {
        if(getTotalSupply() - getBids().size() > 0){
            super.processBid(bid);
            System.out.println("Bid accepted! NFT allocated.");
        } else {
            System.out.println("Bid rejected! Sold out.");
        }
    }
}
