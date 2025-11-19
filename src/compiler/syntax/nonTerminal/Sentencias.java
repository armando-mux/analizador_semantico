package compiler.syntax.nonTerminal;

import java.util.ArrayList;

public class Sentencias extends NonTerminal {

	private ArrayList<Sentencia> sentencias;
	public Sentencias() {
		super();
		// TODO Auto-generated constructor stub
		this.sentencias = new ArrayList<Sentencia>();
	}
	public ArrayList<Sentencia> getSentencias() {
		return sentencias;
	}
	public void setSentencias(ArrayList<Sentencia> sentencias) {
		this.sentencias = sentencias;
	}
	
	public void addSentencia(Sentencia s) {
		this.sentencias.add(s);
		
	}
	

}
