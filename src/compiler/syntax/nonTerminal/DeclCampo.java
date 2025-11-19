package compiler.syntax.nonTerminal;

import es.uned.lsi.compiler.semantic.type.TypeIF;

public class DeclCampo extends NonTerminal {
	private String id;
	private TypeIF tipo;
	
	public DeclCampo(String id, TypeIF tipo) {
		super();
		this.id = id;
		this.tipo = tipo;
	}

	public DeclCampo() {
		super();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public TypeIF getTipo() {
		return tipo;
	}

	public void setTipo(TypeIF tipo) {
		this.tipo = tipo;
	}
	
	
}
