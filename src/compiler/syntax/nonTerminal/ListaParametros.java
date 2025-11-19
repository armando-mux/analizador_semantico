package compiler.syntax.nonTerminal;

import java.util.ArrayList;

public class ListaParametros extends NonTerminal {
	
	private ArrayList<String> ids;

	public ListaParametros() {
		super();
		this.ids = new ArrayList<String>();
		
	}

	public ArrayList<String> getIds() {
		return ids;
	}

	public void setIds(ArrayList<String> ids) {
		this.ids = ids;
	}

	public ListaParametros(ArrayList<String> ids) {
		super();
		this.ids = ids;
	}
	
	public void addId(String id) {
		this.ids.add(0, id);
	}
	
	
}
