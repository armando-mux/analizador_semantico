package compiler.syntax.nonTerminal;

public class Parametro extends NonTerminal {
	private int tipoParametro; // 0 para cadenas, 1 para expresiones numericas, 2 para expresiones logicas
	private String cadena;
	public Parametro() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Parametro(String cadena) {
		super();
		this.cadena = cadena;
	}
	
	public Parametro(int tipoParametro) {
		super();
		this.tipoParametro = tipoParametro;
	}
	public Parametro(int tipoParametro, String cadena) {
		super();
		this.tipoParametro = tipoParametro;
		this.cadena = cadena;
	}
	public String getCadena() {
		return cadena;
	}
	public void setCadena(String cadena) {
		this.cadena = cadena;
	}
	public int getTipoParametro() {
		return tipoParametro;
	}
	public void setTipoParametro(int tipoParametro) {
		this.tipoParametro = tipoParametro;
	}
	public boolean isLogica() {
		if (this.tipoParametro == 1) {
			return false;
		} else {
			return true;
		}
	}
	
	

}
