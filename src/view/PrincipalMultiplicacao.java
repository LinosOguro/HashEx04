package view;

import br.elinos.HashTable.HashTable;
import model.NumeroMultiplicacao;

public class PrincipalMultiplicacao {

	public static void main(String[] args) {
		HashTable<NumeroMultiplicacao> NumM = new HashTable<>(5);
		
		int[] valores = {12, 38, 98, 83, 96, 15, 58, 94, 23, 98, 55, 9, 75};
		
		for (int i = 0; i < valores.length; i++) {
			NumeroMultiplicacao n = new NumeroMultiplicacao();
			n.numero = valores[i];
			NumM.add(n);
		}
		
		try {
			for (int i = 0; i < 5; i++) {
				System.out.println("\nPosicao " + i);
				NumM.listarPosicoes(i);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
