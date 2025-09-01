package conversion_de_unidades;
import java.util.Scanner;

public class calculadora_conversion {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		
		unidades calc =new unidades();
		
		
		int opcion;
		int opcion1;
		int opcion2;
		int opcion4;
		int opcion5;
		int opcion6;
		int respuesta;
		int respuesta2;
		int respuesta3;
		int respuesta4;
		int respuesta5;
		
	do {
		
		
		System.out.println("====CALCULADORA DE CONVERSION DE UNIDADES====");
		System.out.println("Presione ENTER para continuar");
		entrada.nextLine();
		System.out.println("SELECCIONE DE LA SIGUIENTE LISTA LA CLASE DE UNIDAD QUE DESEA CONVERTIR");
		System.out.println("1.SISTEMA DE CONVERSION DE LONGITUD");
		System.out.println("2.SISTEMA DE CONVERSION DE MASA");
		System.out.println("3.SISTEMA DE CONVERSION DE TEMPERATURA");
		System.out.println("4.SISTEMA DE CONVERSION DE TIEMPO");
		opcion = entrada.nextInt();
		
		switch(opcion) {
		
		
		case 1:
	
	
		System.out.println("----CONVERSION DE UNiDADES DE LONGITUD----");
		
		System.out.println("1.METROS A KILOMETROS // KILOMETROS A METROS");
		
		System.out.println("2.METROS A CENTIMETROS // CENTIMETROS A METROS");
		
		System.out.println("3.PULGADAS A CENTIMETROS // CENTIMETROS A PULGADAS");
		
		opcion1=entrada.nextInt();
		
		if(opcion1==1) {
			System.out.println("¿QUE DESEA CONVERTIR?");
			System.out.println("1.METROS A KILOMETROS");
			System.out.println("2.KILOMETROS A METROS");
			
			opcion2 = entrada.nextInt();
			
			if(opcion2==1) {
				System.out.println("CONVERTIR METROS A KILOMETROS");
				System.out.println("Ingrese los metros:");
				calc.metro = entrada.nextDouble();
				System.out.println("La respuesta es:"+calc.MaK());
			}else if (opcion2 == 2){
				
				System.out.println("CONVERTIR KILOMETROS A METROS");
				System.out.println("Ingrese los kilometros:");
				calc.kilometro = entrada.nextDouble();
				System.out.println("La respuesta es:"+calc.KaM());
				
			}else {
				System.out.println("Respuesta no valida");
			}
		} else if (opcion1==2) {
			System.out.println("¿QUE DESEA CONVERTIR?");
			System.out.println("1.METROS A CENTIMETROS");
			System.out.println("2.CENTIMETROS A METROS");
			
			respuesta = entrada.nextInt();
			
			if(respuesta==1) {
				System.out.println("CONVERTIR METROS A CENTIMETROS");
				System.out.println("Ingrese los metros:");
				calc.metro = entrada.nextDouble();
				System.out.println("La respuesta es:"+calc.MaC());
			}else if (respuesta==2) {
				System.out.println("CONVERTIR CENTIMETROS A METROS");
				System.out.println("Ingrese los centimetros:");
				calc.centimetro= entrada.nextDouble();
				System.out.println("La respuesta es:"+calc.CaM());
			} else {
				System.out.println("Respuesta no valida");
			}
			
			
		}else if(opcion1==3) {
			
			System.out.println("¿QUE DESEA CONVERTIR?");
			System.out.println("1.PULGADAS A CENTIMETROS");
			System.out.println("2.CENTIMETROS A PULGADAS");
			 respuesta2 = entrada.nextInt();
			 
			 if (respuesta2==1) {
				 
				 System.out.println("CONVERTIR PULGADAS A CENTIMETROS");
				 System.out.println("Ingrese las pulgadas:");
				 calc.pulgadas=entrada.nextDouble();
				 System.out.println("La respuesta es:"+calc.INaC()+"CM");
				 
			 }else if(respuesta2==2) {
				 System.out.println("CONVERTIR CENTIMETROS A PULGADAS");
				 System.out.println("Ingrese los centimetros:");
				 calc.centimetro =entrada.nextDouble();
				 System.out.println("La respuesta es:"+calc.CaIN()+"in");
				 
				 
			 } else {
				 System.out.println("Respuesta no valida");
			 }
		}
		 break;
		
		case 2:
			
			
		System.out.println("----CONVERSION DE UNIDADES DE MASA----");
		
		System.out.println("1.KILOGRAMOS A GRAMOS // GRAMOS A KILOGRAMOS");
		
		System.out.println("2.KILOGRAMOS A LIBRAS // LIBRAS A KILOGRAMOS");
		
respuesta3=entrada.nextInt();

if (respuesta3==1) {
	System.out.println("¿QUE DESEA CONVERTIR?");
	System.out.println("1.Kilogramos a gramos");
	System.out.println("2.Gramos a kilogramos");
	opcion4=entrada.nextInt();
	if(opcion4==1) {
		System.out.println("Ingrese los kilogramos:");
		calc.kilogramos = entrada.nextDouble();
		System.out.println("La respuesta es:"+calc.KgaG()+"G");
	}else if(opcion4==2) {
		System.out.println("Ingrese los gramos:");
		calc.gramos=entrada.nextDouble();
		System.out.println("La respuesta es:"+calc.GaKg()+"KG");
	}else {
		System.out.println("Respuesta no valida");
	}
}else if(respuesta3==2) {
	
	System.out.println("¿QUE DESEA CONVERTIR?");
	
	System.out.println("1.Kilogramos a libras");
	
	System.out.println("2.Libras a kilogramos");
	
	opcion5 = entrada.nextInt();
	
	if (opcion5==1) {
		System.out.println("Ingrese los kilogramos:");
		calc.kilogramos = entrada.nextDouble();
		System.out.println("La respuesta es:"+ calc.KgaL()+"L");
		
	}else if(opcion5==2) {
		System.out.println("Ingrese las libras:");
		calc.libras=entrada.nextDouble();
		System.out.println("La respuesta es:"+calc.LaKg()+"KG");
	}
} else {
	System.out.println("Respuesta no valida");
}

		
		break;
		
		case 3:
			
		System.out.println("----CONVERSION DE UNIDADES DE TEMPERATURA----");
		
		System.out.println("1.CELSIUS A FAHRENHEIT // FAHRENHEIT A CELSIUS");

		System.out.println("2.CELSIUS A KELVIN // KELVIN CELSIUS");
		
		respuesta4 = entrada.nextInt();
	if (respuesta4==1) {
		
	System.out.println("¿QUE DESEA CONVERTIR?");
	System.out.println("1.Celsius a fahrenheit");
	System.out.println("2.Fahrenheit a celsius");
	opcion6 = entrada.nextInt();
	
	if(opcion6==1) {
		System.out.println("Ingrese los Celcius:");
		calc.celsius = entrada.nextDouble();
		System.out.println("La respuesta es: "+calc.CelsiusaF()+"F");
		
	}else if (opcion6==2) {
		System.out.println("Ingrese los Fahrenheit:");
		calc.fahrenheit = entrada.nextDouble();
		System.out.println("La respuesta es:"+calc.FahrenheitaC()+"C");
		
	}
	
	
	}else {
		System.out.println("Respuesta no valida");
	}
		
		break;
		
		case 4:
			
		System.out.println("----CONVERSION DE UNIDADES DE TIEMPO----");
		
		System.out.println("1.HORAS A MINUTOS");
		
		System.out.println("2.MINUTOS A SEGUNDOS");
		
		System.out.println("3.SEGUNDOS A MINUTOS");
		
		System.out.println("4.DIAS A HORAS");
		
		respuesta5 = entrada.nextInt();
		
		if (respuesta5==1) {
			System.out.println("Ingrese las horas:");
			calc.horas = entrada.nextDouble();
			System.out.println("La respuesta es:"+ calc.HaM()+"Min");
			
		}else if (respuesta5==2) {
			System.out.println("Ingrese los minutos:");
			calc.minutos = entrada.nextDouble();
			System.out.println("La respuesta es:"+ calc.MaS()+"Seg");
			
		}else if (respuesta5==3) {
			System.out.println("Ingrese los segundos:");
			calc.segundos=entrada.nextDouble();
			System.out.println("La respuesta es:"+calc.SaM()+"Min");
		}else if(respuesta5==4) {
			System.out.println("Ingrese los dias:");
			calc.dia=entrada.nextDouble();
			System.out.println("La respuesta es:"+calc.DaH()+"H");
		}else {
			System.out.println("Respuesta no valida");
		}
		
		
	 break;
	 
	

		default:
			
			System.out.println("Ninguna respuesta registrada");
			break;
		}
		}while(opcion != 0); 
			
			
		
		
	
		
	}
	}


