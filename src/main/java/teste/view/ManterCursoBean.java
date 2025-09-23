package teste.view;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.model.DualListModel;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j;
import teste.model.Curso;
import teste.model.Disciplina;
import teste.service.ManterCursoService;
import teste.service.ManterDisciplinaService;


@Log4j
@Getter
@Setter
@Named
@ViewScoped
public class ManterCursoBean implements Serializable {

    private static final long serialVersionUID = 1L;

	
	@Inject
	private ManterCursoService manterCursoService;
	@Inject
	private ManterDisciplinaService manterDisciplinaService;

	private List<Curso> cursos = new ArrayList<Curso>();
	private DualListModel<Disciplina> disciplinasPicklist;	
    private List<Disciplina> disciplinaSource = new ArrayList<Disciplina>();
    private List<Disciplina> disciplinaTarget = new ArrayList<Disciplina>();
	
	private Curso curso = new Curso();
	
	@PostConstruct
	public void inicializar() {
		log.info("init pesquisa");

		disciplinaSource = manterDisciplinaService.buscarTodos();       
		disciplinasPicklist = new DualListModel<>(disciplinaSource, disciplinaTarget);
		this.setCursos(manterCursoService.buscarTodos());
		limpar();
	}
	
	public void salvar() {
		
		log.info("target = " + disciplinasPicklist.getTarget());
		
		this.curso.setDisciplinas(disciplinasPicklist.getTarget());
		
		log.info("disciplinas = " + curso.getDisciplinas());
		
		this.curso = manterCursoService.salvar(curso);
		this.cursos = manterCursoService.buscarTodos();

		FacesContext.getCurrentInstance().
        addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
        		"O curso foi gravado com sucesso!", 
        		curso.toString()));
		
		log.info("curso: " + curso.toString());
	}
	
	
	public void excluir() {

		try {
			log.info("aqui!");
			manterCursoService.excluir(curso);
			
			this.cursos = manterCursoService.buscarTodos();
			
			FacesContext.getCurrentInstance().addMessage(null, 
					new FacesMessage(FacesMessage.SEVERITY_INFO,
							"Curso " + curso.getNome() + " excluído com sucesso.", null));
		} catch (Exception e) {
			e.printStackTrace();
			FacesContext.getCurrentInstance().addMessage(null, 
			new FacesMessage(FacesMessage.SEVERITY_ERROR,
					"Ocorreu um problema", null));
		}
	}
	
	public void limpar() {

		this.curso = new Curso();
	}
	
	/*
	 * Carrega as disciplinas já associadas ao curso no picklist
	 */
			
	public void carregarDisciplinas() {
		log.info(curso);
		disciplinasPicklist.setTarget(curso.getDisciplinas());
		for(Disciplina d : curso.getDisciplinas()) {
			disciplinaSource.remove(d);
		}
		disciplinasPicklist.setSource(disciplinaSource);
	}
    
}
