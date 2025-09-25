package Bloco2;

public class Portaria {
    int idade;
    boolean autorizado;

    public static boolean podeEntrarFesta (int idade){
        if (idade < 18) {
         return false;
        }
        return true;
    }
}
