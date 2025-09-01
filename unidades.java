package conversion_de_unidades;

public class unidades {

	
	
	double metro;
	double kilometro;
	double centimetro;
	double pulgadas;
	double kilogramos;
	double gramos;
	double libras;
	double celsius;
	double fahrenheit;
	double kelvin;
	double horas;
	double minutos;
	double segundos;
		double dia;


public double MaK() {
	return metro/1000;
}

public double KaM() {
	return kilometro * 1000;
}

public double MaC() {
	
	return metro *100;
}

public double CaM() {
	return centimetro/100;
	
}
public double INaC() {
	return pulgadas * 2.54;
	
}

public double CaIN() {
	return centimetro/2.54;
	
}
public double KgaG() {
	return kilogramos * 1000;
	
}
public double GaKg() {
	return gramos/1000;
	
}
public double KgaL() {
	return libras*2.20462;
}
public double LaKg() {
	return libras/2.20462;
}
public double CelsiusaF() {
	return (celsius*9/5)+32;
	
}
public double FahrenheitaC() {
	return (fahrenheit - 32) * 5/9;
}
public double CelsiusaK() {
	return celsius + 273.15;
}
public double KelvinaC() {
	return kelvin - 273.15;
}
public double HaM() {
return horas*60;

}
public double MaS() {
	return minutos*60;
	
	
}
public double SaM () {
	return segundos/60;
}
public double DaH() {
	return dia*24;
}
}

