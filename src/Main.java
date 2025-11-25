import Entidades.Aluno;
import Entidades.Funcionario;
import Entidades.Pessoa;
import Entidades.Professor;
import Execoes.DomainExecption;
import Servicos.Cadastro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void inserirAluno(Cadastro cadastro) {
        String nome, cpf;
        double nota1, nota2;
        Scanner input = new Scanner(System.in);
        System.out.print("Coloque o Nome do aluno: ");
        nome = input.nextLine();
        System.out.print("Coloque o CPF do aluno: ");
        cpf = input.nextLine();
        System.out.print("Nota 1: ");
        nota1 = input.nextDouble();
        System.out.print("Nota 2: ");
        nota2 = input.nextDouble();

        Pessoa aluno = new Aluno(nome, cpf, nota1, nota2);
        cadastro.addPessoa(aluno);
    }
    static void inserirFuncionario(Cadastro cadastro) {
        String nome, cpf;
        double salario;
        Scanner input = new Scanner(System.in);

        System.out.print("Nome do funcionário: ");
        nome = input.nextLine();
        System.out.print("CPF do funcionário: ");
        cpf = input.nextLine();
        System.out.print("Salário: ");
        salario = input.nextDouble();

        Pessoa func = new Funcionario(nome, cpf, salario);
        cadastro.addPessoa(func);
    }
    static void inserirProfessor(Cadastro cadastro) {
        String nome, cpf;
        double salario;
        Scanner input = new Scanner(System.in);

        System.out.print("Nome do professor: ");
        nome = input.nextLine();
        System.out.print("CPF do professor: ");
        cpf = input.nextLine();
        System.out.print("Salário: ");
        salario = input.nextDouble();

        List<Aluno> alunos = new ArrayList<>();
        Pessoa prof = new Professor(nome, cpf, salario, alunos);
        cadastro.addPessoa(prof);
    }
    static void listarPessoas(Cadastro cadastro) {
        for (Pessoa p : cadastro.listar()) {
            p.exibirDados();
            System.out.println();
        }
    }
    static void buscarPessoa(Cadastro cadastro) throws DomainExecption {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite o CPF: ");
        String cpfBusca = input.nextLine();

        Pessoa encontrada = cadastro.getPessoaCPF(cpfBusca);
        if (encontrada != null) {
            encontrada.exibirDados();
        } else {
            System.out.println("Pessoa não encontrada.");
        }
    }
    static void removerPessoa(Cadastro cadastro) throws DomainExecption {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite o CPF da pessoa que deseja remover: ");
        String cpfRemover = input.nextLine();

        boolean removida = cadastro.removePessoa(cpfRemover);
        if (removida) {
            System.out.println("Pessoa removida com sucesso.");
        } else {
            System.out.println("CPF não encontrado.");
        }
    }




    public static void main(String[] args) throws DomainExecption {
        int opcao;
        Cadastro cadastro = new Cadastro();
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.print("\n========= MENU ========");
            System.out.print("\n1 - Cadastro de Alunos: ");
            System.out.print("\n2 - Cadastro de Funcionarios: ");
            System.out.print("\n3 - Cadastro de Professores: ");
            System.out.print("\n4 - Listar pessoas ");
            System.out.print("\n5 - Buscar pessoa : ");
            System.out.print("\n6 - Remover pessoa cpf: ");
            System.out.print("\n7 - Sair \n");
            System.out.print("Digite a opcao: ");
            opcao = input.nextInt();
            switch (opcao) {
                case 1: inserirAluno(cadastro); break;
                case 2: inserirFuncionario(cadastro); break;
                case 3: inserirProfessor(cadastro); break;
                case 4: listarPessoas(cadastro); break;
                case 5: buscarPessoa(cadastro); break;
                case 6: removerPessoa(cadastro); break;
                default:
                    break;
            }
        }

    }

}