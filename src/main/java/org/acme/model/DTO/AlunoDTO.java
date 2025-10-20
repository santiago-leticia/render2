package org.acme.model.DTO;

/*
* model guardas os atributos o que voce tem na base de dados
* DTO VAI MOVIMENTAR O DADOS DENTRO DA CONSULTA
* e quando é coisa especifica para usar
* exemplo quando vai ser a consulta de tal pessoa
* */
public class AlunoDTO {
    private String nome;
    private String email;

    public AlunoDTO() {

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
