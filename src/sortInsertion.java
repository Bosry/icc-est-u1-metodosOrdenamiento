
public class sortInsertion {

    public sortInsertion() {

    }

    public void sortAscendente(int[] numeros) {
        int tamanio = numeros.length;
        for (int i = 1; i < tamanio; i++) {
            int j = i;
            int aux = numeros[i];
            while (j > 0 && aux < numeros[j - 1]) {
                numeros[j] = numeros[j - 1];
                j = j - 1;
                numeros[j] = aux;
            }
        }
        printArray(numeros);
    }

    public void sortDescendente(int[] numeros) {
        int tamanio = numeros.length;
        for (int i = 1; i < tamanio; i++) {
            int j = i;
            int aux = numeros[i];
            while (j > 0 && aux > numeros[j - 1]) {
                numeros[j] = numeros[j - 1];
                j = j - 1;
                numeros[j] = aux;
            }
        }
        printArray(numeros);
    }

    public void nombresAscendente(String[] nombres) {
        int tamanio = nombres.length;
        for (int i = 1; i < tamanio; i++) {
            String aux = nombres[i];
            int j = i - 1;
            while (j >= 0 && aux.compareToIgnoreCase(nombres[j]) < 0) {
                nombres[j + 1] = nombres[j];
                j--;
            }
            nombres[j + 1] = aux;
        }
        printArrayNombres(nombres);
    }

    public void nombresDescendente(String[] nombres) {
        int tamanio = nombres.length;
        for (int i = 1; i < tamanio; i++) {
            String aux = nombres[i];
            int j = i - 1;
            while (j >= 0 && aux.compareToIgnoreCase(nombres[j]) > 0) {
                nombres[j + 1] = nombres[j];
                j--;
            }
            nombres[j + 1] = aux;
        }
        printArrayNombres(nombres);
    }

    public void personasNombres(Persona[] personas) {
        int tamanio = personas.length;
        for (int i = 1; i < tamanio; i++) {
            Persona aux = personas[i];
            int j = i - 1;
            while (j >= 0 && aux.getnombre().compareToIgnoreCase(personas[j].getnombre()) < 0) {
                personas[j + 1] = personas[j];
                j--;
            }
            personas[j + 1] = aux;
        }
        printArrayPersonas(personas);
    }

    public void personasEdad(Persona[] personas) {
        int tamanio = personas.length;
        for (int i = 1; i < tamanio; i++) {
            Persona aux = personas[i];
            int j = i - 1;
            while (j >= 0 && aux.getEdad() < personas[j].getEdad()) {
                personas[j + 1] = personas[j];
                j--;
            }
            personas[j + 1] = aux;
        }
        printArrayPersonas(personas);
    }

    public void printArrayPersonas(Persona[] personas) {
        for (Persona print : personas) {
            System.out.println(print);
        }
    }

    public static void printArrayNombres(String[] nombres) {
        System.out.print("[");
        for (int i = 0; i < nombres.length; i++) {
            if(i < nombres.length - 1){
            System.out.print(nombres[i] + ", ");
            }else{
                System.out.print(nombres[i]);
            }
        }
        System.out.println("]");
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
