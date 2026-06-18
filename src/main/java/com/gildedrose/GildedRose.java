package com.gildedrose;

class GildedRose {

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            ItemCategory category = ItemCategory.fromName(item.name);
            switch (category) {
                case AGED_BRIE -> {
                    increaseQuality(item, 1);

                    if (item.sellIn <= 0) {
                        increaseQuality(item, 1);
                    }
                }

                case BACKSTAGE_PASSES -> {
                    increaseQuality(item, 1);

                    if (item.sellIn < 11) {
                        increaseQuality(item, 1);
                    }

                    if (item.sellIn < 6) {
                        increaseQuality(item, 1);
                    }

                    if (item.sellIn <= 0) {
                        item.quality = 0;
                    }
                }

                case CONJURED -> {
                    decreaseQuality(item, 2);

                    if (item.sellIn <= 0) {
                        decreaseQuality(item, 2);
                    }
                }

                case NORMAL -> {
                    decreaseQuality(item, 1);

                    if (item.sellIn <= 0) {
                        decreaseQuality(item, 1);
                    }
                }

                case SULFURAS -> {
                    continue;
                }
            }

            if (category != ItemCategory.SULFURAS) {
                item.sellIn--;
            }
        }
    }

    private void increaseQuality(Item item, int amount) {
        item.quality = Math.min(50, item.quality + amount);
    }

    private void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }
}
