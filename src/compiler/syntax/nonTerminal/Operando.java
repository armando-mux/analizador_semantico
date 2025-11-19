package compiler.syntax.nonTerminal;

public class Operando extends NonTerminal {
	private String id;
	private int tipo; //este campo será: 0 si boolean, 1 si id, 2 si entero.

	public Operando() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Operando(String id) {
		super();
		this.id = id;
	}

	public Operando(String id, int tipo) {
		super();
		this.id = id;
		this.tipo = tipo;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public int getTipo() {
		return tipo;
	}

	public void setTipo(int tipo) {
		this.tipo = tipo;
	}
	
	

}
