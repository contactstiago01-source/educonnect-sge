package br.com.educonnect;
import br.com.educonnect.model.*;import br.com.educonnect.repository.*;import br.com.educonnect.service.SGEService;import org.junit.jupiter.api.*;import static org.junit.jupiter.api.Assertions.*;
class SGEServiceTest{
 SGEService s;Curso c;Professor p;
 @BeforeEach void setup(){s=new SGEService(new AlunoRepository(),new ProfessorRepository(),new CursoRepository(),new TurmaRepository());c=new CursoPresencial("Análise e Desenvolvimento de Sistemas","ADS01",2400,"Sala 204");p=new Professor("Marina Lopes","POO","PROF-1001","senha123");s.cadastrarCurso(c);s.cadastrarProfessor(p);}
 @Test void matriculaEImpedeDuplicidade(){Aluno a=new Aluno("Ana Souza","20261001",c,"ana1234");s.cadastrarAluno(a);s.criarTurma(new Turma("T-ADS",p,c));assertTrue(s.matricular("T-ADS","20261001"));assertFalse(s.matricular("T-ADS","20261001"));}
 @Test void rejeitaNotaInvalida(){Aluno a=new Aluno("Ana Souza","20261001",c,"ana1234");s.cadastrarAluno(a);s.criarTurma(new Turma("T-ADS",p,c));s.matricular("T-ADS","20261001");assertThrows(IllegalArgumentException.class,()->s.registrarAvaliacao("T-ADS","20261001","Prova",11));}
 @Test void rejeitaAlunoDeOutroCurso(){Curso outro=new Curso("Redes","RED01",1600);s.cadastrarCurso(outro);s.cadastrarAluno(new Aluno("Bruno Lima","20261002",outro,"bruno123"));s.criarTurma(new Turma("T-ADS",p,c));assertThrows(IllegalArgumentException.class,()->s.matricular("T-ADS","20261002"));}
 @Test void autenticaAluno(){Aluno a=new Aluno("Ana Souza","20261001",c,"ana1234");assertTrue(a.autenticar("20261001","ana1234"));assertFalse(a.autenticar("20261001","senhaerrada"));}
 @Test void aceitaMatriculasComQuatroEDezDigitosOuRaComHifen(){assertDoesNotThrow(()->new Aluno("Ana","1234",c,"senha123"));assertDoesNotThrow(()->new Aluno("Ana","1234567890",c,"senha123"));assertDoesNotThrow(()->new Aluno("Tiago","25116821-5",c,"senha123"));}
 @Test void rejeitaMatriculasForaDosFormatosPermitidos(){assertThrows(IllegalArgumentException.class,()->new Aluno("Ana","123",c,"senha123"));assertThrows(IllegalArgumentException.class,()->new Aluno("Ana","12345678901",c,"senha123"));}
}
