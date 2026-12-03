package _ryandev.com.aprendendospring.infrastructure.repository;

import _ryandev.com.aprendendospring.infrastructure.entitys.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}
