package app;

import static spark.Spark.*;
import spark.ModelAndView;
import spark.template.mustache.MustacheTemplateEngine;
import java.util.*;
import model.Usuario;
import dao.UsuarioDAO;

public class Aplicacao {
    public static void main(String[] args) {
        port(4567);
        exception(Exception.class, (e, req, res) -> {
            res.status(500);
            e.printStackTrace();
          });
        staticFiles.location("/public"); // para css/js

        UsuarioDAO dao = new UsuarioDAO();

        // Listar usuários
        get("/usuarios", (req,res) -> {
            Map<String,Object> model = new HashMap<>();
            model.put("usuarios", dao.listAll());
            return new ModelAndView(model, "usuarios.mustache");
        }, new MustacheTemplateEngine());

        // Formulário de criação
        get("/usuarios/new", (req,res) -> new ModelAndView(null, "form_usuario.mustache"),
                                     new MustacheTemplateEngine());

        // Criar usuário
        post("/usuarios", (req,res) -> {
            dao.create(new Usuario(
              0,
              req.queryParams("nome"),
              req.queryParams("email")
            ));
            res.redirect("/usuarios");
            return "";
        });

        // Form para edição
        get("/usuarios/:id/edit", (req,res) -> {
            int id = Integer.parseInt(req.params("id"));
            Usuario u = dao.listAll()
                         .stream()
                         .filter(x->x.getId()==id)
                         .findFirst()
                         .orElse(null);
            Map<String,Object> model = new HashMap<>();
            model.put("usuario", u);
            return new ModelAndView(model, "form_usuario.mustache");
        }, new MustacheTemplateEngine());

        // Atualizar usuário
        post("/usuarios/:id", (req,res) -> {
            dao.update(new Usuario(
              Integer.parseInt(req.params("id")),
              req.queryParams("nome"),
              req.queryParams("email")
            ));
            res.redirect("/usuarios");
            return "";
        });

        // Excluir usuário
        post("/usuarios/:id/delete", (req,res) -> {
            dao.delete(Integer.parseInt(req.params("id")));
            res.redirect("/usuarios");
            return "";
        });
    }
}

