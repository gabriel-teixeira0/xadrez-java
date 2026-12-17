/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Xadrez;

/**
 *
 * @author gabri
 */
public class Movimento extends Pecas {

    public void mov_peao(int col_atual, int linha_atual, int col_nova, int linha_nova, String[][] tabuleiro) {
        String peca;

        peca = tabuleiro[col_atual][linha_atual];
        //movimento padrão//
        if (peca.equals("p") || peca.equals("P")) {
            if (linha_nova == linha_atual && col_nova == (col_atual - 1)) {
                tabuleiro[col_atual][linha_atual] = "°";
                tabuleiro[col_nova][linha_nova] = peca;
            }
            //movimento de duas casas inicial
            if (linha_nova == linha_atual && col_atual == 6 && col_nova == (col_atual - 2)) {
                tabuleiro[col_atual][linha_atual] = "°";
                tabuleiro[col_nova][linha_nova] = peca;
            }
            //captura com o peão//
            if ((col_nova == col_atual - 1 && linha_nova == linha_atual - 1) || (col_nova == col_atual + 1 && linha_nova == linha_atual + 1)) {
                if (!tabuleiro[col_nova][linha_nova].equals(".")) {
                    tabuleiro[col_atual][linha_atual] = "°";
                    tabuleiro[col_nova][linha_nova] = peca;
                }
            }
        }
    }
}
