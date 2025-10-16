package controllers;

import play.mvc.*;
import play.mvc.Http.*;

public class Seguranca extends Controller {
    @Before
    static void verificarLogin() {
        String action = request.action;
        if (action.startsWith("Materiais.") || action.startsWith("Usuarios.")) {
            if (session.get("usuarioLogado") == null) {
                flash.error("Faça login para acessar essa funcionalidade.");
                Logins.form();
            }
        }
    }
}
