package Bloco1;

public class Funcionarios {
    private String nome;
    private int idade;
    private double[] salarios;
    private double media = 0;

    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.idade);
        for (double salario : salarios) {
            System.out.println(salario);
        }
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setSalarios(double[] salarios) {
        this.salarios = salarios;
    }

    public void setMedia(double media) {
        this.media = media;
    }

    public void imprimirMediaSalarial(){
        double mediaSalarial = 0;
        for (double salario : salarios){
            mediaSalarial += salario;
        }
        mediaSalarial /= salarios.length;
        System.out.println("Média salarial " + mediaSalarial);
        this.media = mediaSalarial;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double[] getSalarios() {
        return salarios;
    }

    public double getMedia() {
        return media;
    }
}
