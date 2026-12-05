package br.com.educonnect.repository;
import br.com.educonnect.model.Turma;
public class TurmaRepository extends RepositorioMemoria<Turma>{public TurmaRepository(){super(Turma::getCodigo);}}
