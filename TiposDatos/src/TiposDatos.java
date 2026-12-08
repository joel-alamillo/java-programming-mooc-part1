public class TiposDatos {
    static void main() {

        //Tipos de datos
        byte tipoByte = 127;
        short tipoShort = 32000;
        int tipoInt = 2147483647;

        System.out.println("Tipobyte: " + tipoByte);
        System.out.println("tipoShort: " + tipoByte);
        System.out.println("Tipo int: " + tipoInt);

        //Character
        char tipoChar = 'A'; //Caracteres del juego unicode
        System.out.println("tipoChar: " + tipoChar);
        System.out.println("tipoChar: "+ (char) tipoByte);
    }
}