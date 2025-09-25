import Bloco1.Carro;
import Bloco1.Funcionarios;
import Bloco2.*;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
    Funcionarios funcionarios = new Funcionarios();
    funcionarios.setIdade(25);
    funcionarios.setNome("Karine");
    funcionarios.setSalarios(new double[] {1500, 1412,1518});
    funcionarios.imprimirMediaSalarial();
        System.out.println("média "+ funcionarios.getMedia());
    }
}
