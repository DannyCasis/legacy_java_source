package BS.Servicios.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Metodo.class)
public class Metodo_ {
  public static volatile SingularAttribute<Metodo, String> estadometodo;
  
  public static volatile CollectionAttribute<Metodo, Analisis> analisisCollection;
  
  public static volatile SingularAttribute<Metodo, String> descripcionmetodo;
  
  public static volatile SingularAttribute<Metodo, Integer> idmetodo;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Metodo_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */