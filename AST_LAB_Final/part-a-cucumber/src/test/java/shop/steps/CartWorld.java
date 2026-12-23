package shop.steps;

import shop.Cart;

/**
 * Shared test state injected into all step definition classes via cucumber-picocontainer.
 */
public class CartWorld {

    private Cart cart;
    private Exception lastException;

    public CartWorld() {
        this.cart = new Cart();
        this.lastException = null;
    }

    public void reset() {
        this.cart = new Cart();
        this.lastException = null;
    }

    public Cart getCart() {
        return cart;
    }

    public Exception getLastException() {
        return lastException;
    }

    public void setLastException(Exception lastException) {
        this.lastException = lastException;
    }

    public void clearException() {
        this.lastException = null;
    }
}
