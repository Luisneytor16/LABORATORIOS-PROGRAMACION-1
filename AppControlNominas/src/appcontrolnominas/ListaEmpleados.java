/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package appcontrolnominas;
import java.util.Vector;

/**
 *
 * @author luisd
 */
public class ListaEmpleados {
    
    //Atributo que identifica un vector de empleados
    public Vector lista;
    /* Atributo que identifica el total de la empresa */
    public double totalNomina = 0;
    
    /**
     * Costructor de la clase ListaEmpleados
     */
    
    public ListaEmpleados(){
        lista = new Vector(); //Crea el vector de empelados
    }
    
    /**
     * Metedo que agrega un empleado a la lista de emepleado
     * 
     * @param a Parametro que define un empleado a agregar a la lista de
     * empleados
     */
    public void agregarEmpleado(Empleado a){
        lista.add(a);
    }
    
    /**
     * Metodo que calcula la nomina total mensual de la empresa
     * 
     * @return La nomina total mensual de la empresa
     */
    public double calcularTotalNomina(){
        for(int i = 0; i < lista.size(); i++){
        /* Recorre el vector de empleados */
        //Obtiene un elemento de la lista de empleados
        Empleado e = (Empleado) lista.elementAt(i);
        //Calcula el salario de un empleado y lo totaliza
        totalNomina = totalNomina + e.calacularNomina();
     }
        return totalNomina;
    }
    /**
     * Metodo que convierte los datos de lista de empleados en una matriz
     */
    public String [][] obtenerMatriz(){
        //Se crea la matriz
        String datos [][] = new String[lista.size()][3];
        
        //Recorre el vector de empleados
        for (int i = 0; i < lista.size(); i++){
            //Obtiene un elemento de la lista d emepleados
            Empleado e = (Empleado) lista.elementAt(i);
            /*Coloca el nombre del empleado en la primera columana de la matriz */
            datos[i][0] = e.getNombre();
            /*Coloca los apellidos del empleado en la segunda columna de la matriz */
            datos[i][1] = e.getApellidos();
            /* Coloca el salario del empleado en la tercera columna de la matriz */
            datos[i][2] =Double.toString(e.calacularNomina());
            //Va acumulando el total de nomina mensual de la empresa
            totalNomina = totalNomina + e.calacularNomina();
        }
        return datos;
    }
    
    /**
     * Metodo que convierte los datos de lista d empleados a texto
     */
    public String convertirTexto(){
        String texto = "";
        for (int i = 0; i < lista.size(); i++){//Recorre el vector de empleados
            //Obtiene un elemento de la lista de empleados
            Empleado e = (Empleado) lista.elementAt(i);
            //Concatena en una variable String los datos de un empleado
            texto = texto+ "Nombre = " + e.getNombre() + "\n" + "Apellidos = " 
                    + e.getApellidos() + "\n" + "Cargo = " 
                    + e.getCargo() + "\n" + "Genero" + e.getGenero()
                    + "\n" + "Salario = $" + e.getSalarioDia() + "\n"
                    + "Dias trabajados = " + e.getDiasTrabajados() + "\n"
                    + "Otros ingresos = $" + e.getOtrosIngresos() + "\n"
                    + "Pagos saludo = $" +e.getPagosCCSS() + "\n"
                    + "Aportes pensiones = $" + e.getAportePensiones() + "\n----------\n";
        }
        //Concatena en una varible String el total de la nomina
        texto = texto + "Total nomina = $" + String.format("%.2f", calcularTotalNomina());
        return texto;
    }
}
