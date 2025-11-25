package Servicos;

import Entidades.Pessoa;
import Execoes.DomainExecption;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cadastro {
    private List<Pessoa> pessoas = new ArrayList<>();

    public void addPessoa(Pessoa pessoa){
        pessoas.add(pessoa);
    }
    public Pessoa getPessoaCPF(String CPF) throws DomainExecption {
        for (Pessoa pessoa : pessoas) {
            if(Objects.equals(CPF, pessoa.getCPF()))
                return pessoa;
        }
        return null;
    }

    public boolean removePessoa(String CPF) throws DomainExecption {
        if (getPessoaCPF(CPF) == null) {
            return false;
        }
        pessoas.remove(getPessoaCPF(CPF));
        return true;
    }

    public List<Pessoa> listar() {
        return pessoas;
    }

}
