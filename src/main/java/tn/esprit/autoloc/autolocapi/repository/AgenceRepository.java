package tn.esprit.autoloc.autolocapi.repository;

import com.sun.jdi.InterfaceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.autolocapi.domain.Agence;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence,Long>{
    List<Agence> findByVille(String ville);
    List<Agence> findByNomEndingWith(String fin);

    }
