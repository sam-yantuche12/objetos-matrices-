public class main{
    public static void main(string[] args){
     //data json
     static data [][]= {
        {"juanito","10","1.1","m"},
        {"maria", "25", "3.5", "f"},
        {"pablo", "7", "0.8", "m"},
        {"lucia", "15", "2.2", "f"},
        {"roberto", "30", "4.7", "m"},
        {"ana", "12", "1.9", "f"},
        {"carlos", "5", "0.5", "m"},
        {"sofia", "18", "3.1", "f"},
        {"javier", "22", "2.8", "m"},
        {"diana", "9", "1.3", "f"},
        {"pedro", "14", "2.0", "m"},
    };

    for( int i = 0; i < data.length;i++){
       

        int edad = Integer.parseINT(data[i][1]);
        int altura = Integer.parseDouble(data[i][2]);
        char genero = data[i][3].charAT(0);

        alumno alumno1 = new (data[i][0],edad,altura,genro);
    }
    }
}