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

import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j;
import teste.model.Disciplina;
import teste.service.ManterDisciplinaService;

@Log4j
@Getter
@Setter
@Named
@ViewScoped
public class ManterDisciplinaBean implements Serializable {

    private static final long serialVersionUID = 1L;
 
	@Inject
	private ManterDisciplinaService manterDisciplinaService;

	private Disciplina disciplina = new Disciplina();
	private List<Disciplina> disciplinas = new ArrayList<Disciplina>();	
	
	@PostConstruct
	public void inicializar() {
		log.info("init pesquisa");
		this.setDisciplinas(manterDisciplinaService.buscarTodos());
		limpar();
	}
	
	public void salvar() {
		manterDisciplinaService.salvar(disciplina);
		this.disciplinas = manterDisciplinaService.buscarTodos();
		
		FacesContext.getCurrentInstance().
        addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
        		"A disciplina foi gravado com sucesso!", 
        		disciplina.toString()));		
	
	}
	
	
	public void excluir() {

		try {
			
			manterDisciplinaService.excluir(disciplina);
			
			this.disciplinas = manterDisciplinaService.buscarTodos();
			
			FacesContext.getCurrentInstance().addMessage(null, 
					new FacesMessage(FacesMessage.SEVERITY_INFO,
							"Disciplina " + disciplina.getNome() + " excluído com sucesso.", null));
		} catch (Exception e) {
			e.printStackTrace();
			FacesContext.getCurrentInstance().addMessage(null, 
			new FacesMessage(FacesMessage.SEVERITY_ERROR,
					"Ocorreu um problema", null));
		}
	}
	
	public void limpar() {

		this.disciplina = new Disciplina();
	}
    
}
