package compiler.syntax.nonTerminal;

public class CuerpoFunction extends NonTerminal {
	
	private String id;
	private int linea;
	private int valor;
	private boolean isLogicReturn;

	public CuerpoFunction() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public int getLinea() {
		return linea;
	}

	public void setLinea(int linea) {
		this.linea = linea;
	}

	public int getValor() {
		return valor;
	}

	public void setValor(int valor) {
		this.valor = valor;
	}

	public boolean isLogicReturn() {
		return isLogicReturn;
	}

	public void setLogicReturn(boolean isLogicReturn) {
		this.isLogicReturn = isLogicReturn;
	}
	
	
	
	

}
