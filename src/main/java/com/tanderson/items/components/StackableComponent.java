package com.tanderson.items.components;

import com.tanderson.items.ItemComponent;

public class StackableComponent implements ItemComponent {
    int maxStack;

    public StackableComponent(int maxStack) {
        switch (maxStack) {
            case 0 -> this.maxStack = Integer.MAX_VALUE;
            case 1 ->
                    throw new IllegalArgumentException("maxStack must be greater than 1. If something should have a stack-size of 1, don't add the Stackable Component.");
            default -> this.maxStack = maxStack;
        }
    }

    public int getMaxStack() {
        return maxStack;
    }

    public void setMaxStack(int maxStack) {
        this.maxStack = maxStack;
    }
}
