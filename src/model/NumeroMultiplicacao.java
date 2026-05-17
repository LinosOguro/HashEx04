package model;

import java.util.Objects;

public class NumeroMultiplicacao {

	public int numero;

	@Override
	public String toString() {
		return "numero [numero=" + numero + "]";
	}

	@Override
	public int hashCode() {
		double A = (Math.sqrt(13) - 3) / 2;
		return (int) (5 * ((numero * A) % 1));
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
