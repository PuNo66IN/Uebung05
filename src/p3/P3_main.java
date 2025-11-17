package p3;

public class P3_main {

	public static void main(String[] args) {
		        // Ursprüngliche Matrix
		        int[][] matrix = {
		            {1, 2, 3},
		            {4, 5, 6},
		            {7, 8, 9}
		        };

		        // (a) Erhöhe jedes Element um 1 und gib die Matrix aus
		        System.out.println("Matrix nach Erhöhung um 1:");
		        for (int i = 0; i < matrix.length; i++) {
		            for (int j = 0; j < matrix[i].length; j++) {
		                matrix[i][j] += 1;
		                System.out.print(matrix[i][j] + " ");
		            }
		            System.out.println();
		        }

		        // (b) Berechne die Summe aller Elemente
		        int summe = 0;
		        for (int[] zeile : matrix) {
		            for (int wert : zeile) {
		                summe = summe + wert;
		            }
		        }
		        System.out.println("\nSumme der Elemente: " + summe);

		        // (c) Drehe die Matrix um 90 Grad im Uhrzeigersinn
		        int[][] gedreht = new int[3][3];
		        for (int i = 0; i < 3; i++) {
		            for (int j = 0; j < 3; j++) {
		                gedreht[j][2 - i] = matrix[i][j];
		            }
		        }

		        System.out.println("\nMatrix nach 90° Drehung im Uhrzeigersinn:");
		        for (int[] zeile : gedreht) {
		            for (int wert : zeile) {
		                System.out.print(wert + " ");
		            }
		            System.out.println();
		        }
		    }

}
