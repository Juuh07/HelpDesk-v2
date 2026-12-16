package com.julia.helpdesk.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
public class Usuario{

    @Id
    private String idUsuario;
    private String nomeUsuario;
    private String senha;
    private Acesso acesso;
    
    public Usuario(String nomeUsuario, String senha, Acesso acesso){
        this.nomeUsuario = nomeUsuario;
        this.senha = senha;
        this.acesso = acesso;
    }

    public Usuario(){

    }
    
    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }

    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public Acesso getAcesso() { return acesso; }
    public void setAcesso(Acesso acesso) { this.acesso = acesso; }
}


