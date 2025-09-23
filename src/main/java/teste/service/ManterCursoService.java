package teste.service;

import java.io.Serializable;
import java.util.List;

import javax.inject.Inject;

import teste.model.Curso;
import teste.model.dao.CursoDao;

public class ManterCursoService implements Serializable {

    private static final long serialVersionUID = 1L;
    @Inject	
	private CursoDao cursoDao;
	
	public Curso salvar(Curso curso) {
		return cursoDao.salvar(curso);
	}
	
	public void excluir(Curso curso) {
		this.cursoDao.excluir(curso);
	}

	public List<Curso> buscarTodos() {
		return cursoDao.buscarTodos();
	}

	public Curso buscarPeloCodigo(Long id) {
		return cursoDao.buscarPeloCodigo(id);
	}

}
