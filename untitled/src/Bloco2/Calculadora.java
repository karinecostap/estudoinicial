package Bloco2;

public class Calculadora {

    public static void numero (int x) {
        System.out.println(x*x*x);
    }

    public static void numeroDivisao ( int k, int l) {
        System.out.println( k / l);
    }

    public static void numeroDivisao2( int k, int l) {
        System.out.println( k / l);
    }
    public boolean exercicioUm (int a, int b, int c){
       int soma = a+b;
       if (soma< c){
           return true;
       } else {
           return false;
       }
    }
    public int exercicioTres (int a, int b){
        int c;
        if (a == b){
            c=a+b;
        }
        else {
            c=a*b;
        }
    return c;
    }
    public double exercicioCinco (double salarioUsuario){
        final double salarioMinimo = 1518.0;
        double quantosSalarios = salarioMinimo/salarioUsuario;
        return quantosSalarios;
    }
    public double calculadoraSalario(double salarioBruto){
        if (salarioBruto <= 2200.0){
            return salarioBruto;
        }
        if (salarioBruto >= 2300.0 && salarioBruto <=3500.0){
            return (salarioBruto/0.1);
        }
        if (salarioBruto >= 3600.0 && salarioBruto <= 5000.0){
            return (salarioBruto/0.15);
        }
        if (salarioBruto >= 5100.0 && salarioBruto <= 7000.0){
            return (salarioBruto/0.20);
        }

        return (salarioBruto/0.25);
    }
    public double calculadoraImc(double peso, double altura){
        double imc = (peso/(altura*2));
        return imc;
    }
    public int parOuImpar(int numero) {
        if (numero % 2 == 0) {
            System.out.println("par");
        }

        System.out.println("impar");
        return numero;
    }
    public double exercicioSeis(double x){
        double resultado =(x * 1.05);
        return resultado;
    }
    public double exercicioDez(double a, double b, double c){
        return ((a+b+c)/3);
    }
    public String exercicioOnze(double a, double b, double c, double d){
      double mediaNotas = (a+b+c+d)/4;
       if (mediaNotas >= 7){
           return"Aprovado";
    }
       return "Reprovado";
    }
    }



