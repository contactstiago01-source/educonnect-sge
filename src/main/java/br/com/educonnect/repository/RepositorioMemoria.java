package br.com.educonnect.repository;
import java.util.*;import java.util.function.Function;
public class RepositorioMemoria<T>{
 private final Map<String,T> dados=new LinkedHashMap<>();private final Function<T,String> chave;
 public RepositorioMemoria(Function<T,String> c){chave=c;}
 public void salvar(T e){if(e==null)throw new IllegalArgumentException("Registro nulo.");String id=chave.apply(e);if(dados.containsKey(id))throw new IllegalArgumentException("Identificador já cadastrado: "+id);dados.put(id,e);}
 public Optional<T> buscar(String id){return Optional.ofNullable(dados.get(id));}
 public Collection<T> listar(){return List.copyOf(dados.values());}
 public boolean remover(String id){return dados.remove(id)!=null;}public boolean existe(String id){return dados.containsKey(id);}
}
