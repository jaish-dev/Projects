package com.zinigo.travel.inventory;

public record InventoryItem(
        String id,
        String type,
        String name,
        String location,
        int availableUnits,
        boolean realTimeBookable
) {
}
