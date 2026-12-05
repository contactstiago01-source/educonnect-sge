package br.com.educonnect.service;
import br.com.educonnect.model.*;import br.com.educonnect.repository.*;import java.util.*;
public class SGEService{
 private final AlunoRepository alunos;private final ProfessorRepository professores;private final CursoRepository cursos;private final TurmaRepository turmas;
 public SGEService(AlunoRepository a,ProfessorRepository p,CursoRepository c,TurmaRepository t){alunos=a;professores=p;cursos=c;turmas=t;}
 public void cadastrarCurso(Curso c){cursos.salvar(c);}public void cadastrarProfessor(Professor p){professores.salvar(p);}
 public void cadastrarAluno(Aluno a){if(cursos.buscar(a.getCurso().getCodigo()).isEmpty())throw new IllegalArgumentException("Cadastre o curso antes do aluno.");alunos.salvar(a);}
 public void criarTurma(Turma t){if(cursos.buscar(t.getCurso().getCodigo()).isEmpty())throw new IllegalArgumentException("Curso não cadastrado.");if(professores.buscar(t.getProfessor().getRegistro()).isEmpty())throw new IllegalArgumentException("Professor não cadastrado.");turmas.salvar(t);}
 public boolean matricular(String ct,String m){Turma t=turmas.buscar(ct).orElseThrow(()->new IllegalArgumentException("Turma não encontrada."));Aluno a=alunos.buscar(m).orElseThrow(()->new IllegalArgumentException("Aluno não encontrado."));return t.adicionarAluno(a);}
 public boolean removerMatricula(String ct,String m){return turmas.buscar(ct).orElseThrow(()->new IllegalArgumentException("Turma não encontrada.")).removerAluno(m);}
 public Avaliacao registrarAvaliacao(String ct,String m,String d,double n){return turmas.buscar(ct).orElseThrow(()->new IllegalArgumentException("Turma não encontrada.")).registrarAvaliacao(m,d,n);}
 public Collection<Aluno> listarAlunos(){return alunos.listar();}public Collection<Professor> listarProfessores(){return professores.listar();}public Collection<Curso> listarCursos(){return cursos.listar();}public Collection<Turma> listarTurmas(){return turmas.listar();}
 public Collection<Relatorio> listarRelatorios(){List<Relatorio> r=new ArrayList<>();r.addAll(alunos.listar());r.addAll(professores.listar());r.addAll(cursos.listar());r.addAll(turmas.listar());return List.copyOf(r);}
}
