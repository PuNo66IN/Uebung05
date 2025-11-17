package p2;

public class P2_main {

	public static void main(String[] args) {
		// Deklaration und Initialisierung des Arrays
        int[] numbers = {3,7,2,9,5,9,1,11};	//ein Array von 0...7 mit beliebigen Zahlenwerten > 0

        // Deklaration und Initialisierung der Variablen
        int max = -1;			//der Wert muss kleiner als die kleinste Zahl im Array sein
        int minIndex = -111;	//der Wert muss <=0 sein
        int i;
        

        // Suche nach dem größten Wert und dem kleinsten Index
        for (i = 0; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                minIndex = i;
            }
        }

        // Ausgabe der Ergebnisse
        System.out.println("Größter Wert: " + max);
        System.out.println("Kleinster Index mit diesem Wert: " + minIndex);

	}

}
