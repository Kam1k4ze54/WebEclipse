package Modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Persona implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L; 
	
	
	private String nombre;
	private String apellido;
	private int edad;
	private String clave;
	
	private static List<Persona> personas;
	public Persona() {
		if(personas == null)
		{
			personas = new ArrayList<>();
			personas.add(new Persona("Carlos", "Iniguez", 25, "carlos123"));
			personas.add(new Persona("Pedro", "Iniguez", 24, "pedro123"));
			personas.add(new Persona("Pablo", "Iniguez", 25, "pablo123"));
			personas.add(new Persona("Nicole", "Iniguez", 25, "nicole123"));
			
		}
	} // Constructor obligatorio
	public Persona(String nombre, String apellido, int edad, String clave) {  //Constructor opcional
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.clave = clave;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	public String getClave() {
		return clave;
	}
	
	public void setClave(String clave) {
		this.clave = clave;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return this.nombre + " " + this.apellido;
	};
	
	public List<Persona> getAll(){
		return personas;
	}
	
	public Persona existeUsuario(String nombre, String clave) {
		
		for(Persona persona: personas) {
			if(persona.getNombre().equals(nombre) && persona.getClave().equals(clave))
				return persona;
		}
		return null;
	}
	
}