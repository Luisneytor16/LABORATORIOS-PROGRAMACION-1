
package pkg05.laboratorioplaneta;

//Definimos la enumeracion que representacion los tipos de planetas segun su tamaño
enum tipoPlaneta {
    GASEOSO, TERRESTRE, ENANO
}

/**
 * Esta clase define objetos de un tipo Planeta con un nombre, cantidad de
 * satelites, masa, volumen, diametro, distancia al sol, tipo de planeta y si es
 * observable o no
 * 
 */
public class Planeta {
    
    //Atributos de instancia con valores por defecto
    private String nombre = null;                   // Nombre del planeta
    private int numeroSatelites = 0;                //Cantidad de satelites naturales
    private double masaKg = 0.0;                    //Masa en kilogramos
    private double volumenKm3 = 0.0;                //Volumen en kilometros cubicos
    private int diametroKm = 0;                     //Diametro en kilometros
    private int distanciaMediaSol = 0;              //Distancia media al sol en millones en km
    private tipoPlaneta tipo = tipoPlaneta.ENANO;   //tipo del planeta (valor por defecto)
    private boolean visibleSinInstrumentos = false; //Si puede observarse a simple vista
    
    //Constructor que recibe los valores iniciales de todos los atributos
    public Planeta(String nombre, int numeroSatelistes, double masaKg, double volumenKm3,
            int diametroKm, int distanciaMediaSol, tipoPlaneta tipo, boolean visibleSinInstrumentos){
        this.nombre = nombre;
        this.numeroSatelites = numeroSatelites;
        this.masaKg = masaKg;
        this.volumenKm3 = volumenKm3;
        this.diametroKm = diametroKm;
        this.distanciaMediaSol = distanciaMediaSol;
        this.tipo = tipo;
        this.visibleSinInstrumentos = visibleSinInstrumentos;
    }
    
    //Metodo que muestra en consola todos los datos del planeta
    public void mostrarInformacion(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Numero de satelistes: " + numeroSatelites);
        System.out.println("Masa (Kg): " + masaKg);
        System.out.println("Volumen (Km3): " + volumenKm3);
        System.out.println("Diametro (Km): " + diametroKm);
        System.out.println("Distancia media al Sol (millones de km): " + distanciaMediaSol);
        System.out.println("Tipo de planeta: " + tipo);
        System.out.println("Visible sin instrumentos: " + visibleSinInstrumentos);   
    }
    
    //Metodo que calcula y devuelve la densidad como masa dividida entre volumen
    public double calcularDensidad(){
        //Se debe verificar que el volumen no sea cero para evitar division por cero
        if (volumenKm3 == 0){
            return 0;
        }
        return masaKg /volumenKm3;
    }
    
    //Metodo que determina si el planeta es considerado exterior
    public boolean esPlanetaExterior(){
        float limite = (float) (149597870 * 3.4);
                
        /* Un planeta exterior esta situado mas alla del cinturon de asteroides */
        /* El cinturon se encuentra entre 2,1 y 3,4 UA (UA = 149.597.870 km) */
        if (distanciaMediaSol > limite){
            return true;
        } else{
            return false;
        }
    }
}
