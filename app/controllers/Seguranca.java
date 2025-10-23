package controllers;

import play.mvc.*;

public class Seguranca extends Controller {
    @Before
    static void verificarLogin() {
        // permite acesso às páginas de login e cadastro sem estar logado
        if (!request.action.equals("Logins.form") && !request.action.equals("Logins.cadastro") && !request.action.equals("Logins.logar")) {
            if (session.get("usuarioLogado") == null) {
                flash.error("Faça login para acessar essa funcionalidade.");
                Logins.form();
            }
        }
    }
}
