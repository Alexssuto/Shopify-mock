package com.shopify.giftcard;

/**
 * A gift card with a balance in cents. State changes only go through
 * GiftCardService, which validates every rule before calling these methods.
 */
public class GiftCard {

    private final int id;
    private long balanceCents;
    private boolean active;

    GiftCard(int id, long balanceCents) {
        this.id = id;
        this.balanceCents = balanceCents;
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public long getBalanceCents() {
        return balanceCents;
    }

    public boolean isActive() {
        return active;
    }

    void disable() {
        active = false;
    }

    void debit(long cents) {
        balanceCents -= cents;
    }
}
