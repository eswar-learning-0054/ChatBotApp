package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.service.BotService;

/**
 * Servlet implementation class BotServlet
 */

public class BotServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private BotService botService =new BotService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BotServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userMessage=request.getParameter("message");
		String botReply =botService.getReply(userMessage);
		response.setContentType("text/plain");
		response.getWriter().write(botReply);
		// TODO Auto-generated method stub
		//doGet(request, response);
	}

}
