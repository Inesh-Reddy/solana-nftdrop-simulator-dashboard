package com.example.nftdropsimulator.service;

import com.example.nftdropsimulator.model.Nft;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class DropSimulationService {

    private final RestTemplate restTemplate;

    public DropSimulationService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

//    public List<Nft> fetchMockNfts() {
//
//        String url = "https://fakestoreapi.com/products";
//
//        ResponseEntity<Nft[]> response =
//                restTemplate.getForEntity(url, Nft[].class);
//        System.out.println(response.getStatusCode());
//        assert response.getBody() != null;
//        return Arrays.asList(response.getBody());
//    }


    public List<Nft> fetchMockNfts() {

        String url = "https://fakestoreapi.com/products";

        Nft[] response = restTemplate.getForObject(url, Nft[].class);

        assert response != null;
        return Arrays.asList(response);
    }
}
