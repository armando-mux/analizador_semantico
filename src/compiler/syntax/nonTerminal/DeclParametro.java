package compiler.syntax.nonTerminal;
import java.util.ArrayList;
import es.uned.lsi.compiler.semantic.type.TypeIF;

public class DeclParametro extends NonTerminal {
	private ArrayList<String> ids;
	private TypeIF tipo;
	private boolean isRef;
	
	public DeclParametro() {
		super();
		
	}

	public DeclParametro(ArrayList<String> ids, TypeIF tipo, boolean isRef) {
		super();
		this.ids = ids;
		this.tipo = tipo;
		this.isRef = isRef;
	}

	public ArrayList<String> getIds() {
		return ids;
	}

	public void setIds(ArrayList<String> ids) {
		this.ids = ids;
	}

	public TypeIF getTipo() {
		return tipo;
	}

	public void setTipo(TypeIF tipo) {
		this.tipo = tipo;
	}

	public boolean isRef() {
		return isRef;
	}

	public void setRef(boolean isRef) {
		this.isRef = isRef;
	}
	
	public int size() {
		return this.ids.size();
	}
	
	
	
}
