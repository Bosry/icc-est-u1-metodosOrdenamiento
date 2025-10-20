public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = {10, 0, -5, 5, 15, 2};

        System.out.println("Array Original: ");
        sortBubble arregloOrd = new sortBubble();
        arregloOrd.printArray(numeros);
        System.out.println("Ordenado Ascendente: ");
        arregloOrd.sortAscendente(numeros);
        System.out.println("Ordenado Descendente: ");
        arregloOrd.sortDescendente(numeros);
    }
}
