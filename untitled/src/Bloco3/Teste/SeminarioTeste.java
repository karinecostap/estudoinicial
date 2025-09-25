package Bloco3.Teste;

import Bloco3.Dominio.Aluno;
import Bloco3.Dominio.Local;
import Bloco3.Dominio.Professor;
import Bloco3.Dominio.Seminario;

public class SeminarioTeste {
    public static void main(String[] args) {
        Local local = new Local("Local: Plenário");
        Aluno aluno = new Aluno("Alexandre de Moraes", 55);
        Professor professor = new Professor("Lula", "Lavagem de dinheiro");
        Aluno[] alunosSeminario = {aluno};
        Seminario seminario = new Seminario("Título: Bolsonaro preso", alunosSeminario,local);

        Seminario[] seminariosDisponiveis = {seminario};

        professor.setSeminarios(seminariosDisponiveis);

        professor.imprime();
    }
}
