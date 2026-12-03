package _ryandev.com.aprendendospring.infrastructure.repository;

import _ryandev.com.aprendendospring.infrastructure.entitys.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefoneRepository extends JpaRepository<Telefone, Long> {
}
