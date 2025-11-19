package compiler.semantic.symbol;

import java.util.ArrayList;

import compiler.syntax.nonTerminal.DeclParametro;
import es.uned.lsi.compiler.semantic.ScopeIF;
import es.uned.lsi.compiler.semantic.symbol.SymbolBase;
import es.uned.lsi.compiler.semantic.type.TypeIF;

/**
 * Class for SymbolProcedure.
 */

// TODO: Student work
//       Include properties to characterize procedure calls

public class SymbolProcedure extends SymbolBase {

	/**
	 * Constructor for SymbolProcedure.
	 * 
	 * @param scope The declaration scope.
	 * @param name  The symbol name.
	 * @param type  The symbol type.
	 */
	private ArrayList<DeclParametro> parametros;
	
	public SymbolProcedure(ScopeIF scope, String name, TypeIF type) {
		super(scope, name, type);
	}
	public SymbolProcedure (ScopeIF scope, String name, TypeIF type, ArrayList<DeclParametro> parametros) {
		super(scope, name, type);
		this.parametros = parametros;
	}
	public ArrayList<DeclParametro> getParametros() {
		return parametros;
	}

	public void setParametros(ArrayList<DeclParametro> parametros) {
		this.parametros = parametros;
	}
	
	public ArrayList<Boolean> getTipos() {
		ArrayList<Boolean> a = new ArrayList<Boolean>();
		if (this.parametros != null) {
			for (int i = 0 ; i < this.parametros.size(); i++) {
				for (int k = 0; k < this.parametros.get(i).getIds().size(); k++) {
					if (this.parametros.get(i).getTipo().getName().equals("LOGICO")) {
						a.add(true);
					} else if (this.parametros.get(i).getTipo().getName().equals("ENTERO")) {
						a.add(false);
					}
				}
			
			}
			return a;
		} else {
			return null;
		}
	}
}
