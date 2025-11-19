package compiler.syntax.nonTerminal;

public class Ref extends NonTerminal {
	private boolean isRegistro;
	private String id;
	private String campo;
	private boolean isLogica;
	
	public Ref() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Ref(boolean isRegistro, String id, boolean isLogica) {
		super();
		this.isRegistro = isRegistro;
		this.id = id;
		this.isLogica = isLogica;
	}
	
	public Ref(boolean isRegistro) {
		super();
		this.isRegistro = isRegistro;
	}

	public Ref(boolean isRegistro, String id) {
		super();
		this.isRegistro = isRegistro;
		this.id = id;
	}

	public boolean isRegistro() {
		return isRegistro;
	}
	
	

	public void setRegistro(boolean isRegistro) {
		this.isRegistro = isRegistro;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public boolean isLogica() {
		return isLogica;
	}

	public void setLogica(boolean isLogica) {
		this.isLogica = isLogica;
	}

	public String getCampo() {
		return campo;
	}

	public void setCampo(String campo) {
		this.campo = campo;
	}
	
	
}
