package com.luudinhtam.coffee.security;

public enum Role {

    ANY(0), // Only need Login, not require specific role
    ADMIN(1),
    STAFF(2),
    MEMBER(3);

    private final int value; // final: Enum value should not be changed after initializing

    //Private(default in ENUM) Constructor is only used for initializing, when this class is loaded, NOT for creating new role
    Role(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
