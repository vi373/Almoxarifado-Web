package controllers;

import models.Fornecedor;
import models.Status;
import play.mvc.Controller;
import java.util.List;

public class Fornecedores extends Controller {

    public static void form() {
        render();
    }

    public static void salvar(Fornecedor f) {
        if (f.nome == null || f.nome.trim().isEmpty()) {
            flash.error("Nome é obrigatório.");
            form();
        }
        if (f.email == null || f.email.trim().isEmpty()) {
            flash.error("E-mail é obrigatório.");
            form();
        }
        if (f.id == null) {
            f.status = Status.ATIVO;
        }
        f.save();
        flash.success("Fornecedor salvo com sucesso.");
        listar(null);
    }

    public static void listar(String termo) {
        List<Fornecedor> list;
        if (termo == null || termo.trim().isEmpty()) {
            list = Fornecedor.find("status = ?1", Status.ATIVO).fetch();
        } else {
            list = Fornecedor.find("(lower(nome) like ?1 or lower(email) like ?1) and status = ?2",
                    "%" + termo.toLowerCase() + "%", Status.ATIVO).fetch();
        }
        render(list, termo);
    }

    public static void editar(Long id) {
        Fornecedor f = Fornecedor.findById(id);
        renderTemplate("Fornecedores/form.html", f);
    }

    public static void remover(Long id) {
        Fornecedor f = Fornecedor.findById(id);
        f.status = Status.INATIVO;
        f.save();
        listar(null);
    }
}
