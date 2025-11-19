package compiler.syntax.nonTerminal;

public class Literal extends NonTerminal {

	private boolean tipo; // si True es un booleano, si false el literal es un numero
	private String valor;

	public Literal(boolean tipo) {
		super();
		this.tipo = tipo;
	}

	public Literal(boolean tipo, String valor) {
		super();
		this.tipo = tipo;
		this.valor = valor;
	}

	public Literal() {
		super();
	}

	public boolean isTipo() {
		return tipo;
	}

	public void setTipo(boolean tipo) {
		this.tipo = tipo;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	
}