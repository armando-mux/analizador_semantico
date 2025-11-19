package compiler.syntax.nonTerminal;

import java.util.ArrayList;

import es.uned.lsi.compiler.semantic.type.TypeIF;

public class DeclCampos extends NonTerminal {
	private ArrayList<DeclCampo> array = new ArrayList<DeclCampo>();
	private boolean error = false;

	public boolean isError() {
		return error;
	}

	public void setError(boolean error) {
		this.error = error;
	}

	public DeclCampos(ArrayList<DeclCampo> array) {
		super();
		this.array = array;
	}

	public DeclCampos() {
		super();
	}

	public ArrayList<DeclCampo> getArray() {
		return array;
	}

	public void setArray(ArrayList<DeclCampo> array) {
		this.array = array;
	}
	
	public void addArray(DeclCampo d) {
		this.array.add(d);
	}
	
	public ArrayList<String> getNombres() {
		ArrayList<String> nombres = new ArrayList<String>();
		for (int i = 0; i < this.array.size(); i++) {
			nombres.add(this.array.get(i).getId());
		}
		return nombres;
	}
	
	public ArrayList<TypeIF> getTipos() {
		ArrayList<TypeIF> tipos = new ArrayList<TypeIF>();
		for (int i = 0; i < this.array.size(); i++) {
			tipos.add(this.array.get(i).getTipo());
		}
		return tipos;
	}
}
