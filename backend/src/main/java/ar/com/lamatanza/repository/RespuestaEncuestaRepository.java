package ar.com.lamatanza.repository;
import ar.com.lamatanza.entity.RespuestaEncuesta;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface RespuestaEncuestaRepository extends JpaRepository<RespuestaEncuesta,Long> {
 interface Fila { Long getCandidatoId(); String getCandidato(); String getAgrupacion(); Long getCantidad(); }
 @Query("select c.id as candidatoId, c.nombre as candidato, c.agrupacion as agrupacion, count(r.id) as cantidad " +
 "from RespuestaEncuesta r join r.candidato c join r.localidad l " +
 "where (:localidadId is null or l.id = :localidadId) " +
 "group by c.id, c.nombre, c.agrupacion order by count(r.id) desc")
 List<Fila> resultados(@Param("localidadId") Long localidadId);
}
