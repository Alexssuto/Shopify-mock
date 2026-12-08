package com.shopify.giftcard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GiftCardServiceTest {

    private GiftCardService service;

    @BeforeEach
    void setUp() {
        service = new GiftCardService();
    }

    // ---- issue ----

    @Test
    void issueReturnsIdAndSetsBalance() {
        int id = service.issue(5_000);
        assertEquals(5_000, service.getBalance(id));
    }

    @Test
    void issueAssignsIncrementingIds() {
        int first = service.issue(1_000);
        int second = service.issue(2_000);
        assertEquals(first + 1, second);
    }

    @Test
    void issueZeroBalanceThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.issue(0));
    }

    @Test
    void issueNegativeBalanceThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.issue(-100));
    }

    // ---- redeem ----

    @Test
    void redeemFullPaymentReturnsZeroOwed() {
        int id = service.issue(5_000);
        assertEquals(0, service.redeem(id, 3_000));
        assertEquals(2_000, service.getBalance(id));
    }

    @Test
    void redeemExactBalanceEmptiesCard() {
        int id = service.issue(5_000);
        assertEquals(0, service.redeem(id, 5_000));
        assertEquals(0, service.getBalance(id));
    }

    @Test
    void redeemPartialPaymentReturnsRemainder() {
        int id = service.issue(2_000);
        assertEquals(3_000, service.redeem(id, 5_000));
        assertEquals(0, service.getBalance(id));
    }

    @Test
    void redeemEmptyCardThrows() {
        int id = service.issue(1_000);
        service.redeem(id, 1_000);
        assertThrows(IllegalStateException.class, () -> service.redeem(id, 500));
    }

    @Test
    void redeemDisabledCardThrowsAndKeepsBalance() {
        int id = service.issue(1_000);
        service.disable(id);
        assertThrows(IllegalStateException.class, () -> service.redeem(id, 500));
        assertEquals(1_000, service.getBalance(id));
    }

    @Test
    void redeemUnknownCardThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.redeem(99, 500));
    }

    @Test
    void redeemZeroOrderTotalThrows() {
        int id = service.issue(1_000);
        assertThrows(IllegalArgumentException.class, () -> service.redeem(id, 0));
        assertEquals(1_000, service.getBalance(id));
    }

    @Test
    void redeemNegativeOrderTotalThrows() {
        int id = service.issue(1_000);
        assertThrows(IllegalArgumentException.class, () -> service.redeem(id, -500));
        assertEquals(1_000, service.getBalance(id));
    }

    // ---- disable ----

    @Test
    void disableMarksCardInactive() {
        int id = service.issue(1_000);
        service.disable(id);
        assertThrows(IllegalStateException.class, () -> service.redeem(id, 100));
    }

    @Test
    void disableTwiceThrows() {
        int id = service.issue(1_000);
        service.disable(id);
        assertThrows(IllegalStateException.class, () -> service.disable(id));
    }

    @Test
    void disableUnknownCardThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.disable(42));
    }
}
