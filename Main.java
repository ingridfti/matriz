/* Fazer um programa para ler dois números inteiros M e N, e depois ler
uma matriz de M linhas por N colunas contendo números inteiros,
podendo haver repetições. Em seguida, ler um número inteiro X que
pertence à matriz. Para cada ocorrência de X, mostrar os valores à
esquerda, acima, à direita e abaixo de X, quando houver, conforme
exemplo. */

package application;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite quantas colunas vc deseja: ");
        int n = sc.nextInt();
        System.out.println("Digite quantas linhas vc deseja: ");
        int m = sc.nextInt();
        int[][] matrix = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // esse for é para imprimir a matriz na tela, para o usuario visualizar
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("Escolha um número da matriz: ");
        int num = sc.nextInt();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println();
                if (matrix[i][j] == num) {
                    System.out.print("Posição: " + i + "-" + j); // imprime a posiçao da matrix q o usuario escolheu
                    System.out.println();

                    if (j > 0) {
                        System.out.println("Esquerda: " + matrix[i][j - 1]);
                    }
                    if (j < n - 1) {
                        System.out.println("Direita: " + matrix[i][j + 1]);
                    }
                    if (i > 0) {
                        System.out.println("Acima: " + matrix[i - 1][j]);
                    }
                    if (i < m - 1) {
                        System.out.println("Abaixo: " + matrix[i + 1][j]);
                    }
                }
            }
        }
        sc.close();
    }
}
