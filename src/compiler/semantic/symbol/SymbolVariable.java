package compiler.semantic.symbol;

import java.util.ArrayList;

import compiler.semantic.type.TypeRecord;
import es.uned.lsi.compiler.semantic.ScopeIF;
import es.uned.lsi.compiler.semantic.symbol.SymbolBase;
import es.uned.lsi.compiler.semantic.type.TypeIF;

/**
 * Class for SymbolVariable.
 */

// TODO: Student work
//       Include properties to characterize variables

public class SymbolVariable extends SymbolBase {

	/**
	 * Constructor for SymbolVariable.
	 * 
	 * @param scope The declaration scope.
	 * @param name  The symbol name.
	 * @param type  The symbol type.
	 */

	private ArrayList<Integer> valores;
	private int valorInt;
	private int address;

	public int getAddress() {
		return address;
	}

	public void setAddress(int address) {
		this.address = address;
	}

	public SymbolVariable(ScopeIF scope, String name, TypeIF type) {
		super(scope, name, type);
		if (this.getType() instanceof TypeRecord) {
			this.valores = new ArrayList<Integer>();
		}

	}

	public ArrayList<Integer> getValores() {
		return valores;
	}

	public void setValores(ArrayList<Integer> registro) {
		this.valores = registro;
	}

	public int getValor() {
		return valorInt;
	}

	public void setValor(int valorInt) {
		this.valorInt = valorInt;
	}

	public void setValorCampo(Integer i, String campo) {
		int index = ((TypeRecord) this.getType()).getNames().indexOf(campo.toLowerCase());
		this.valores.set(index, i);
	}

	public int getValorCampo(String campo) {
		
		int index = ((TypeRecord) this.getType()).getNames().indexOf(campo.toLowerCase());
		return this.valores.get(index);
	}

	public int getValorCampo(int i) {
		return valores.get(i);
	}

	public int size() {
		return valores.size();
	}
	

}
