package compiler.syntax.nonTerminal;

public class Sentencia extends NonTerminal {
	private boolean  isReturn;
	private int valorReturn;
	private boolean isLogicReturn;

	public Sentencia() {
		super();
		// TODO Auto-generated constructor stub
		this.isReturn = false;
	}

	public boolean isReturn() {
		return isReturn;
	}

	public void setReturn(boolean isReturn) {
		this.isReturn = isReturn;
	}

	public int getValorReturn() {
		return valorReturn;
	}

	public void setValorReturn(int valorReturn) {
		this.valorReturn = valorReturn;
	}

	public boolean isLogicReturn() {
		return isLogicReturn;
	}

	public void setLogicReturn(boolean isLogicReturn) {
		this.isLogicReturn = isLogicReturn;
	}
	

	
}
