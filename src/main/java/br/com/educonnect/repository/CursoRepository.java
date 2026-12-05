package br.com.educonnect.repository;
import br.com.educonnect.model.Curso;
public class CursoRepository extends RepositorioMemoria<Curso>{public CursoRepository(){super(Curso::getCodigo);}}
