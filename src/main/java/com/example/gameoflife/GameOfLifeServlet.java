package com.example.gameoflife;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/api/*")
public class GameOfLifeServlet extends HttpServlet {
    private GameOfLife game;

    /**
     * Initialize servlet and create the server-side GameOfLife instance.
     * The default grid size is chosen to match the client canvas layout.
     */
    @Override
    public void init() throws ServletException {
        super.init();
        // keep server-side grid slightly smaller than canvas settings in index.html
        game = new GameOfLife(80, 120);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (path == null || "/state".equals(path)) {
            out.print(game.toJson());
            return;
        }
        resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
        out.print("{}");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (path == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.print("{}");
            return;
        }
        switch (path) {
            case "/step":
                game.step();
                out.print(game.toJson());
                break;
            case "/random":
                String pstr = req.getParameter("p");
                if (pstr != null) {
                    try {
                        double p = Double.parseDouble(pstr);
                        game.randomize(p);
                        out.print(game.toJson());
                    } catch (Exception e) {
                        resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                        out.print("{}");
                    }
                } else {
                    game.randomize();
                    out.print(game.toJson());
                }
                break;
            case "/clear":
                game.clear();
                out.print(game.toJson());
                break;
            case "/toggle":
                try {
                    int r = Integer.parseInt(req.getParameter("r"));
                    int c = Integer.parseInt(req.getParameter("c"));
                    game.toggle(r, c);
                    out.print(game.toJson());
                } catch (Exception e) {
                    resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    out.print("{}");
                }
                break;
            default:
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{}");
        }
    }
}
