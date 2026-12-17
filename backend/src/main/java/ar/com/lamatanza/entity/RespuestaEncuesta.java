package ar.com.lamatanza.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="respuestas_encuesta")
public class RespuestaEncuesta {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private Localidad localidad;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private Candidato candidato;
 @Column(nullable=false) private Instant creadaEn;
 protected RespuestaEncuesta(){}
 public RespuestaEncuesta(Localidad l,Candidato c){localidad=l;candidato=c;creadaEn=Instant.now();}
 public Long getId(){return id;} public Localidad getLocalidad(){return localidad;}
 public Candidato getCandidato(){return candidato;} public Instant getCreadaEn(){return creadaEn;}
}
