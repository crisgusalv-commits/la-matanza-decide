package ar.com.lamatanza.entity;
import jakarta.persistence.*;
@Entity @Table(name="candidatos")
public class Candidato {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String nombre;
 @Column(nullable=false) private String agrupacion;
 private boolean activo=true;
 protected Candidato(){}
 public Candidato(String n,String a){nombre=n;agrupacion=a;activo=true;}
 public Long getId(){return id;} public String getNombre(){return nombre;}
 public String getAgrupacion(){return agrupacion;} public boolean isActivo(){return activo;}
}
