package pkg05.laboratorioplaneta;





public class LaboratorioPlaneta {

   // Metodo principal donde se crean y muestran dos planetas
    public static void main(String[] args) {
        
        // Crear dos instancias de la clase Planeta con valores realistas
        Planeta tierra = new Planeta (
        "Tierra", 1, 5.972e24, 1.08321e12, 12742, 150000000, tipoPlaneta.TERRESTRE, true);
        
        Planeta jupiter = new Planeta(
        "Jupiter", 79, 1.89e27, 1.43128e15, 139820, 750000000, tipoPlaneta.GASEOSO, true);
        
        //Mostrar datos de la tierra
        System.out.println("---- Informacion de la Tierra----");
        tierra.mostrarInformacion();
        System.out.printf("Densidad: %.2f kg/km3%n", tierra.calcularDensidad());
        System.out.println("¿Es planeta exterior? " + tierra.esPlanetaExterior());
        
        System.out.println();
        
        //Mostrar datos de jupiter
        System.out.println("---- Informacion de Jupiter----");
        jupiter.mostrarInformacion();
        System.out.printf("Densidad: %.2f kg/km3%n", jupiter.calcularDensidad());
        System.out.println("¿Es planeta exterior? " + jupiter.esPlanetaExterior());
    }
    
}
