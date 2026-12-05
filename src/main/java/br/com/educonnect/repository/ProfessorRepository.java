package br.com.educonnect.repository;
import br.com.educonnect.model.Professor;
public class ProfessorRepository extends RepositorioMemoria<Professor>{public ProfessorRepository(){super(Professor::getRegistro);}}
