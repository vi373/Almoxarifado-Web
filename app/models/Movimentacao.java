package models;

import javax.persistence.*;
import java.util.Date;
import play.db.jpa.Model;

@Entity
public class Movimentacao extends Model {

    public Date dataMovimentacao;

    @ManyToOne
    public Material material;

    public Integer quantidade;

    public String tipo; // "ENTRADA" ou "SAIDA"

    public String observacao;

    public Movimentacao() {
        this.dataMovimentacao = new Date();
    }
}
