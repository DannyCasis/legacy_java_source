package BS.Bpmn.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Macroproceso.class)
public class Macroproceso_ {
  public static volatile SingularAttribute<Macroproceso, String> tipo;
  
  public static volatile SingularAttribute<Macroproceso, String> estado;
  
  public static volatile CollectionAttribute<Macroproceso, Proceso> procesoCollection;
  
  public static volatile SingularAttribute<Macroproceso, String> nombremacroproceso;
  
  public static volatile SingularAttribute<Macroproceso, Integer> idmacroproceso;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Macroproceso_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */