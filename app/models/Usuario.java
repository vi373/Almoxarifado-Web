package models;

import play.db.jpa.Model;
import javax.persistence.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;

@Entity
public class Usuario extends Model {

    public String nome;
    public String email;

    @Column(unique = true)
    public String login;

    public String senhaHash;

    @Enumerated(EnumType.STRING)
    public Perfil perfil;

    @Enumerated(EnumType.STRING)
    public Status status;

    // 🔹 Campo que estava faltando:
    @ManyToOne
    public Departamento departamento;

    public Usuario() {
        this.status = Status.ATIVO;
        this.perfil = Perfil.ASSISTENTE;
    }

    public void setSenha(String senhaPlain) {
        this.senhaHash = sha256(senhaPlain);
    }

    private String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(input.getBytes());
            Formatter formatter = new Formatter();
            for (byte b : digest)
                formatter.format("%02x", b);
            return formatter.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static Usuario autenticar(String login, String senha) {
        Usuario u = Usuario.find("byLogin", login).first();
        if (u != null && u.status == Status.ATIVO && u.senhaHash.equals(u.sha256(senha))) {
            return u;
        }
        return null;
    }
}
