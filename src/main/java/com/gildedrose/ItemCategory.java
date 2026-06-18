package com.gildedrose;

public enum ItemCategory {

    AGED_BRIE,
    BACKSTAGE_PASSES,
    SULFURAS,
    CONJURED,
    NORMAL;

    static ItemCategory fromName(String name) {
        return name.startsWith("Aged Brie") ? AGED_BRIE
                : name.startsWith("Backstage passes") ? BACKSTAGE_PASSES
                  : name.startsWith("Sulfuras") ? SULFURAS
                    : name.startsWith("Conjured") ? CONJURED
                      : NORMAL;
    }

}
