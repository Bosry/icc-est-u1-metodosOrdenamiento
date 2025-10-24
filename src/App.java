
public class App {

    public static void main(String[] args) throws Exception {
        int[] numeros = {10, 0, -5, 5, 15, 2};
        String[] nombres = {"Pedro", "Ana", "Maria", "Luis", "Juan"};
        Persona[] personas = {
            new Persona("Pedro", 30),
            new Persona("Ana", 25),
            new Persona("Maria", 28)
        };

        //System.out.println("Array Original: ");
        //sortBubble arregloOrd = new sortBubble();
        //arregloOrd.printArray(numeros);
        //System.out.println("Ordenado Ascendente: ");
        //arregloOrd.sortAscendente(numeros);
        //System.out.println("Ordenado Descendente: ");
        //arregloOrd.sortDescendente(numeros);
        System.out.println("Estudiante: Bryan Santos");
        //System.out.println("Metodo de Seleccion: ");
        //System.out.println("Metodo Insercion");
        //sortSelection arregloSelec = new sortSelection();\
        sortInsertion arregloIns = new sortInsertion();
        //System.out.println("Meteodo Insercion");
        //System.out.println("Original");
        //System.out.println("Array de Nombres Original: ");
        System.out.println("Array de Personas Original: ");
        //arregloSelec.printArray(numeros);
        //arregloIns.printArray(numeros);
        //arregloIns.printArrayNombres(nombres);
        arregloIns.printArrayPersonas(personas);
        //System.out.println("Ordenado Ascendente");
        //System.out.println("Ordenado por Nombre Ascendente: ");
        //System.out.println("Ordenado por NOMBRES de Personas: ");
        System.out.println("Ordenado por EDAD de Personas: ");
        //arregloSelec.sortAscendente(numeros);
        //arregloIns.sortAscendente(numeros);
        //arregloIns.nombresAscendente(nombres);
        //arregloIns.personasNombres(personas);
        arregloIns.personasEdad(personas);
        //System.out.println("Ordenado Descendente");
        //System.out.println("Ordenado por Nombres Descendente: ");
        //arregloIns.sortDescendente(numeros);
        //arregloSelec.sortDescendente(numeros);
        //arregloIns.nombresDescendente(nombres);
    }

}
