package ar.com.lamatanza.controller;
import ar.com.lamatanza.repository.CandidatoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/candidatos")
public class CandidatoController {
 private final CandidatoRepository repo;
 public CandidatoController(CandidatoRepository r){repo=r;}
 @GetMapping public List<Map<String,Object>> listar(){
  return repo.findByActivoTrueOrderByNombreAsc().stream().map(c->Map.<String,Object>of("id",c.getId(),"nombre",c.getNombre(),"agrupacion",c.getAgrupacion())).toList();
 }
}
