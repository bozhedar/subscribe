package org.subscribe.entity;

public enum SubType {
    PAID, FREE;

    public boolean isPaid() {
        return this == PAID;
    }
}
