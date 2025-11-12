package com.student.controller;

import com.student.dao.StudentDAO;
import com.student.model.Student;
import jakarta.servlet.*; import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*; import java.io.IOException;
import java.net.URLEncoder; import java.nio.charset.StandardCharsets;
import java.util.List;

@WebServlet("/student")
public class StudentController extends HttpServlet {
    private StudentDAO dao;
    @Override public void init(){ dao = new StudentDAO(); }

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action"); if(action==null) action="list";
        switch(action){
            case "new":   forward(req, resp, "/views/student-form.jsp"); break;
            case "edit":  showEdit(req, resp); break;
            case "delete": delete(req, resp); break;
            default: list(req, resp);
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action"); if(action==null) action="";
        switch(action){
            case "insert": insert(req, resp); break;
            case "update": update(req, resp); break;
            default: resp.sendRedirect("student?action=list");
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Student> students = dao.getAll();
        req.setAttribute("students", students);
        forward(req, resp, "/views/student-list.jsp");
    }

    private void showEdit(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        req.setAttribute("student", dao.getById(id));
        forward(req, resp, "/views/student-form.jsp");
    }

    private void insert(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Student s = new Student(
            req.getParameter("studentCode"),
            req.getParameter("fullName"),
            req.getParameter("email"),
            req.getParameter("major")
        );
        boolean ok = dao.insert(s);
        redirectMsg(resp, ok?"Student added successfully!":"Failed to add student!");
    }

    private void update(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Student s = new Student();
        s.setId(Integer.parseInt(req.getParameter("id")));
        s.setFullName(req.getParameter("fullName"));
        s.setEmail(req.getParameter("email"));
        s.setMajor(req.getParameter("major"));
        boolean ok = dao.update(s);
        redirectMsg(resp, ok?"Student updated successfully!":"Failed to update student!");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        boolean ok = dao.delete(id);
        redirectMsg(resp, ok?"Student deleted successfully!":"Failed to delete student!");
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp, String view)
            throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher(view); rd.forward(req, resp);
    }
    private void redirectMsg(HttpServletResponse resp, String msg) throws IOException {
        resp.sendRedirect("student?action=list&message="+ URLEncoder.encode(msg, StandardCharsets.UTF_8));
    }
}
