/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package appcontrolnominas;

/**
 *
 * @author luisd
 */
public class Empleado {
    /* Atributo que identifica el nombre de un empleado */
    private String nombre;
    /* Atributo que identifica los apellidos de un empleado */
    private String apellidos;
    /* Atributo que identifica el salario diario de un empleado */
    private double salarioDia;
    /* Atributo que identifica otros ingresos de un empleado */
    private double otrosIngresos;
    /* Atributo que identifica los pagos por salud de un empleado */
    private double pagosCCSS;
    /* Atributo que identifica el aporte de pensiones de un empelado */
    private double aportePesiones;
    /* Atributo que identifica la cantidad d edias trabajados por un empleado */
    private int diasTrabajados;
    /* Atributo que identifica el cargo de un empleado */
    private TipoCargo cargo;
    /* Atributo que identifica el genero de un empelado */
    private TipoGenero genero;
    
    public Empleado(String nombre, String apellidos, double salarioDia, double otrosIngresos, double pagosCCSS, double aportePensiones, int diasTrabajados, TipoCargo cargo, TipoGenero genero){
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.salarioDia = salarioDia;
        this.otrosIngresos = otrosIngresos;
        this.pagosCCSS = pagosCCSS;
        this.aportePesiones = aportePensiones;
        this.diasTrabajados = diasTrabajados;
        this.cargo = cargo;
        this.genero = genero;          
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public String getApellidos(){
        return apellidos;
    }
    
    public double getSalarioDia(){
        return salarioDia;
    }
    
    public double getOtrosIngresos(){
        return otrosIngresos;
    }
    
    public double getPagosCCSS(){
        return pagosCCSS;
    }
    
    public double getAportePensiones(){
        return aportePesiones;
    }
    
    public int getDiasTrabajados(){
        return diasTrabajados;
    }
    
    public TipoCargo getCargo(){
        return cargo;
    }
    
    public TipoGenero getGenero(){
        return genero;
    }
    
    public double calacularNomina(){
        return((salarioDia + diasTrabajados) + otrosIngresos - pagosCCSS - aportePesiones);
    }
}
