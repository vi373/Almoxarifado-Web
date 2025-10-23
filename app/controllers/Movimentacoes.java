package controllers;

import models.Movimentacao;
import models.Material;
import play.mvc.Controller;
import java.util.List;

public class Movimentacoes extends Controller {

    public static void form() {
        List<Material> materiais = Material.find("status = ?1", models.Status.ATIVO).fetch();
        render(materiais);
    }

    public static void salvar(Movimentacao m) {
        if (m.material == null) {
            flash.error("Selecione um material.");
            form();
        }
        if (m.quantidade == null || m.quantidade <= 0) {
            flash.error("Quantidade inválida.");
            form();
        }
        // atualiza estoque do material
        Material mat = Material.findById(m.material.id);
        if ("SAIDA".equalsIgnoreCase(m.tipo)) {
            if (mat.quantidade < m.quantidade) {
                flash.error("Quantidade insuficiente em estoque.");
                form();
            } else {
                mat.quantidade -= m.quantidade;
                mat.save();
            }
        } else {
            mat.quantidade += m.quantidade;
            mat.save();
        }
        m.save();
        flash.success("Movimentação registrada com sucesso.");
        listar();
    }

    public static void listar() {
        List<Movimentacao> movs = Movimentacao.findAll();
        render(movs);
    }
}
