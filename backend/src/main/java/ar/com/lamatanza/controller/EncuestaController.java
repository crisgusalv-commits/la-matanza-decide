package ar.com.lamatanza.controller;
import ar.com.lamatanza.dto.CrearRespuestaRequest;
import ar.com.lamatanza.entity.RespuestaEncuesta;
import ar.com.lamatanza.repository.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@RestController @RequestMapping("/api/encuestas")
public class EncuestaController {
 private final RespuestaEncuestaRepository respuestas; private final LocalidadRepository localidades; private final CandidatoRepository candidatos;
 public EncuestaController(RespuestaEncuestaRepository r,LocalidadRepository l,CandidatoRepository c){respuestas=r;localidades=l;candidatos=c;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) @Transactional
 public Map<String,String> votar(@Valid @RequestBody CrearRespuestaRequest req){
  var localidad=localidades.findById(req.localidadId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Localidad inexistente"));
  var candidato=candidatos.findById(req.candidatoId()).filter(c -> c.isActivo()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Candidato inexistente"));
  respuestas.save(new RespuestaEncuesta(localidad,candidato));
  return Map.of("mensaje","Respuesta registrada. ¡Gracias por participar!");
 }
 @GetMapping("/resultados")
 public List<Map<String,Object>> resultados(@RequestParam(required=false) Long localidadId){
  return respuestas.resultados(localidadId).stream().map(f->Map.<String,Object>of("candidatoId",f.getCandidatoId(),"candidato",f.getCandidato(),"agrupacion",f.getAgrupacion(),"cantidad",f.getCantidad())).toList();
 }
}
