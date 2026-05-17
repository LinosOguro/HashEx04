package view;

import br.elinos.HashTable.HashTable;
import model.NumeroDivisao;

public class PrincipalDivisao {

	public static void main(String[] args) {
		HashTable<NumeroDivisao> NumD = new HashTable<>(5);
		
		int[] valores = {12, 38, 98, 83, 96, 15, 58, 94, 23, 98, 55, 9, 75};
		
		for (int i = 0; i < valores.length; i++) {
			NumeroDivisao n = new NumeroDivisao();
			n.numero = valores[i];
			NumD.add(n);
		}
		
		try {
			for (int i = 0; i < 5; i++) {
				System.out.println("\nPosicao " + i);
				NumD.listarPosicoes(i);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
