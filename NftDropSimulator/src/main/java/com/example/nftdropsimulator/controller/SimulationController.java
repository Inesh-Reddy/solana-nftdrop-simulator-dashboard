package com.example.nftdropsimulator.controller;

import com.example.nftdropsimulator.model.Nft;
import com.example.nftdropsimulator.service.DropSimulationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SimulationController {

    private final DropSimulationService dropSimulationService;

    public SimulationController(DropSimulationService dropSimulationService) {
        this.dropSimulationService = dropSimulationService;
    }

    // ✅ GET /api/nfts
    @GetMapping("/nfts")
    public List<Nft> getMockNfts() {
        return dropSimulationService.fetchMockNfts();
    }

}
