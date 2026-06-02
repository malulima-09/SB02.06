package projetoLoginMalu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import projetoLoginMalu.entity.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

}
