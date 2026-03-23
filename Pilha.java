package biblioteca.pilhastrings;
public class Pilha {
	
	private No topo;
	private int tamanho;
	
	public Pilha() {
		topo = null;
		tamanho = 0;
	}
	
	public boolean isEmpty() {
		return (topo == null);
	}
	
	public int size() {
		return tamanho;
	}
	
	public void push(String elemento) {
		No novoNo = new No();
		novoNo.dado = elemento;
		novoNo.proximo = topo;
		topo = novoNo;
		tamanho++;
	}
	
	public String pop () throws Exception {
		if (isEmpty()) {
			throw new Exception ("Pilha Vazia");
		}
		
		String valor = topo.dado;
		topo = topo.proximo;
		tamanho--;
		return valor;
	} 
	
	public String top() throws Exception {
		if (isEmpty()) {
			throw new Exception ("Pilha Vazia");
		}
		return topo.dado;
	}
}