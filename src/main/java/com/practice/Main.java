package com.practice;

public class Main {
    public static void main(String[] args) {
        // 1. Створюємо блокчейн
        System.out.println("--- Ініціалізація блокчейну та Генезис-блоку ---");
        Blockchain myBlockchain = new Blockchain();

        // Виведемо дані першого блоку
        Block genesis = myBlockchain.lastBlock();
        printBlockInfo(genesis);

        // 2. Створюємо кілька імітованих транзакцій
        System.out.println("\n--- Додавання транзакцій ---");
        myBlockchain.newTransaction("Andriy", "Oleg", 500);
        myBlockchain.newTransaction("Oleg", "Ivan", 150);
        System.out.println("Транзакції додані до черги.");

        // 3. Процес майнінгу (Proof of Work)
        System.out.println("\n--- Початок майнінгу нового блоку (шукаємо хеш на '07') ---");
        int lastProof = genesis.PVO_getProof();
        long startTime = System.currentTimeMillis();

        int newProof = myBlockchain.PVO_proofOfWork(lastProof);

        long endTime = System.currentTimeMillis();
        System.out.println("Майнінг завершено за " + (endTime - startTime) + " мс.");
        System.out.println("Знайдено nonce (proof): " + newProof);

        // 4. Створення нового блоку
        String previousHash = Blockchain.PVO_hash(genesis);
        Block secondBlock = myBlockchain.PVO_newBlock(newProof, previousHash);

        System.out.println("\n--- Новий блок успішно додано до ланцюга ---");
        printBlockInfo(secondBlock);

        // Перевірка цілісності (хеш попереднього має збігатися)
        System.out.println("\nПеревірка зв'язку:");
        System.out.println("Хеш попереднього блоку в другому блоці: " + secondBlock.PVO_getPreviousHash());
        System.out.println("Реальний хеш Генезис-блоку: " + previousHash);
    }

    /**
     * Допоміжний метод для гарного виводу інформації про блок
     */
    private static void printBlockInfo(Block block) {
        System.out.println("------------------------------------");
        System.out.println("Індекс: " + block.PVO_getIndex());
        System.out.println("Nonce (Proof): " + block.PVO_getProof());
        System.out.println("Попередній хеш: " + block.PVO_getPreviousHash());
        System.out.println("Час створення: " + block.PVO_getTimestamp());
        System.out.println("Кількість транзакцій: " + block.getTransactions().size());
        System.out.println("Поточний хеш блоку: " + Blockchain.PVO_hash(block));
        System.out.println("------------------------------------");
    }
}