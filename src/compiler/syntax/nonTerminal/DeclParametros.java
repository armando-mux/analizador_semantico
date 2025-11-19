package compiler.syntax.nonTerminal;

import java.util.ArrayList;

public class DeclParametros extends NonTerminal{

	private ArrayList<DeclParametro> parametros;

	public DeclParametros() {
		super();
		this.parametros = new ArrayList<DeclParametro>();
		
	}

	public DeclParametros(ArrayList<DeclParametro> parametros) {
		super();
		this.parametros = parametros;
	}

	public ArrayList<DeclParametro> getParametros() {
		return parametros;
	}

	public void setParametros(ArrayList<DeclParametro> parametros) {
		this.parametros = parametros;
	}
	
	public void addParametro(DeclParametro p) {
		this.parametros.add(0, p);
	}
	
	public int getNumParametros() {
		int num = 0;
		for (DeclParametro dp:this.parametros) {
			num = num + dp.size();
		}
		return num;
	}
}
