package compiler.syntax.nonTerminal;

public class OperadorAritmetico extends NonTerminal {
	private boolean isMult;
	private int line;

	public OperadorAritmetico() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OperadorAritmetico(boolean isMult, int line) {
		super();
		this.isMult = isMult;
		this.line = line;
	}

	public boolean isMult() {
		return isMult;
	}

	public void setMult(boolean isMult) {
		this.isMult = isMult;
	}

	public int getLine() {
		return line;
	}

	public void setLine(int line) {
		this.line = line;
	}
	
	
}
