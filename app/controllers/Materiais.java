package controllers;

import models.Material;
import play.mvc.Controller;
import java.util.List;

public class Materiais extends Controller {

    public static void form(Object object) {
        render();
    }

    public static void salvar(Material material) {
        validation.required(material.nome).message("O nome do material é obrigatório.");
        validation.required(material.categoria).message("A categoria é obrigatória.");
        validation.required(material.codigo).message("O código é obrigatório.");
        validation.min(material.quantidade, 1).message("A quantidade deve ser maior que zero.");

        if (validation.hasErrors()) {
            flash.error("Formulário possui erros");
            params.flash();
            validation.keep();
            render("Materiais/form.html", material);
        }

        material.save();
        flash.success("Material cadastrado com sucesso!");
        listar(null);
    }

    public static void listar(String termo) {
        List<Material> materiais;
        if (termo == null || termo.trim().isEmpty()) {
            materiais = Material.find("status = ?1", models.Status.ATIVO).fetch();
        } else {
            materiais = Material.find("(lower(nome) like ?1 or lower(codigo) like ?1) and status = ?2",
                    "%" + termo.toLowerCase() + "%", models.Status.ATIVO).fetch();
        }
        render(materiais, termo);
    }

    public static void editar(Long id) {
        Material material = Material.findById(id);
        renderTemplate("Materiais/form.html", material);
    }

    public static void remover(Long id) {
        Material material = Material.findById(id);
        if (material != null) {
            material.status = models.Status.INATIVO;
            material.save();
            flash.success("Material removido com sucesso!");
        } else {
            flash.error("Material não encontrado.");
        }
        listar(null);
    }
}
