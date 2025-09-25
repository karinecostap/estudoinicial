package Bloco2;

public class CalculadoraDois{
       public double exercicioDezoito(){
        double alturaFrancisco = 1.50;
        double alturaSara = 1.10;
        int anos = 0;

        while (alturaFrancisco <= alturaSara){
            alturaFrancisco += 0.02;
            alturaSara += 0.03;
            anos++;

            System.out.println("Francisco chegará na altura de Sara em " +anos + " anos");

        }
        return 0;
    }

    public void calculadora(int numeroDaTabu){
        for (int i = 0; i <= 10 ; i++) {
            System.out.println(i*numeroDaTabu);
            }
        }

    }
