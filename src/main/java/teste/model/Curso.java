package teste.model;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
@Getter
@Setter
@Entity
public class Curso implements Serializable{
    
	private static final long serialVersionUID = 1L;
	
	@EqualsAndHashCode.Include
    @ToString.Include
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
	@ToString.Include
    private String nome;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
    		name="disciplinas_curso", 
    		joinColumns= @JoinColumn(name="curso_id"), 
    		inverseJoinColumns= @JoinColumn(name="disciplina_id"))
    private List<Disciplina> disciplinas;
}
