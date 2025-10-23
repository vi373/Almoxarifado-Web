package Jobs;

import play.jobs.*;
import play.*;
import models.*;

@OnApplicationStart
public class Inicializador extends Job {
    public void doJob() {
        try {
            if (Usuario.find("byLogin", "admin").first() == null) {
                Departamento dept = new Departamento("Administração", 0);
                dept.save();

                Usuario admin = new Usuario();
                admin.nome = "Administrador";
                admin.login = "admin";
                admin.email = "admin@local";
                admin.perfil = Perfil.ADMINISTRADOR;
                admin.setSenha("admin");
                admin.status = Status.ATIVO;
                admin.departamento = dept;
                admin.save();

                // Exemplo de fornecedor
                Fornecedor f = new Fornecedor();
                f.nome = "Fornecedor Exemplo";
                f.email = "fornecedor@ex.com";
                f.telefone = "0000-0000";
                f.status = Status.ATIVO;
                f.save();

                // Exemplo de estoque e material
                Estoque e = new Estoque();
                e.nome = "Almoxarifado Principal";
                e.localizacao = "Rua Central, 100";
                e.save();

                Material m = new Material();
                m.nome = "Caneta Esferográfica";
                m.codigo = "CAN-001";
                m.categoria = "EXPEDIENTE";
                m.quantidade = 100;
                m.descricao = "Caneta azul";
                m.estoque = e;
                m.save();

                Logger.info("Dados iniciais criados (admin/admin).");
            } else {
                Logger.info("Admin já existe.");
            }
        } catch (Exception e) {
            Logger.error(e, "Erro ao inicializar dados");
        }
    }
}
