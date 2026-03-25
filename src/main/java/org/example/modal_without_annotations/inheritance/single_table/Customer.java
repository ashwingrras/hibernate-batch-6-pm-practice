package org.example.modal_without_annotations.inheritance.single_table;

public class Customer extends Person {
    private String loyaltyLevel;

    public String getLoyaltyLevel() {
        return loyaltyLevel;
    }

    public void setLoyaltyLevel(String loyaltyLevel) {
        this.loyaltyLevel = loyaltyLevel;
    }
}
