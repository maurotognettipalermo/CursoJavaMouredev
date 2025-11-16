package c00_helloworld;

public class HelloWorld {
    public static void main(String[] args) {
        //Variables
        String name = "Mauro";
        System.out.println(name);

        name = "itzmauroo";
        System.out.println(name);

        //name = 37; //Error, no podemos cambiar el tipo de dato, es un int y la variable es String

        int age = 25 ;
        System.out.println(age);

        //Inferencia de tipos
        var email = "maurito@gmail.com";
        System.out.println(email);

        var year = 2025;
        System.out.println(year);

        //Constantes

        final String EMAIL = "mauro@gmail.com"; //Las variables constantes se escriben en mayúscula
        //email = "maurito@gmail.com"; Ya no funciona porque la variable email ahora es una constante con final
        System.out.println(EMAIL);
    }
}
