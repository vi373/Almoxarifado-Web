package controllers;

import models.Usuario;
import play.mvc.Controller;

public class Logins extends Controller {

    public static void form() {
        render("Logins/login.html");
    }

    public static void cadastro() {
        render("Logins/cadastro.html");
    }

    public static void logar(String login, String senha) {
        Usuario usuario = Usuario.autenticar(login, senha);
        if (usuario == null) {
            flash.error("Usuário ou senha inválidos!");
            form();
        } else {
            session.put("usuarioLogado", usuario.login);
            session.put("usuarioNome", usuario.nome);
            session.put("usuarioPerfil", usuario.perfil.name());
            flash.success("Bem-vindo, " + usuario.nome + "!");
            Application.home();
        }
    }

    public static void cadastrar(String nome, String email, String login, String senha, String perfil) {
        try {
            Usuario novo = new Usuario();
            novo.nome = nome;
            novo.email = email;
            novo.login = login;
            novo.setSenha(senha);
            novo.perfil = models.Perfil.valueOf(perfil);
            novo.save();

            flash.success("Cadastro realizado com sucesso!");
            form();
        } catch (Exception e) {
            flash.error("Erro ao cadastrar usuário. Verifique os dados.");
            cadastro();
        }
    }

    public static void logout() {
        session.clear();
        flash.success("Logout realizado com sucesso!");
        form();
    }
}
