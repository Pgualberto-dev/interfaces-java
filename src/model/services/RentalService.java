package model.services;

import model.entities.CarRental;
import model.entities.Invoice;

import java.time.Duration;

public class RentalService {

    private Double pricePerDay;
    private Double pricePerHour;

    private TaxService taxService;

    public RentalService(Double pricePerDay, Double pricePerHour, TaxService taxService) {
        this.pricePerDay = pricePerDay;
        this.pricePerHour = pricePerHour;
        this.taxService = taxService;
    }

    public void processInvoice(CarRental carRental){

       double minutes = Duration.between(carRental.getStart(),carRental.getFinish()).toMinutes();
       double hours = minutes / 60.0;

       double payment;
       if (hours <= 12){
           payment = pricePerHour * Math.ceil(hours);
       }else {
           payment = pricePerDay * Math.ceil( hours /24.0);
       }

       double tax = taxService.tax(payment);

        carRental.setInvoice(new Invoice(payment, tax));
    }
}
