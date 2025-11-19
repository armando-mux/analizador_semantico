package compiler.syntax.nonTerminal;

public class ExprFuncion extends NonTerminal {
	
	private boolean isLogica;
	private boolean isProcedure;

	public ExprFuncion() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ExprFuncion(boolean isLogica) {
		super();
		this.isLogica = isLogica;
	}

	public boolean isLogica() {
		return isLogica;
	}

	public void setLogica(boolean isLogica) {
		this.isLogica = isLogica;
	}

	public boolean isProcedure() {
		return isProcedure;
	}

	public void setProcedure(boolean isProcedure) {
		this.isProcedure = isProcedure;
	}
	
	

}
