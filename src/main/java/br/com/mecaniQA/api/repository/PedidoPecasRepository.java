// PedidoPecasRepository.java
package br.com.mecaniQA.api.repository;

import br.com.mecaniQA.api.model.PedidoPecas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoPecasRepository extends JpaRepository<PedidoPecas, Long> {
}