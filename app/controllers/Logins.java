package controllers;

import models.Usuario;
import play.mvc.Controller;

public class Logins extends Controller {
	public static void form() {
	    render();
	}

	public static void autenticar(String login, String senha) {
	    Usuario u = Usuario.autenticar(login, senha);
	    if (u == null) {
	        flash.error("Login ou senha incorretos.");
	        form();
	    } else {
	        session.put("usuarioLogado", u.login);
	        session.put("usuarioNome", u.nome);
	        session.put("usuarioPerfil", u.perfil.name());
	        session.put("perfil", Usuarios.perfil.toString());

	        Materiais.form(null);
	    }
	}


	public static void logout() {
	    session.clear();
	    flash.success("Você saiu do sistema.");
	    Application.index();
	}

}
