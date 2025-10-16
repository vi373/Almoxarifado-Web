package controllers;

import models.Usuario;
import models.Status;
import models.Perfil;
import play.mvc.Controller;
import play.mvc.Before;

public class Usuarios extends Controller {

public static Object perfil;

// Tela de cadastro de usuário
public static void form() {
    render();
}

// Salvar usuário
public static void salvar(Usuario usuario, String senha) {
    // Validações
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

    // Verifica se login já existe
    Usuario existente = Usuario.find("byLogin", usuario.login).first();
    if (existente != null) {
        flash.error("Este login já está em uso.");
        form();
    }

    // Preenche os campos restantes
    usuario.setSenha(senha);
    usuario.status = Status.ATIVO;
    usuario.save();

    // Cria sessão para o usuário logado
    session.put("usuarioLogado", usuario.login);
    session.put("usuarioNome", usuario.nome);
    session.put("usuarioPerfil", usuario.perfil.name());

    // Redireciona para a tela de cadastro de materiais
    Materiais.form(null);
}


}