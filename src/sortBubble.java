
public class sortBubble {

    public sortBubble() {

    }

    public void sortAscendente(int[] numeros) {
        int tamaño = numeros.length;
        for (int i = 0; i < tamaño; i++) {
            for (int j = 0; j < tamaño - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }
        printArray(numeros);
    }

    public void sortDescendente(int[] numeros) {
        int tamaño = numeros.length;
        for (int i = 0; i < tamaño; i++) {
            for (int j = 0; j < tamaño - 1 - i; j++) {
                if (numeros[j] < numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }
        printArray(numeros);
    }

    public static void printArray(int[] numeros) {
        System.out.print("[");
        for (int i = 0; i < numeros.length; i++) {
            if (i < numeros.length - 1) {
                System.out.print(numeros[i] + ", ");
            } else {
                System.out.print(numeros[i]);
            }
        }
        System.out.println("]");
    }

}
