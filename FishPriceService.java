package com.example.fish.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class FishPriceService {

    private static class FishData {
        int category, season, netType;
        int price1, price5, price10, basePrice;

        FishData(int c, int s, int n, int b, int p1, int p5, int p10) {
            category = c;
            season = s;
            netType = n;
            basePrice = b;
            price1 = p1;
            price5 = p5;
            price10 = p10;
        }
    }

    private final Map<String, List<FishData>> fishDB = new HashMap<>();

    public FishPriceService() {

        // FRESH + DRY FISH

        add("Vanjaram", 0, 0, 0, 900, 900, 4500, 9000);
        add("Vanjaram", 0, 1, 1, 1100, 1100, 5500, 11000);
        add("Vanjaram", 0, 2, 2, 1000, 1000, 5000, 10000);

        add("Mathi", 0, 0, 2, 250, 250, 1250, 2500);
        add("Mathi", 0, 1, 1, 300, 300, 1500, 3000);
        add("Mathi", 0, 2, 0, 280, 280, 1400, 2800);

        add("Ayala", 0, 0, 1, 400, 400, 2000, 4000);
        add("Ayala", 0, 1, 2, 480, 480, 2400, 4800);
        add("Ayala", 0, 2, 0, 450, 450, 2250, 4500);

        add("Sankara", 0, 0, 0, 500, 500, 2500, 5000);
        add("Sankara", 0, 1, 1, 600, 600, 3000, 6000);
        add("Sankara", 0, 2, 2, 550, 550, 2750, 5500);

        add("Seela", 0, 0, 2, 650, 650, 3250, 6500);
        add("Seela", 0, 1, 1, 750, 750, 3750, 7500);
        add("Seela", 0, 2, 0, 700, 700, 3500, 7000);

        add("Keluthi", 0, 0, 0, 420, 420, 2100, 4200);
        add("Keluthi", 0, 1, 1, 480, 480, 2400, 4800);
        add("Keluthi", 0, 2, 2, 450, 450, 2250, 4500);

        add("Nandu", 0, 0, 1, 800, 800, 4000, 8000);
        add("Nandu", 0, 1, 2, 950, 950, 4750, 9500);
        add("Nandu", 0, 2, 0, 900, 900, 4500, 9000);

        add("Eral", 0, 0, 2, 700, 700, 3500, 7000);
        add("Eral", 0, 1, 1, 850, 850, 4250, 8500);
        add("Eral", 0, 2, 0, 800, 800, 4000, 8000);

        add("Karapodi", 0, 0, 0, 220, 220, 1100, 2200);
        add("Karapodi", 0, 1, 1, 260, 260, 1300, 2600);
        add("Karapodi", 0, 2, 2, 240, 240, 1200, 2400);

        add("Vilai Meen", 0, 0, 1, 550, 550, 2750, 5500);
        add("Vilai Meen", 0, 1, 2, 650, 650, 3250, 6500);
        add("Vilai Meen", 0, 2, 0, 600, 600, 3000, 6000);

        add("Oosi Meen", 0, 0, 0, 300, 300, 1500, 3000);
        add("Oosi Meen", 0, 1, 1, 360, 360, 1800, 3600);
        add("Oosi Meen", 0, 2, 2, 340, 340, 1700, 3400);

        add("Vala Meen", 0, 0, 2, 380, 380, 1900, 3800);
        add("Vala Meen", 0, 1, 1, 450, 450, 2250, 4500);
        add("Vala Meen", 0, 2, 0, 420, 420, 2100, 4200);

        add("Kanavai", 0, 0, 1, 900, 900, 4500, 9000);
        add("Kanavai", 0, 1, 2, 1050, 1050, 5250, 10500);
        add("Kanavai", 0, 2, 0, 980, 980, 4900, 9800);

        add("Kathalai", 0, 0, 0, 520, 520, 2600, 5200);
        add("Kathalai", 0, 1, 1, 600, 600, 3000, 6000);
        add("Kathalai", 0, 2, 2, 560, 560, 2800, 5600);

        // DRY FISH
        add("Karapodi Karuvadu", 1, 0, 2, 400, 400, 2000, 4000);
        add("Karapodi Karuvadu", 1, 1, 2, 480, 480, 2400, 4800);

        add("Vaala Karuvadu", 1, 0, 2, 800, 800, 4000, 8000);
        add("Vaala Karuvadu", 1, 1, 2, 950, 950, 4750, 9500);

        add("Seela Karuvadu", 1, 0, 2, 760, 760, 3800, 7600);
        add("Seela Karuvadu", 1, 1, 2, 920, 920, 4600, 9200);

        add("Sankara Karuvadu", 1, 0, 2, 600, 600, 3000, 6000);
        add("Sankara Karuvadu", 1, 1, 2, 720, 720, 3600, 7200);

        add("Kanavai Karuvadu", 1, 0, 2, 1200, 1200, 6000, 12000);
        add("Kanavai Karuvadu", 1, 1, 2, 1400, 1400, 7000, 14000);

        add("Kilangan Karuvadu", 1, 0, 2, 580, 580, 2900, 5800);
        add("Kilangan Karuvadu", 1, 1, 2, 700, 700, 3500, 7000);

        add("Oosi Karuvadu", 1, 0, 2, 520, 520, 2600, 5200);
        add("Oosi Karuvadu", 1, 1, 2, 640, 640, 3200, 6400);

        add("Chinna sura Karuvadu", 1, 0, 2, 900, 900, 4500, 9000);
        add("Chinna sura Karuvadu", 1, 1, 2, 1100, 1100, 5500, 11000);

        add("Kendai Karuvadu", 1, 0, 2, 650, 650, 3250, 6500);
        add("Kendai Karuvadu", 1, 1, 2, 800, 800, 4000, 8000);

        add("Keluthi Karuvadu", 1, 0, 2, 700, 700, 3500, 7000);
        add("Keluthi Karuvadu", 1, 1, 2, 850, 850, 4250, 8500);

        add("Sippi Karuvadu", 1, 0, 2, 1300, 1300, 6500, 13000);
        add("Sippi Karuvadu", 1, 1, 2, 1500, 1500, 7500, 15000);
    }

    private void add(String name, int c, int s, int n, int base, int p1, int p5, int p10) {
        fishDB.computeIfAbsent(name, k -> new ArrayList<>())
                .add(new FishData(c, s, n, base, p1, p5, p10));
    }

    // Price
    public Map<String, Object> getFishPrice(String name, int category, int season, int qty) {

        if (!fishDB.containsKey(name))
            throw new RuntimeException("Fish not found");

        int bestPrice = Integer.MAX_VALUE;
        int bestNet = -1;

        for (FishData f : fishDB.get(name)) {

            if (f.category == category && f.season == season) {

                int price;

                if (qty == 1)
                    price = f.price1;
                else if (qty == 5)
                    price = f.price5;
                else if (qty == 10)
                    price = f.price10;
                else
                    price = f.basePrice * qty;

                if (price < bestPrice) {
                    bestPrice = price;
                    bestNet = f.netType;
                }
            }
        }

        if (bestNet == -1)
            throw new RuntimeException("No data found");

        return Map.of(
                "price", bestPrice,
                "netType", bestNet);
    }

    public List<String> getAllFish() {
        return new ArrayList<>(fishDB.keySet());
    }

    public List<Map<String, Object>> getSeasonPrice(String name) {

        List<Map<String, Object>> list = new ArrayList<>();

        if (!fishDB.containsKey(name))
            return list;

        for (FishData f : fishDB.get(name)) {

            list.add(Map.of(
                    "season", f.season,
                    "price", f.basePrice));
        }

        return list;
    }
}