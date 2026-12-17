package Xadrez;

public class Tabuleiro {

    String[][] tab_xadrez = new String[10][10];
    Pecas pecas = new Pecas();
    Movimento movimento = new Movimento();
// Inicializa a matriz do tabuleiro, sendo de tamanho 10 x 10 para comportar as coordenadas//   

    public String[] lista_pecas(int cor) {
        String[] lista = {pecas.torre(cor), pecas.cavalo(cor), pecas.bispo(cor), pecas.dama(cor), pecas.rei(cor), pecas.bispo(cor), pecas.cavalo(cor), pecas.torre(cor)};
        return lista;
    }

    public Tabuleiro() {
        //construtor//
        coordenadas();
        montar_tabuleiro();
        mostrar_tabuleiro();
        movimento.mov_peao(6, 6, 5, 5, tab_xadrez);
        mostrar_tabuleiro();
        movimento.mov_peao(5, 5, 4, 5, tab_xadrez);
        mostrar_tabuleiro();
    }

    public void coordenadas() {
        String[][] arrayCoord = {{"8", "7", "6", "5", "4", "3", "2", "1"}, {"a", "b", "c", "d", "e", "f", "g", "h"}};
        for (int h = 0; h < 4; h++) {
            for (int i = 2; i < tab_xadrez.length; i++) {
                tab_xadrez[9][i] = arrayCoord[1][i - 2];

                tab_xadrez[h + 2][i] = ".";
                tab_xadrez[8][i] = " ";
            }
        }

        for (int m = 8; m < 10; m++) {
            for (int n = 0; n < 2; n++) {
                tab_xadrez[m][n] = " ";
            }
        }
        //Imprime as coordenadas de 'a' a 'h', e "limpa" o meio do tabuleiro//

        for (int j = 0; j < 8; j++) {
            tab_xadrez[j][0] = arrayCoord[0][j];
            tab_xadrez[j][1] = " ";
        }

        for (int k = 0; k < tab_xadrez.length; k++) {
            for (int l = 0; l < tab_xadrez.length; l++) {
                if (tab_xadrez[k][l] == null) {
                    tab_xadrez[k][l] = ".";
                }
            }
        }
    }

    public void montar_tabuleiro() {
        
        String[] ordem_cima = lista_pecas(1);
        String[] ordem_baixo = lista_pecas(2);
        
        int j = 0;
        for (int i = 2; i < 10; i++) {
            tab_xadrez[0][i] = ordem_cima[j];
            //tab_xadrez[1][i] = pecas.peao(1);
            
            tab_xadrez[5][5] = pecas.cavalo(1);
            
            //tab_xadrez[6][i] = pecas.peao(2);
            tab_xadrez[7][i] = ordem_baixo[j];
            j++;
        }
    }

    public void mostrar_tabuleiro() {
        for (int i = 0; i < tab_xadrez.length; i++) {
            for (int j = 0; j < tab_xadrez.length; j++) {
                System.out.print(tab_xadrez[i][j]);
            }
            System.out.println("");
        }
    }
    
    
}
