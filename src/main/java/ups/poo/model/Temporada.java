package ups.poo.model;
public record Temporada(int numero,int anio){public Temporada{if(numero<1||anio<1888||anio>2100)throw new IllegalArgumentException("Temporada inválida");}}