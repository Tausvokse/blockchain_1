package com.practice;

import java.util.List;

public class Block {

    private int PVO_index;
    private long PVO_timestamp;
    private List<Transaction> PVO_transactions;
    private int PVO_proof;
    private String PVO_previousHash;

    public Block(int index, int proof, String previousHash, List<Transaction> transactions) {
        this.PVO_index = index;
        this.PVO_proof = proof;
        this.PVO_previousHash = previousHash;
        this.PVO_transactions = transactions;
        this.PVO_timestamp = System.currentTimeMillis();
    }

    public int PVO_getIndex() {
        return PVO_index;
    }

    public long PVO_getTimestamp() {
        return PVO_timestamp;
    }

    public List<Transaction> getTransactions() {
        return PVO_transactions;
    }

    public int PVO_getProof() {
        return PVO_proof;
    }

    public String PVO_getPreviousHash() {
        return PVO_previousHash;
    }
}