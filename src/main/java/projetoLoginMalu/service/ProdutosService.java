package projetoLoginMalu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import projetoLoginMalu.entity.Login;
import projetoLoginMalu.entity.Produtos;
import projetoLoginMalu.repository.ProdutosRepository;

@Service
public class ProdutosService {
	final private ProdutosRepository produtosRepository;

	public ProdutosService(ProdutosRepository produtosRepository) {
		this.produtosRepository = produtosRepository;
	}

	public Produtos buscarProdutosPorId(Long id) {
		Optional<Produtos> turma = produtosRepository.findById(id);
		return turma.orElse(null);
	}
	public List<Produtos> buscarTodosProdutos(){
		return produtosRepository.findAll();
	}


	public Produtos salvarProdutos(Produtos atProdutos) {
		return produtosRepository.save(atProdutos);
	}

	public Produtos alterarProdutos(Long id, Produtos alterarA) {
		Optional<Produtos> existeProdutos = produtosRepository.findById(id);
		if (existeProdutos.isPresent()) {
			Produtos produtos = existeProdutos.get();
			BeanUtils.copyProperties(alterarA, produtos, "id");
			return produtosRepository.save(produtos);
		}
		return null;
	}

	public Boolean apagarProdutos(Long id) {
		Optional<Produtos> exeProdutos = produtosRepository.findById(id);
		if (exeProdutos.isPresent()) {
			produtosRepository.deleteById(id);
			return true;
		}
		return false;

	}
}
