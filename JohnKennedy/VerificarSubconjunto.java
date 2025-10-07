import java.util.Scanner;

public class VerificarSubconjunto {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- INGRESO DEL CONJUNTO A ---
        System.out.print("Ingrese el tamaño del conjunto A: ");
        int tamA = sc.nextInt(); // Leemos el tamaño del conjunto A
        int[] conjuntoA = new int[tamA]; // Creamos el arreglo A

        // Llenamos el conjunto A
        System.out.println("Ingrese los elementos del conjunto A:");
        for (int i = 0; i < tamA; i++) {
            conjuntoA[i] = sc.nextInt();
        }

        // --- INGRESO DEL CONJUNTO B ---
        System.out.print("Ingrese el tamaño del conjunto B: ");
        int tamB = sc.nextInt(); // Leemos el tamaño del conjunto B66
        int[] conjuntoB = new int[tamB]; // Creamos el arreglo B

        // Llenamos el conjunto B
        System.out.println("Ingrese los elementos del conjunto B:");
        for (int i = 0; i < tamB; i++) {
            conjuntoB[i] = sc.nextInt();
        }

        // --- VERIFICAMOS SI A ES SUBCONJUNTO DE B ---
        boolean esSubconjunto = verificarSubconjunto(conjuntoA, conjuntoB);

        // --- MOSTRAMOS EL RESULTADO ---
        if (esSubconjunto) {
            System.out.println("✅ El conjunto A es subconjunto del conjunto B.");
        } else {
            System.out.println("❌ El conjunto A NO es subconjunto del conjunto B.");
        }

        sc.close(); // Cerramos el Scanner
    }

    /**
     * Método que verifica si todos los elementos del conjunto A
     * están contenidos dentro del conjunto B.
     *
     * @param A conjunto que queremos comprobar si es subconjunto
     * @param B conjunto principal
     * @return true si A es subconjunto de B, false en caso contrario
     */
    public static boolean verificarSubconjunto(int[] A, int[] B) {
        // Recorremos cada elemento del conjunto A
        for (int i = 0; i < A.length; i++) {
            boolean encontrado = false; // Bandera para saber si el elemento está en B

            // Recorremos el conjunto B para buscar el elemento de A
            for (int j = 0; j < B.length; j++) {
                if (A[i] == B[j]) {
                    encontrado = true; // Se encontró el elemento
                    break; // Salimos del ciclo interno
                }
            }

            // Si algún elemento de A no se encuentra en B, A no es subconjunto
            if (!encontrado) {
                return false;
            }
        }

        // Si todos los elementos de A fueron encontrados en B
        return true;
    }
}
