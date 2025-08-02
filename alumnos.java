public class alumnos {
    string nombre;
    int edad;
    double altura;
    string genero;

    public alumnos(string nombre, int edad, double altura, char genero){
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
        this.genero = genero;

    }
    public void saludar(){
        System.out.println("hola" + nombre);

    }
}