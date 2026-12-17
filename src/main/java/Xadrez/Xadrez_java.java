package Xadrez;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Xadrez_java {

    public static void main(String[] args) {
        Tabuleiro Tabuleiro = new Tabuleiro();
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

        // Usando escape Unicode (mais seguro entre sistemas)
        out.println("Brancas: \u2654 \u2655 \u2656 \u2657 \u2658 \u2659");
        out.println("Pretas:  \u265A \u265B \u265C \u265D \u265E \u265F");

    }
}
