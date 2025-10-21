public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = {10, 0, -5, 5, 15, 2};

        //System.out.println("Array Original: ");
        //sortBubble arregloOrd = new sortBubble();
        //arregloOrd.printArray(numeros);
        //System.out.println("Ordenado Ascendente: ");
        //arregloOrd.sortAscendente(numeros);
        //System.out.println("Ordenado Descendente: ");
        //arregloOrd.sortDescendente(numeros);
        System.out.println("Estudiante: Bryan Santos");
        System.out.println("Metodo de Seleccion: ");
        sortSelection arregloSelec = new sortSelection();
        System.out.println("Original: ");
        arregloSelec.printArray(numeros);
        System.out.println("Ordenado Ascendente: ");
        arregloSelec.sortAscendente(numeros);
        System.out.println("Ordenado Descendente: ");
        arregloSelec.sortDescendente(numeros);
    }

}