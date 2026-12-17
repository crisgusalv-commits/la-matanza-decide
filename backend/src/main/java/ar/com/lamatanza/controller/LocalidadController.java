package ar.com.lamatanza.controller;
import ar.com.lamatanza.repository.LocalidadRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/localidades")
public class LocalidadController {
 private final LocalidadRepository repo;
 public LocalidadController(LocalidadRepository r){repo=r;}
 @GetMapping public List<Map<String,Object>> listar(){
  return repo.findAll().stream().map(l->Map.<String,Object>of("id",l.getId(),"nombre",l.getNombre(),"latitud",l.getLatitud(),"longitud",l.getLongitud())).toList();
 }
}
