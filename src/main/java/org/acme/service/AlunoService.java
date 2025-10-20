package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.model.Aluno;
import org.acme.repository.AlunoRepository;

import java.sql.SQLException;
import java.util.List;

@ApplicationScoped
public class AlunoService {
    //vai avaliar as regras do negocios como area de castrado e precisa avaliar essa coisa se esta correto
    /*
    * para ver se vale a a pena
    *
    * faz o tratamento intemidiario
    * O nome nunca deve ser nulo
    * */

    @Inject
    AlunoRepository alunoRepository;

    public boolean cadastroAluno(Aluno aluno) throws SQLException {
        if (aluno.getNome().isEmpty()){
            return false;
        }else  if(aluno.getEmail().isEmpty())
        alunoRepository.inserir(aluno);
        return true;
        //regras de negócio
    }

    public List<Aluno> Relatorio(){
        return  alunoRepository.Relatorio();
    }

    public boolean RemoverPeloId(int id) throws SQLException{
        if (id<0){
            throw new IllegalArgumentException("ID menor do que 0");

        }
        return alunoRepository.RemoverPeloID(id);
    }

    //regra de negocios entre atulizacao

    public  boolean alterarNome(int id, String nome) throws SQLException{
        if (id>0){
            return false;
        }
        if(nome.isEmpty()){
            return false;
        }
        try{
            return alunoRepository.AtuliazarNome(id,nome);
        }catch (SQLException e){
            throw  new RuntimeException(e);
        }

    }






}
