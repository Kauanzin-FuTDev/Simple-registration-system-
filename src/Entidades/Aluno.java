package Entidades;

public class Aluno extends Pessoa{
    double nota1;
    double nota2;

    public Aluno(String nome, String CPF,  double nota1, double nota2){
        super(nome,CPF);
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
    public double getNota1() {
        return nota1;
    }
    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }
    public double getNota2() {
        return nota2;
    }
    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    double calcularMedia(){
        return (getNota1() + getNota2()) / 2;
    }

    String GetSituacao(){
        String situacao;
        if(calcularMedia()>= 7)
            return situacao = "Aprovado";
        else if(calcularMedia()>=4)
            return situacao = "Recuperacao";
        else
            return situacao = "Reprovado";
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.printf("A situacao dele é : %s\n",GetSituacao());
    }
}
