package com.practice;

import com.google.common.hash.Hashing;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Blockchain {

    private List<Block> PVO_chain = new ArrayList<>();
    private List<Transaction> PVO_currentTransactions = new ArrayList<>();

    // Конструктор класу
    public Blockchain() {
        // Створюємо блок генезису
        // proof (або nonce) - дата мого народження, previous hash - прізвище
        PVO_newBlock(26072005, "Parhomchuk");
    }

    /**
     * Створює новий блок у ланцюгу
     *
     * @param proof Докази проведеної роботи (Proof of Work)
     * @param previousHash Хеш попереднього блока
     * @return Новий блок
     */
    public Block PVO_newBlock(int proof, String previousHash) {
        // Створюємо копію списку транзакцій, які увійдуть в цей блок
        List<Transaction> transactions = this.PVO_currentTransactions.stream().collect(Collectors.toList());

        // Створюємо новий об'єкт блока
        Block PVO_newBlock = new Block(this.PVO_chain.size(), proof, previousHash, transactions);

        // Очищаємо список поточних транзакцій для наступного блоку
        this.PVO_currentTransactions.clear();

        // Додаємо новий блок у ланцюжок
        this.PVO_chain.add(PVO_newBlock);

        // Повертаємо новий блок
        return PVO_newBlock;
    }

    /**
     * Направляє нову транзакцію в наступний блок
     *
     * @param sender    Адреса відправника
     * @param recipient Адреса отримувача
     * @param amount    Сума
     * @return Індекс блока, що буде зберігати цю транзакцію
     */
    public int newTransaction(String sender, String recipient, int amount) {
        this.PVO_currentTransactions.add(new Transaction(sender, recipient, amount));
        return this.PVO_chain.size();
    }

    /**
     * Генерує SHA-256 хеш для блока
     *
     * @param block Блок
     * @return Хеш блока у вигляді рядка
     */
    public static String PVO_hash(Block block) {
        StringBuilder PVO_hashingInputBuilder = new StringBuilder();

        // Додаємо параметри блока у змінну в певному незмінному порядку
        PVO_hashingInputBuilder.append(block.PVO_getIndex())
                .append(block.PVO_getTimestamp())
                .append(block.PVO_getProof())
                .append(block.PVO_getPreviousHash());

        String PVO_hashingInput = PVO_hashingInputBuilder.toString();

        // Генеруємо хеш за допомогою бібліотеки Guava
        return Hashing.sha256()
                .hashString(PVO_hashingInput, StandardCharsets.UTF_8)
                .toString();
    }

    public Block lastBlock() {
        return this.PVO_chain.size() > 0 ? this.PVO_chain.get(this.PVO_chain.size() - 1) : null;
    }

    /**
     * Проста реалізація Proof of Work:
     * Пошук числа p', такого що hash(pp') містить 07 в кінці,
     * де p — попередній доказ, а p' — новий.
     *
     * @param lastProofOfWork Попередній доказ
     * @return int Знайдений новий доказ
     */
    public int PVO_proofOfWork(int lastProofOfWork) {
        int PVO_proof = 0;
        while (!PVO_isProofValid(lastProofOfWork, PVO_proof)) {
            PVO_proof++;
        }
        return PVO_proof;
    }

    /**
     * Підтвердження доказу: чи відповідає хеш умові)
     *
     * @param lastProof Попередній доказ
     * @param proof     Поточний доказ, що перевіряється
     * @return boolean  True, якщо доказ вірний
     */
    private boolean PVO_isProofValid(int lastProof, int proof) {
        String PVO_guessString = Integer.toString(lastProof) + Integer.toString(proof);
        String PVO_guessHash = Hashing.sha256()
                .hashString(PVO_guessString, StandardCharsets.UTF_8)
                .toString();

        // Перевіряємо, чи закінчується хеш на місяць мого народження, а саме липень (07)
        return PVO_guessHash.endsWith("07");
    }
}