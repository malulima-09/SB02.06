package projetoLoginMalu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import projetoLoginMalu.entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	Login findByUsername
	(String username);

}