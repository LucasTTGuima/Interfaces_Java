package application;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import model.entities.CarRental;
import model.entities.Vehicle;
import model.services.BrazilTaxService;
import model.services.RentalService;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		
		IO.println("Entre com os dados do aluguel");
		IO.print("Modelo do carro: ");
		String carModel = sc.nextLine();
		IO.print("Retirada (dd/MM/yyyy hh:mm): ");
		LocalDateTime start = LocalDateTime.parse(sc.nextLine(), dtf);
		IO.print("Retorno (dd/MM/yyyy hh:mm): ");
		LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), dtf);
		
		CarRental cr = new CarRental(start,finish,new Vehicle(carModel));
		
		IO.print("Entre com o preço por hora: ");
		double pricePerHour = sc.nextDouble();
		IO.print("Entre com o preço por dia: ");
		double pricePerDay = sc.nextDouble();
		
		RentalService rs = new RentalService(pricePerHour, pricePerDay, new BrazilTaxService());
		
		rs.processInvoice(cr);
		
		IO.println();
		IO.println("FATURA: ");
		IO.println("Pagamento básico: " + String.format("%.2f", cr.getInvoice().getBasicPayment()));
		IO.println("Imposto: " + String.format("%.2f", cr.getInvoice().getTax()));
		IO.println("Pagamento Total: " + String.format("%.2f", cr.getInvoice().getTotalPayment()));
		
		sc.close();
	}

}
