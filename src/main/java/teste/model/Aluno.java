package teste.model;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
public class Aluno implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@EqualsAndHashCode.Include
	@ToString.Include
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;	
	private String prontuario;
	private String nome;

	@ToString.Include
	@ManyToOne
	@JoinColumn
	private Curso curso;
	private LocalDate dtNasc;
	private float salario;	

	@Embedded
	private Email email = new Email();
	
	@Override
	public String toString() {
		return this.getProntuario() + " | " 
		  		+ this.getNome() + " | " 
		  		+ this.getCurso() + " | " 
		  		+ this.getDtNasc() + " | " 
		  		+ this.getSalario();
	}
}
