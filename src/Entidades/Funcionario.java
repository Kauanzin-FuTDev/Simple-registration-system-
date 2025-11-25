package Entidades;

public class Funcionario extends Pessoa{
    double salario;

    public Funcionario(String nome, String cpf, double salario) {
        super(nome, cpf);
        this.salario = salario;
    }
    private double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("O salario é : %.2f\n", getSalario());
    }
}
