package compiler.code;

import java.util.Arrays;
import java.util.List;

import compiler.intermediate.*;
import compiler.semantic.type.TypeSimple;

import es.uned.lsi.compiler.code.ExecutionEnvironmentIF;
import es.uned.lsi.compiler.code.MemoryDescriptorIF;
import es.uned.lsi.compiler.code.RegisterDescriptorIF;
import es.uned.lsi.compiler.intermediate.OperandIF;
import es.uned.lsi.compiler.intermediate.QuadrupleIF;

/**
 * Class for the ENS2001 Execution environment.
 */

public class ExecutionEnvironmentEns2001 implements ExecutionEnvironmentIF {
	private final static int MAX_ADDRESS = 65535;
	private final static String[] REGISTERS = { ".PC", ".SP", ".SR", ".IX", ".IY", ".A", ".R0", ".R1", ".R2", ".R3",
			".R4", ".R5", ".R6", ".R7", ".R8", ".R9" };

	private RegisterDescriptorIF registerDescriptor;
	private MemoryDescriptorIF memoryDescriptor;
	private int contadorEq = 0;
	private int contadorNot = 0;
	private int contadorGr = 0;
	private int contadorWriteString = 0;
	private int contadorWriteBool = 0;

	/**
	 * Constructor for ENS2001Environment.
	 */
	public ExecutionEnvironmentEns2001() {
		super();
	}

	/**
	 * Returns the size of the type within the architecture.
	 * 
	 * @return the size of the type within the architecture.
	 */
	@Override
	public final int getTypeSize(TypeSimple type) {
		return 1;
	}

	/**
	 * Returns the registers.
	 * 
	 * @return the registers.
	 */
	@Override
	public final List<String> getRegisters() {
		return Arrays.asList(REGISTERS);
	}

	/**
	 * Returns the memory size.
	 * 
	 * @return the memory size.
	 */
	@Override
	public final int getMemorySize() {
		return MAX_ADDRESS;
	}

	/**
	 * Returns the registerDescriptor.
	 * 
	 * @return Returns the registerDescriptor.
	 */
	@Override
	public final RegisterDescriptorIF getRegisterDescriptor() {
		return registerDescriptor;
	}

	/**
	 * Returns the memoryDescriptor.
	 * 
	 * @return Returns the memoryDescriptor.
	 */
	@Override
	public final MemoryDescriptorIF getMemoryDescriptor() {
		return memoryDescriptor;
	}

	/**
	 * Translate a quadruple into a set of final code instructions.
	 * 
	 * @param cuadruple The quadruple to be translated.
	 * @return a quadruple into a set of final code instructions.
	 */
	@Override
	public final String translate(QuadrupleIF quadruple) {
		StringBuffer b = new StringBuffer();
		if (quadruple.getOperation().equals("AND")) {
			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String o2 = operacionGetAddress(quadruple.getSecondOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n"); // generar cuadrupla como un comentario (opcional)
			b.append("AND " + o1 + ", " + o2 + "\n");
			b.append("MOVE " + ".A " + ", " + r);
			return b.toString();
		}
		if (quadruple.getOperation().equals("ADD")) {

			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String o2 = operacionGetAddress(quadruple.getSecondOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n"); // generar cuadrupla como un comentario (opcional)
			b.append("ADD " + o1 + ", " + o2 + "\n");
			b.append("MOVE " + ".A " + ", " + r);
			return b.toString();
		} else if (quadruple.getOperation().equals("MV")) { // mueve el valor de una variable o temporal a otro

			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n"); // generar cuadrupla como un comentario (opcional)
			b.append("MOVE " + o1 + ", " + r);
			return b.toString();
		} else if (quadruple.getOperation().equals("VARGLOBAL")) {

			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n"); // generar cuadrupla como un comentario (opcional)
			b.append("MOVE " + o1 + ", " + r);
			return b.toString();
		} else if (quadruple.getOperation().equals("MVA")) {

			String o1 = operacionGetAddressAsValue(quadruple.getFirstOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n"); // generar cuadrupla como un comentario (opcional)
			b.append("MOVE " + o1 + ", " + r);
			return b.toString();
		} else if (quadruple.getOperation().equals("MVP")) {

			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n"); // generar cuadrupla como un comentario (opcional)
			b.append("MOVE " + o1 + ", " + ".R1\n");
			b.append("MOVE " + "[.R1]" + ", " + r);
			return b.toString();
		} else if (quadruple.getOperation().equals("STP")) {

			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n"); // generar cuadrupla como un comentario (opcional)
			b.append("MOVE " + r + ", " + ".R1\n");
			b.append("MOVE " + o1 + ", " + "[.R1]");
			return b.toString();
		} else if (quadruple.getOperation().equals("SUB")) {

			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String o2 = operacionGetAddress(quadruple.getSecondOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n"); // generar cuadrupla como un comentario (opcional)
			b.append("SUB " + o1 + ", " + o2 + "\n");
			b.append("MOVE " + ".A " + ", " + r);
			return b.toString();

		} else if (quadruple.getOperation().equals("HALT")) {
			b.append(";" + "HALT" + "\n");
			b.append("HALT");
			return b.toString();

		} else if (quadruple.getOperation().equals("MULT")) {
			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String o2 = operacionGetAddress(quadruple.getSecondOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n"); // generar cuadrupla como un comentario (opcional)
			b.append("MUL " + o1 + ", " + o2 + "\n");
			b.append("MOVE " + ".A " + ", " + r);
			return b.toString();

		} else if (quadruple.getOperation().equals("EQ")) {
			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String o2 = operacionGetAddress(quadruple.getSecondOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n");
			b.append("CMP " + o1 + ", " + o2 + "\n");
			b.append("MOVE #0, " + r + "\n");
			b.append("BZ /EQ_TRUE" + contadorEq + " \n");
			b.append("BR /EQ_END" + contadorEq + " \n");
			b.append("EQ_TRUE" + contadorEq + ": \n");
			b.append("MOVE #1, " + r + "\n");
			b.append("EQ_END" + contadorEq + ":");
			contadorEq++;
			return b.toString();

		} else if (quadruple.getOperation().equals("NOT")) {
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n");
			b.append("CMP " + r + ", #0 \n");
			b.append("BZ /ZERO" + contadorNot + " \n");
			b.append("MOVE #0, " + r + "\n");
			b.append("BR /ONE" + contadorNot + " \n");
			b.append("ZERO" + contadorNot + ": \n");
			b.append("MOVE #1, " + r + "\n");
			b.append("ONE" + contadorNot + ":");
			contadorNot++;
			return b.toString();

		} else if (quadruple.getOperation().equals("BRT")) {
			String r = operacionGetAddress(quadruple.getResult());
			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			b.append(";" + quadruple.toString() + "\n");
			b.append("CMP " + r + ", " + "#0 \n");
			b.append("BNZ /" + o1);
			return b.toString();
		
		} else if (quadruple.getOperation().equals("BRF")) {
			String r = operacionGetAddress(quadruple.getResult());
			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			b.append(";" + quadruple.toString() + "\n");
			b.append("CMP " + r + ", " + "#0 \n");
			b.append("BZ /" + o1);
			return b.toString();

		} else if (quadruple.getOperation().equals("BR")) {
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n");
			b.append("BR /" + r);
			return b.toString();
		
		} else if (quadruple.getOperation().equals("INL")) {
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n");
			b.append(r + ":");
			return b.toString();
			
		} else if (quadruple.getOperation().equals("GR")) {
			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String o2 = operacionGetAddress(quadruple.getSecondOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(";" + quadruple.toString() + "\n");
			b.append("CMP " + o1 + ", " + o2 + "\n");
			b.append("MOVE #0, " + r + "\n");
			b.append("BN /NEGATIVO" + contadorGr + " \n");
			b.append("BZ /NEGATIVO" + contadorGr + " \n");
			b.append("MOVE #1, " + r + "\n");
			b.append("NEGATIVO" + contadorGr + ":");
			contadorGr++;
			return b.toString();
		
		} else if (quadruple.getOperation().equals("NOP")){
			b.append(";" + quadruple.toString() + "\n");
			b.append("NOP");
			return b.toString();
			
		} else if (quadruple.getOperation().equals("WRITEINT")) {
			b.append(";" + quadruple.toString() + "\n");
			String r = operacionGetAddress(quadruple.getResult());
			b.append("WRINT " + r);
			return b.toString();
		
		} else if (quadruple.getOperation().equals("CADENA")) {
			b.append(";" + quadruple.toString() + "\n");
			String o1 = operacionGetAddress(quadruple.getFirstOperand());
			String r = operacionGetAddress(quadruple.getResult());
			b.append(o1 + ": DATA \"" + r + "\" \n");
			return b.toString();
		
		} else if (quadruple.getOperation().equals("WRITESTRING")) {
			b.append(";" + quadruple.toString() + "\n");
			String r = operacionGetAddress(quadruple.getResult());
			b.append("WRSTR /" + r);
			return b.toString();
			
		} else if (quadruple.getOperation().equals("WRITEBOOL")) {
			b.append(";" + quadruple.toString() + "\n");
			String r = operacionGetAddress(quadruple.getResult());
			b.append("CMP " + r + ", #0 \n");
			b.append("BZ /L_WRITEFALSE" + contadorWriteBool + " \n");
			b.append("WRSTR /L_true \n");
			b.append("BR /L_END" + contadorWriteBool + "\n");
			b.append("L_WRITEFALSE" + contadorWriteBool + ": \n");
			b.append("WRSTR /L_false \n");
			b.append("L_END" + contadorWriteBool + ":");
			contadorWriteBool++;
			return b.toString();
		}
		
		

		return null;

	}

	private String operacionGetAddress(OperandIF o) {
		if (o instanceof Variable) {
			return "/" + Integer.toString(((Variable) o).getAddress());
		} else if (o instanceof Temporal) {
			return "/" + Integer.toString(((Temporal) o).getAddress());
		} else if (o instanceof Value) {
			return "#" + ((Value) o).getValue();
		} else if (o instanceof Label) {
			return ((Label) o).getName();
		}
		return null;
	}

	private String operacionGetAddressAsValue(OperandIF o) {
		if (o instanceof Variable) {
			return "#" + Integer.toString(((Variable) o).getAddress());
		} else if (o instanceof Temporal) {
			return "#" + Integer.toString(((Temporal) o).getAddress());
		}
		return null;
	}
}
