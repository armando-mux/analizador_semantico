package compiler.syntax.nonTerminal;
import es.uned.lsi.compiler.semantic.type.TypeIF;

public class Tipo extends NonTerminal {
	private TypeIF tipo;

	public Tipo(TypeIF tipo) {
		super();
		this.tipo = tipo;
	}

	public Tipo() {
		super();
	}

	public TypeIF getTipo() {
		return tipo;
	}

	public void setTipo(TypeIF tipo) {
		this.tipo = tipo;
	}

}
