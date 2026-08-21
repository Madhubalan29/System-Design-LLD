package com.example.lld.LLDQuestionsPractice.VendingMachine.entity;

public class Item {
    private String itemName;
    private Double itemPrice;
    
    public Item(String itemName, Double itemPrice){
        this.itemName=itemName;
        this.itemPrice=itemPrice;
    }
    public Double getItemPrice(){
        return this.itemPrice;
    }
}
