package ar.com.lamatanza.service;
import ar.com.lamatanza.entity.*;
import ar.com.lamatanza.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;
@Component
public class DatosIniciales implements CommandLineRunner {
 private final LocalidadRepository localidades; private final CandidatoRepository candidatos;
 public DatosIniciales(LocalidadRepository l,CandidatoRepository c){localidades=l;candidatos=c;}
 @Override public void run(String... args){
  if(localidades.count()==0) localidades.saveAll(List.of(
   new Localidad("20 de Junio",-34.876,-58.704),
   new Localidad("Aldo Bonzi",-34.705,-58.523),
   new Localidad("Ciudad Evita",-34.721,-58.532),
   new Localidad("González Catán",-34.770,-58.646),
   new Localidad("Gregorio de Laferrere",-34.748,-58.586),
   new Localidad("Isidro Casanova",-34.704,-58.590),
   new Localidad("La Tablada",-34.686,-58.535),
   new Localidad("Lomas del Mirador",-34.663,-58.535),
   new Localidad("Rafael Castillo",-34.705,-58.625),
   new Localidad("Ramos Mejía",-34.650,-58.562),
   new Localidad("San Justo",-34.676,-58.560),
   new Localidad("Tapiales",-34.695,-58.505),
   new Localidad("Villa Luzuriaga",-34.675,-58.585),
   new Localidad("Villa Madero",-34.690,-58.505),
   new Localidad("Virrey del Pino",-34.835,-58.710)));
  if(candidatos.count()==0) candidatos.saveAll(List.of(
   new Candidato("Candidato de ejemplo A","Agrupación de ejemplo A"),
   new Candidato("Candidato de ejemplo B","Agrupación de ejemplo B"),
   new Candidato("Candidato de ejemplo C","Agrupación de ejemplo C")));
 }
}
