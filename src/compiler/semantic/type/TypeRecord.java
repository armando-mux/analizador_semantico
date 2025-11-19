package compiler.semantic.type;

import java.util.ArrayList;

import es.uned.lsi.compiler.semantic.ScopeIF;
import es.uned.lsi.compiler.semantic.type.TypeBase;
import es.uned.lsi.compiler.semantic.type.TypeIF;

/**
 * Class for TypeRecord.
 */

// TODO: Student work
//       Include properties to characterize records

public class TypeRecord extends TypeBase {

	/**
	 * Constructor for TypeRecord.
	 * 
	 * @param scope The declaration scope.
	 */
	private ArrayList<String> names;
	private ArrayList<TypeIF> campos;
	
	
	public TypeRecord(ScopeIF scope) {
		super(scope);
	}

	public TypeRecord(ScopeIF scope, String name, ArrayList<String> names, ArrayList<TypeIF> campos) {
		super(scope, name);
		this.names = names;
		this.campos = campos;
	}

	/**
	 * Constructor for TypeRecord.
	 * 
	 * @param scope The declaration scope.
	 * @param name  The name of the type.
	 */
	public TypeRecord(ScopeIF scope, String name) {
		super(scope, name);
	}

	/**
	 * Constructor for TypeRecord.
	 * 
	 * @param record The record to copy.
	 */
	public TypeRecord(TypeRecord record) {
		super(record.getScope(), record.getName());
	}

	/**
	 * Returns the size of the type.
	 * 
	 * @return the size of the type.
	 */
	@Override
	public int getSize() {
		// TODO: Student work
		return campos.size();
	}
	public ArrayList<String> getNames() {
		
		return names;
	}
	
	public ArrayList<TypeIF> getCampos() {
		return campos;
	}
}
