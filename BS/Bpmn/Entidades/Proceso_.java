package BS.Bpmn.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Proceso.class)
public class Proceso_ {
  public static volatile CollectionAttribute<Proceso, Subproceso> subprocesoCollection;
  
  public static volatile SingularAttribute<Proceso, String> estado;
  
  public static volatile SingularAttribute<Proceso, Integer> idproceso;
  
  public static volatile SingularAttribute<Proceso, Macroproceso> idmacroproceso;
  
  public static volatile SingularAttribute<Proceso, String> nombreproceso;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Proceso_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */