package Entidades;

public class Pessoa {
    private String Nome;
    private String CPF;

    public Pessoa(String Nome, String CPF) {
        this.Nome = Nome;
        this.CPF = CPF;
    }
    public String getNome() {
        return Nome;
    }
    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public String getCPF() {
        return CPF;
    }
    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public void exibirDados(){
        System.out.printf("Nome do Pessoa: %s\n", this.getNome());
        System.out.printf("CPF do Pessoa: %s\n", this.getCPF());
    }
}
