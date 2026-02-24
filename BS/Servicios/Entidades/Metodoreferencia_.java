package BS.Servicios.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Metodoreferencia.class)
public class Metodoreferencia_ {
  public static volatile SingularAttribute<Metodoreferencia, Integer> idmetodorefencia;
  
  public static volatile SingularAttribute<Metodoreferencia, String> estadometodoref;
  
  public static volatile CollectionAttribute<Metodoreferencia, Analisis> analisisCollection;
  
  public static volatile SingularAttribute<Metodoreferencia, String> descripcionmetodoref;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Metodoreferencia_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */