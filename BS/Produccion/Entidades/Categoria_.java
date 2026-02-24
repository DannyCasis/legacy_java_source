package BS.Produccion.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Categoria.class)
public class Categoria_ {
  public static volatile CollectionAttribute<Categoria, Librodecampo> librodecampoCollection;
  
  public static volatile CollectionAttribute<Categoria, Kardex> kardexCollection;
  
  public static volatile CollectionAttribute<Categoria, Poa> poaCollection;
  
  public static volatile SingularAttribute<Categoria, Integer> idcategoria;
  
  public static volatile SingularAttribute<Categoria, String> descripcioncategoria;
  
  public static volatile SingularAttribute<Categoria, String> estadocategoria;
  
  public static volatile SingularAttribute<Categoria, String> observacioncategoria;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Categoria_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */