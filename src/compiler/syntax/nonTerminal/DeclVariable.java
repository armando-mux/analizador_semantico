package compiler.syntax.nonTerminal;

import java.util.ArrayList;

import es.uned.lsi.compiler.semantic.type.TypeIF;

public class DeclVariable extends NonTerminal {
	
	private ArrayList<String> identificadores = new ArrayList<String>();
	private TypeIF tipo;
	
	public DeclVariable() {
		super();
	}
	
	public DeclVariable(TypeIF tipo) {
		super();
		this.tipo = tipo;
	}

	public DeclVariable(ArrayList<String> identificadores, TypeIF tipo) {
		super();
		this.identificadores = identificadores;
		this.tipo = tipo;
	}

	public ArrayList<String> getIdentificadores() {
		return identificadores;
	}

	public void setIdentificadores(ArrayList<String> identificadores) {
		this.identificadores = identificadores;
	}

	public TypeIF getTipo() {
		return tipo;
	}

	public void setTipo(TypeIF tipo) {
		this.tipo = tipo;
	}
	
	public void addId(String id) {
		this.identificadores.add(id);
	}

}
