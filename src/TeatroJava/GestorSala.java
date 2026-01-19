package TeatroJava;

public class GestorSala {
    public static void inicializarMatriz(char[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = 'L';
            }
        }
    }

    public static void mostrarSala(char[][] sala) {
        for (int i = 0; i < sala.length; i++) {
            for (int j = 0; j < sala[i].length; j++) {
                System.out.print(sala[i][j]);
            }
            System.out.println();
        }
    }

    public static boolean reservarAsiento(char[][] sala, int fila, int columna) {
        if (fila >= sala.length && fila < 0 && columna >= sala[fila].length || columna < 0) {
            return false;
        }
        if (sala[fila][columna] == 'X') {//comparando porque hay 2 iguales
            return false;
        }
        sala[fila][columna] = 'X';//asignanado porque solo hay 1 igual
        return true;
    }
}


