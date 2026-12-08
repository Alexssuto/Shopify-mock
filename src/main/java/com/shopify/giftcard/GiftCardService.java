package com.shopify.giftcard;

import java.util.HashMap;
import java.util.Map;

/**
 * Issues, redeems and disables gift cards. All money is in cents.
 * Bad input throws IllegalArgumentException; an operation that is not
 * allowed in the card's current state throws IllegalStateException.
 * Every rule is checked before any state changes.
 */
public class GiftCardService {

    private final Map<Integer, GiftCard> cards = new HashMap<>();
    private int nextId = 1;

    /** Merchant issues a new card. Returns the new card's id. */
    public int issue(long startingBalanceCents) {
        if (startingBalanceCents <= 0) {
            throw new IllegalArgumentException("Starting balance must be greater than 0");
        }
        int id = nextId++;
        cards.put(id, new GiftCard(id, startingBalanceCents));
        return id;
    }

    /** Merchant disables a card. Disabling is final. */
    public void disable(int cardId) {
        GiftCard card = findOrThrow(cardId);
        if (!card.isActive()) {
            throw new IllegalStateException("Gift card " + cardId + " is already disabled");
        }
        card.disable();
    }

    /**
     * Customer applies a card to an order.
     * Returns the amount still owed in cents (0 if the card covered the whole order).
     */
    public long redeem(int cardId, long orderTotalCents) {
        if (orderTotalCents <= 0) {
            throw new IllegalArgumentException("Order total must be greater than 0");
        }
        GiftCard card = findOrThrow(cardId);
        if (!card.isActive()) {
            throw new IllegalStateException("Gift card " + cardId + " is disabled");
        }
        if (card.getBalanceCents() == 0) {
            throw new IllegalStateException("Gift card " + cardId + " has no balance");
        }

        long applied = Math.min(card.getBalanceCents(), orderTotalCents);
        card.debit(applied);
        return orderTotalCents - applied;
    }

    public long getBalance(int cardId) {
        return findOrThrow(cardId).getBalanceCents();
    }

    private GiftCard findOrThrow(int cardId) {
        GiftCard card = cards.get(cardId);
        if (card == null) {
            throw new IllegalArgumentException("Gift card " + cardId + " does not exist");
        }
        return card;
    }
}
