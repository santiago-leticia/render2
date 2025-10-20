package org.acme.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.model.Aluno;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/*
* Fazia a conexao do banco de dados
* Esse arquivo vai ser mando o resources
* Tambem nessa parte vai ser feitos os comados do sql
* */
@ApplicationScoped //sgnificando, ele gerava uma estancia. Ele vai ser criando a sempre e so vai sai quando tiver sendo feito
//Com conceito de td, cada processo vai ser feito em um elemento separando e vai escolher por meio disso
//

public class AlunoRepository { //equivalente ao DAO
    //Responsavel pela comucação com a base
 @Inject  //
             //vai fazer uma inserção desse objeto e bem é fame ok
    DataSource dataSource;//gerenciado pelo Quarkus com as
    // informações que passei no application.properties
    //identico ao que fazem no DAO das aulas anteriores

    public void inserir (Aluno aluno) throws SQLException { //preparedStatement
        String sql = "Insert into alunos (nome,email) values (?,?)";
        try(Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, aluno.getNome());
            ps.setString(2, aluno.getEmail());
            ps.executeUpdate();
        }
        catch (SQLException e){ //lança exceção
            throw new SQLException();
        }
    }
    public List<Aluno> Relatorio(){
        String sql= "select * from alunos";
        List<Aluno> lista = new ArrayList<>();
        try(Connection con= dataSource.getConnection();
        PreparedStatement ps= con.prepareStatement(sql)){
            ResultSet rs= ps.executeQuery();
            while(rs.next()){
                Aluno aluno= new Aluno();
                aluno.setId(rs.getInt(1));
                aluno.setNome(rs.getString(2));
                aluno.setEmail(rs.getString(3));
                lista.add(aluno);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }
    public boolean RemoverPeloID(int id){
        String sql= "Delete from alunos where id=?";
        try(Connection con = dataSource.getConnection();
            PreparedStatement ps= con.prepareStatement(sql)
        ){
            ps.setInt(1,id);
            int linhasAfetads=ps.executeUpdate();
            return linhasAfetads>0;
        }catch (SQLException e){
            throw new RuntimeException("Erro de conexão");
        }
    }

    public boolean AtuliazarNome(int id, String nome) throws  SQLException{
        String sql= "UPDATE alunos SET nome=?, "+
                "WHERE id=?";
        try(Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,nome);
            ps.setInt(2,id);

            int linhasAfetas = ps.executeUpdate();
            return linhasAfetas>0;
        }catch (SQLException e){
            throw new RuntimeException("Erro de conexão");
        }

    }
}

