package compiler.syntax.nonTerminal;

public class TipoRetorno extends NonTerminal {
	
	private boolean isLogico;

	public boolean isLogico() {
		return isLogico;
	}

	public void setLogico(boolean isLogico) {
		this.isLogico = isLogico;
	}

	public TipoRetorno(boolean isLogico) {
		super();
		this.isLogico = isLogico;
	}

	public TipoRetorno() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
