package compiler.syntax.nonTerminal;

public class Expresion extends NonTerminal {
	
	private boolean isLogica;
	private int valor;

	public Expresion() {
		super();
		
	}

	public Expresion(boolean isLogica) {
		super();
		this.isLogica = isLogica;
	}

	public boolean isLogica() {
		return isLogica;
	}

	public void setLogica(boolean isLogica) {
		this.isLogica = isLogica;
	}

	public int getValor() {
		return valor;
	}

	public void setValor(int valor) {
		this.valor = valor;
	}

	
}
