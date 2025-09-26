package com.example.controller;

import com.example.dao.RecipeDAO;
import com.example.model.Recipe;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class RecipeController extends HttpServlet {
    private RecipeDAO dao = new RecipeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String action = req.getParameter("action");

            if ("detail".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Recipe r = dao.getRecipeById(id);
                req.setAttribute("recipe", r);
                req.getRequestDispatcher("/WEB-INF/view/recipeDetail.jsp").forward(req, resp);

            } else if ("form".equals(action)) {
                req.getRequestDispatcher("/WEB-INF/view/recipeForm.jsp").forward(req, resp);

            } else {
                req.setAttribute("recipes", dao.getAllRecipes());
                req.getRequestDispatcher("/WEB-INF/view/recipeList.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            throw new ServletException("Controller Error", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String action = req.getParameter("action");

            if ("update".equals(action)) {
                Recipe r = new Recipe();
                r.setId(Integer.parseInt(req.getParameter("id")));
                r.setTitle(req.getParameter("title"));
                r.setContent(req.getParameter("content"));
                r.setAuthor(req.getParameter("author"));

                String categoryName = req.getParameter("categoryName");
                if (categoryName == null || categoryName.isBlank()) {
                    throw new ServletException("카테고리 이름이 비어 있습니다.");
                }
                int categoryId = dao.getOrCreateCategoryId(categoryName);
                r.setCategoryId(categoryId);

                dao.updateRecipe(r);
                resp.sendRedirect("recipe?action=detail&id=" + r.getId());

            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                dao.deleteRecipe(id);
                resp.sendRedirect("recipe?action=list");

            } else { // insert
                Recipe r = new Recipe();
                r.setTitle(req.getParameter("title"));
                r.setContent(req.getParameter("content"));
                r.setAuthor(req.getParameter("author"));

                String categoryName = req.getParameter("categoryName");
                if (categoryName == null || categoryName.isBlank()) {
                    throw new ServletException("카테고리 이름이 비어 있습니다.");
                }
                int categoryId = dao.getOrCreateCategoryId(categoryName);
                r.setCategoryId(categoryId);

                dao.insertRecipe(r);
                resp.sendRedirect("recipe?action=list");
            }

        } catch (Exception e) {
            throw new ServletException("Controller Error", e);
        }
    }
}
