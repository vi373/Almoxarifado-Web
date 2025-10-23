package controllers;

import models.Usuario;
import models.Status;
import models.Perfil;
import play.mvc.Controller;

public class Usuarios extends Controller {

    public static void form() {
        render();
    }

    public static void salvar(Usuario usuario, String senha) {
        if (usuario.nome == null || usuario.nome.trim().isEmpty()) {
            flash.error("Nome é obrigatório.");
            form();
        }
        if (usuario.email == null || usuario.email.trim().isEmpty()) {
            flash.error("E-mail é obrigatório.");
            form();
        }
        if (usuario.login == null || usuario.login.trim().isEmpty()) {
            flash.error("Login é obrigatório.");
            form();
        }
        if (senha == null || senha.trim().isEmpty()) {
            flash.error("Senha é obrigatória.");
            form();
        }
        if (usuario.perfil == null) {
            flash.error("Perfil é obrigatório.");
            form();
        }
        Usuario existente = Usuario.find("byLogin", usuario.login).first();
        if (existente != null) {
            flash.error("Este login já está em uso.");
            form();
        }
        usuario.setSenha(senha);
        usuario.status = Status.ATIVO;
        usuario.save();
        session.put("usuarioLogado", usuario.login);
        session.put("usuarioNome", usuario.nome);
        session.put("usuarioPerfil", usuario.perfil.name());
        Materiais.form(null);
    }
}
