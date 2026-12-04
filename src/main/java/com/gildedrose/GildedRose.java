package com.gildedrose;


class GildedRose {

    // Constantes fijas locales
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASSES ="Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS ="Sulfuras, Hand of Ragnaros";
    private static final int MAX_QUALITY = 50;
    private static final int MIN_QUALITY = 0;
    private static final int FIRST_CONCERT_THRESHOLD = 11;
    private static final int SECOND_CONCERT_THRESHOLD = 6;
    private static final int MIN_SELLIN = 0;
    private static final String CONJURED = "Conjured Mana Cake";

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    // Funciones mas refactor
    private boolean CanIncreaseQuality (Item item) {
        return item.quality < MAX_QUALITY;
    }

    private boolean hasPositiveQuality (Item item) {
        return item.quality > MIN_QUALITY;
    }

    private boolean isSellInFirstConcertThreshold (Item item) {
        return item.sellIn < FIRST_CONCERT_THRESHOLD;
    }

    private boolean isSellInSecondConcertThreshold (Item item) {
        return item.sellIn < SECOND_CONCERT_THRESHOLD;
    }

    private boolean isAgedBrie (Item item) {
        return item.name.equals(AGED_BRIE);
    }

    private boolean isSulfuras (Item item) {
        return item.name.equals(SULFURAS
        );
    }

    private boolean isBackstage (Item item) {
        return item.name.equals(BACKSTAGE_PASSES);
    }

    private boolean isSellInLessThanZero (Item item) {
        return item.sellIn < MIN_SELLIN;
    }

    private boolean isConjured (Item item) {
        return item.name.equals(CONJURED);
    }

    private void decreaseQuality(Item item) {
    if (isConjured(item)) {
        item.quality = Math.max(MIN_QUALITY, item.quality - 2);
    } else {
        item.quality = item.quality - 1;
    }
}

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            
            Item item = items[i]; // Optimizar recorrido todo el rato

            if (!isAgedBrie(item)
                    && !isBackstage(item)) {
                if (hasPositiveQuality(item)) {
                    if (!isSulfuras(item)) {
                        decreaseQuality(item);;
                    }
                }
            } else {
                if (CanIncreaseQuality(item)) {
                    item.quality = item.quality + 1;

                    if (isBackstage(item)) {
                        if (isSellInFirstConcertThreshold(item)) {
                            if (CanIncreaseQuality(item)) {
                                item.quality = item.quality + 1;
                            }
                        }

                        if (isSellInSecondConcertThreshold(item)) {
                            if (CanIncreaseQuality(item)) {
                                item.quality = item.quality + 1;
                            }
                        }
                    }
                }
            }

            if (!isSulfuras(item)) {
                item.sellIn = item.sellIn - 1;
            }

            if (isSellInLessThanZero(item)) {
                if (!isAgedBrie(item)) {
                    if (!isBackstage(item)) {
                        if (hasPositiveQuality(item)) {
                            if (!isSulfuras(item)) {
                                decreaseQuality(item);;
                            }
                        }
                    } else {
                        item.quality = item.quality - item.quality;
                    }
                } else {
                    if (CanIncreaseQuality(item)) {
                        item.quality = item.quality + 1;
                    }
                }
            }
        }
    }
}
