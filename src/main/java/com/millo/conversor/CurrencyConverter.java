package com.millo.conversor;

import java.util.Scanner;
import com.google.gson.Gson;

public class CurrencyConverter {
    public static void main(String[] args) {
        try {
            String json = ApiService.getRates();
            Gson gson = new Gson();
            ExchangeRate data = gson.fromJson(json, ExchangeRate.class);

            Scanner sc = new Scanner(System.in);
            System.out.print("Ingrese la moneda destino (EUR, COP, MXN, BRL, ARS): ");
            String moneda = sc.nextLine().toUpperCase();
            System.out.print("Ingrese cantidad en USD: ");
            double cantidad = sc.nextDouble();

            Double tasa = data.getRates().get(moneda);
            if (tasa != null) {
                double convertido = cantidad * tasa;
                System.out.println(cantidad + " USD = " + convertido + " " + moneda);
            } else {
                System.out.println("Moneda no soportada.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
