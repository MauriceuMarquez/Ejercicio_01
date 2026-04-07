public class Hanoi {

    public static void main(String[] args) {
        // Llamada al método para resolver con 3 discos
        // Las torres se representan por números: 1 (Origen), 2 (Auxiliar), 3 (Destino)
        torresHanoi(3, 1, 2, 3);
    }

    // Método recursivo para la solución
    public static void torresHanoi(int discos, int torre1, int torre2, int torre3) {
        
        // Caso base: Si solo hay un disco, se mueve directamente al destino
        if (discos == 1) {
            System.out.println("Mover disco de torre " + torre1 + " a torre " + torre3);
        } else {
            // Paso A: Mover n-1 discos del origen al auxiliar
            torresHanoi(discos - 1, torre1, torre3, torre2);
            
            // Paso B: Mover el disco grande al destino final
            System.out.println("Mover disco de torre " + torre1 + " a torre " + torre3);
            
            // Paso C: Mover los n-1 discos del auxiliar al destino
            torresHanoi(discos - 1, torre2, torre1, torre3);
        }
    }
}