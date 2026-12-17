package Xadrez;

public class Pecas {

    private String peao_Branco = "p", peao_Preto = "P";
    private String torre_Branco = "t", torre_Preto = "T";
    private String bispo_Branco = "b", bispo_Preto = "B";
    private String cavalo_Branco = "c", cavalo_Preto = "C";
    private String dama_Branco = "d", dama_Preto = "D";
    private String rei_Branco = "r", rei_Preto = "R";

    public Pecas() {

    }

    

//1 - Peças pretas, 2 - Peças brancas//
    public String peao(int cor) {

        if (cor == 1) {
            return peao_Branco;
        } else {
            return peao_Preto;
        }

    }

    public String torre(int cor) {

        if (cor == 1) {
            return torre_Branco;
        } else {
            return torre_Preto;
        }

    }

    public String bispo(int cor) {

        if (cor == 1) {
            return bispo_Branco;
        } else {
            return bispo_Preto;
        }
    }

    public String cavalo(int cor) {

        if (cor == 1) {
            return cavalo_Branco;
        } else {
            return cavalo_Preto;
        }
    }

    public String dama(int cor) {

        if (cor == 1) {
            return dama_Branco;
        } else {
            return dama_Preto;
        }
    }

    public String rei(int cor) {

        if (cor == 1) {
            return rei_Branco;
        } else {
            return rei_Preto;
        }
    }
}
