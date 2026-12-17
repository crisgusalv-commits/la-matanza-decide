package ar.com.lamatanza.repository;
import ar.com.lamatanza.entity.Candidato;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CandidatoRepository extends JpaRepository<Candidato,Long>{
 List<Candidato> findByActivoTrueOrderByNombreAsc();
}
