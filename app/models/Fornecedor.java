package models;

import javax.persistence.*;
import play.db.jpa.Model;
import play.data.validation.Required;

@Entity
public class Fornecedor extends Model {
    @Required
    public String nome;
    @Required
    public String email;
    public String telefone;
    public String cnpj; // ou cpf dependendo do fornecedor
    @Enumerated(EnumType.STRING)
    public Status status;

    @OneToOne
    public Usuario usuario;
}
