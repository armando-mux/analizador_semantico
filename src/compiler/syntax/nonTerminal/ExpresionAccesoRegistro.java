package compiler.syntax.nonTerminal;



public class ExpresionAccesoRegistro extends NonTerminal {

	private int valor;
	private boolean isLogica;
	private String id;
	private String campo;
	public ExpresionAccesoRegistro(int valor) {
		super();
		this.valor = valor;
	}



	public ExpresionAccesoRegistro() {
		super();
		
	}



	public int getValor() {
		return valor;
	}

	public void setValor(int valor) {
		this.valor = valor;
	}



	public boolean isLogica() {
		return isLogica;
	}



	public void setLogica(boolean isLogica) {
		this.isLogica = isLogica;
	}



	public String getId() {
		return id;
	}



	public void setId(String id) {
		this.id = id;
	}



	public String getCampo() {
		return campo;
	}



	public void setCampo(String campo) {
		this.campo = campo;
	}

	
	
}
