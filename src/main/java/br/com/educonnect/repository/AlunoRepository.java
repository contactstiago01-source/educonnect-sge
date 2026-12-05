package br.com.educonnect.repository;
import br.com.educonnect.model.Aluno;
public class AlunoRepository extends RepositorioMemoria<Aluno>{public AlunoRepository(){super(Aluno::getMatricula);}}
