package pac;

import java.time.LocalDate;
import java.time.Period;

public class Principal {
	public static void main(String[] args) {
		calcularIdade(9, 8, 2005);
	}

	public static void calcularIdade(int dia, int mes, int ano) {

		LocalDate nascimento = LocalDate.of(ano, mes, dia);
		LocalDate hoje = LocalDate.now();

		if (nascimento.isAfter(hoje)) {
			System.out.println("Data inválida!");
			return;
		}

		Period idade = Period.between(nascimento, hoje);

		System.out.println("Idade: " + idade.getYears() + " anos, " + idade.getMonths() + " meses e " + idade.getDays() + " dias");
	}

}
