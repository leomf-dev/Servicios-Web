package com.socket.controlador;
import java.util.HashSet;
import java.util.Set;
public class ControladorEquipo {
	
	private Set<String> data;
	
	public ControladorEquipo() {
		data=new HashSet<>();
	}
	
	public void adicionar(String nom) {
		if(!data.contains(nom))
			data.add(nom);
	}

	public void eliminar(String nom) {
		data.remove(nom);
	}
	
	
	
	public Set<String> getData() {
		return data;
	}

	public void setData(Set<String> data) {
		this.data = data;
	}
	
}

