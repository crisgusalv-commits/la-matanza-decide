package ar.com.lamatanza.entity;
import jakarta.persistence.*;
@Entity @Table(name="localidades")
public class Localidad {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String nombre;
 private double latitud; private double longitud;
 protected Localidad() {}
 public Localidad(String n,double lat,double lon){nombre=n;latitud=lat;longitud=lon;}
 public Long getId(){return id;} public String getNombre(){return nombre;}
 public double getLatitud(){return latitud;} public double getLongitud(){return longitud;}
}
