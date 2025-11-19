package compiler.syntax.nonTerminal;

public class OperadorRelacional extends NonTerminal {

	private boolean isDistinto;  // Valro que es True si el operador es distinto y False si es mayor
	private int line;

	public OperadorRelacional() {
		super();
		// TODO Auto-generated constructor stub
	}

	public boolean isDistinto() {
		return isDistinto;
	}

	public void setDistinto(boolean isDistinto) {
		this.isDistinto = isDistinto;
	}

	public OperadorRelacional(boolean isDistinto, int line) {
		super();
		this.isDistinto = isDistinto;
		this.line = line;
	}

	public int getLine() {
		return line;
	}

	public void setLine(int line) {
		this.line = line;
	}

	
}
