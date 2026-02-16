package com.example.nftdropsimulator.model;

import java.util.List;

public class SimulationResult {

    private List<Bid> allBids;
    private List<Bid> winners;
    private double averageBid;
    private int successfulMints;


    public List<Bid> getAllBids() {
        return allBids;
    }

    public void setAllBids(List<Bid> allBids) {
        this.allBids = allBids;
    }

    public List<Bid> getWinners() {
        return winners;
    }

    public void setWinners(List<Bid> winners) {
        this.winners = winners;
    }

    public double getAverageBid() {
        return averageBid;
    }

    public void setAverageBid(double averageBid) {
        this.averageBid = averageBid;
    }

    public int getSuccessfulMints() {
        return successfulMints;
    }

    public void setSuccessfulMints(int successfulMints) {
        this.successfulMints = successfulMints;
    }
}
