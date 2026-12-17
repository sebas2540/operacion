package modelo;

public class Fraccion {
    //ATRIBUTOS

    public int numerador;
    public int denominador;
    public String tipoFraccion;
    //MÉTODOS

    @Override
    public String toString() {
        return  numerador + "/"+ denominador + " Tipo de fraccion: "+ tipoFraccion;
        
       
    }  
}
