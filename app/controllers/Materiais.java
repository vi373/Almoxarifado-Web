package controllers;

import models.Material;
import play.mvc.Controller;

public class Materiais extends Controller {

    public static void form(Object object) {
        render();
    }

    public static void salvar(Material material) {
        // Validação simples dos campos obrigatórios
        validation.required(material.nome).message("O nome do material é obrigatório.");
        validation.required(material.categoria).message("A categoria é obrigatória.");
        validation.required(material.codigo).message("O código é obrigatório.");
        validation.min(material.quantidade, 1).message("A quantidade deve ser maior que zero.");

        // Se houver erros, volta para o formulário com a mensagem
        if (validation.hasErrors()) {
            flash.error("Formulário possui erros");
            params.flash(); // mantém o que foi digitado
            validation.keep();
            render("Materiais/form.html", material);
        }

        // Salva no banco
        material.save();

        flash.success("Material cadastrado com sucesso!");
        listar();
    }

    public static void listar() {
        java.util.List<Material> materiais = Material.findAll();
        render(materiais);
    }

    public static void editar(Long id) {
        Material material = Material.findById(id);
        renderTemplate("Materiais/form.html", material);
    }

    public static void remover(Long id) {
        Material material = Material.findById(id);
        if (material != null) {
            material.delete();
            flash.success("Material removido com sucesso!");
        } else {
            flash.error("Material não encontrado.");
        }
        listar();
    }
}
