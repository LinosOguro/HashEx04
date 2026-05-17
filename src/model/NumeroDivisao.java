package model;

import java.util.Objects;

public class NumeroDivisao {

	public int numero;

	@Override
	public String toString() {
		return "numero [numero=" + numero + "]";
	}

	@Override
	public int hashCode() {
		return numero % 5;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		NumeroDivisao other = (NumeroDivisao) obj;
		return numero == other.numero;
	}
	
	
}
