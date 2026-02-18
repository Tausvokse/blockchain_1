package com.practice;

public class Transaction {

    private String PVO_sender;
    private String PVO_recipient;
    private int PVO_amount;

    public Transaction(String sender, String recipient, int amount) {
        this.PVO_sender = sender;
        this.PVO_recipient = recipient;
        this.PVO_amount = amount;
    }

    public String PVO_getSender() {
        return PVO_sender;
    }

    public String PVO_getRecipient() {
        return PVO_recipient;
    }

    public int PVO_getAmount() {
        return PVO_amount;
    }
}