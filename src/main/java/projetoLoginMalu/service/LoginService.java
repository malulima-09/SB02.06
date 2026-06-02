package projetoLoginMalu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import projetoLoginMalu.entity.Login;
import projetoLoginMalu.repository.LoginRepository;

@Service
public class LoginService {
	final private LoginRepository loginRepository;

	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}

	public Login authenticate(String username, String password) {
		Login user = loginRepository.findByUsername(username);

		if (user != null && user.getPassword().equals(password)) {
			return user;
		}
		return null;
	}

	public Login buscarLoginPorId(Long id) {
		Optional<Login> turma = loginRepository.findById(id);
		return turma.orElse(null);
	}

	public List<Login> buscarTodosLogin() {
		return loginRepository.findAll();
	}

	public Login salvarLogin(Login atLogin) {
		return loginRepository.save(atLogin);
	}

	public Login alterarLogin(Long id, Login alterarA) {
		Optional<Login> existeLogin = loginRepository.findById(id);
		if (existeLogin.isPresent()) {
			Login login = existeLogin.get();
			BeanUtils.copyProperties(alterarA, login, "id");
			return loginRepository.save(login);
		}
		return null;
	}

	public Boolean apagarLogin(Long id) {
		Optional<Login> exeLogin = loginRepository.findById(id);
		if (exeLogin.isPresent()) {
			loginRepository.deleteById(id);
			return true;
		}
		return false;

	}
}
