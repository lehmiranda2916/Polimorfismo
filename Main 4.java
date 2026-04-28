package aula11;

public class Main {

	public static void main(String[] args) {
		Carro carro = new Carro ();
		Moto moto = new Moto ();
		
		carro.setPlaca("ABC0D12");
		carro.setCor("Preto");
		carro.setModelo("Creta");
		carro.setQtdPortas(4);
		carro.setHorarioEntrada("19:29");
		//ficou estacionado 3 horas		
		carro.calcularPreco(3);
				
		moto.setPlaca("FGA012");
		moto.setCor("Azul");
		moto.setModelo("Ninja");
		moto.setHorarioEntrada("20:00");
		//ficou estacionado 3 horas 
		moto.calcularPreco(3);
				
	}
	
}
