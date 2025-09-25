package Bloco2;

public class ContaCorrente {
    int  numeroConta;
    Integer numeroAgencia;
    String nomeCliente ;
    String dataNascimento;
    Double saldoConta;
    Boolean contaAtiva = true;
    Double consultarSaldo;

    public static void pagarTributo(int saldoConta){

        System.out.println(saldoConta*0.9);

    }
}

