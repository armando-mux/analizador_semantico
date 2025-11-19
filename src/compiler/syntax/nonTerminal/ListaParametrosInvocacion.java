package compiler.syntax.nonTerminal;
import java.util.ArrayList;

public class ListaParametrosInvocacion extends NonTerminal {
	
	private ArrayList<Boolean> tipos;

	public ListaParametrosInvocacion() {
		super();
		this.tipos = new ArrayList<Boolean>();
	}

	public ListaParametrosInvocacion(ArrayList<Boolean> isLogico) {
		super();
		this.tipos = isLogico;
	}

	public ArrayList<Boolean> getTipos() {
		return tipos;
	}

	public void setTipos(ArrayList<Boolean> tipos) {
		this.tipos = tipos;
	}
	public void addTipo(boolean a) {
		this.tipos.add(0, a);
	}
	
}
