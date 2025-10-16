package models;

import javax.persistence.*;
import play.db.jpa.Model;

@Entity
public class Estoque extends Model {
    public String nome;
    public String localizacao;

    @Enumerated(EnumType.STRING)
    public Status status;

    public Estoque() {
        this.status = Status.ATIVO;
    }
}
