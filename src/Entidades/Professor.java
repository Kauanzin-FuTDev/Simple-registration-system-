package Entidades;

import Execoes.DomainExecption;

import java.util.ArrayList;
import java.util.List;

public class Professor extends Funcionario {
    private int aulas; //para ver quantas aulas esse professor deu
    private List<Aluno> alunos = new ArrayList<>();


    public Professor(String nome, String CPF, double salario,List<Aluno> alunos) {
        super(nome,CPF,salario);
        this.alunos = alunos;
    }
    public int getAulas() {
        return aulas;
    }

    public void setAulas(int Aulas) throws DomainExecption {
        if (Aulas < 1 || Aulas > 100)
            throw new DomainExecption("Numero de aulas invalido");

        this.aulas = Aulas;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }
    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("Aulas: %d\n", aulas);
        System.out.printf("Alunos: %s\n", alunos);
    }
}
