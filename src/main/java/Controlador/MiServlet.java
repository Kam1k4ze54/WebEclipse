package Controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import Modelo.Persona;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Carlitos")
public class MiServlet extends HttpServlet{


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		// 1. Obten datos de la solicitud que te envian
//		
//		
//		
//		//2. Si necesitas datos, pregunta al Modelo
//		
/
//		//3. Toma los datos (del modelo)  envialos a la vista
//		
//		//para mandar la lista de persona dentro del request, ("nombre cualquiera", lo que queremos mandar)
//		req.setAttribute("listita", personas); 
//
//		//getRequestDispatcher para enviar a cierta dirección, ("direccion de la vista"); seguido de .forward para mandar el request y el response
//		req.getRequestDispatcher("Vista/vista.jsp").forward(req, resp);  
		System.out.println("Entro a doGet");
		this.ruteador(req, resp);
		
	
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		this.ruteador(req, resp);
	}

	private void ruteador(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		// 1. Tengo que ver que ruta es
		System.out.println("Entro a ruteador");
		String ruta = req.getParameter("ruta");
		
		switch(ruta) {
		case "entrar": 
			this.entrar(req, resp);
		break;
		case "login": 
			this.login(req, resp);
		break;
		}
	}
	
	
	private void login(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1. Recibir parametros
		String usuario = req.getParameter("nombre");
		String clave = req.getParameter("clave");
		//2. Hablar con el modelo (si se necesita)
		Persona modelo = new Persona();
		Persona p = modelo.existeUsuario(usuario, clave);
		//3. Habla con la vista
		if(p != null) {
			req.setAttribute("personas", p.getAll()); 
			req.getRequestDispatcher("Vista/vista.jsp").forward(req, resp);
		}else {
			req.getRequestDispatcher("Vista/error.jsp").forward(req, resp);
		}
	}

	private void entrar(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		// Para devolver la vista
		System.out.println("Entro a entrar");
		resp.sendRedirect("Vista/Login.jsp");
	}
}