package BS.Bpmn.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Subproceso.class)
public class Subproceso_ {
  public static volatile SingularAttribute<Subproceso, Integer> idsubproceso;
  
  public static volatile SingularAttribute<Subproceso, String> estado;
  
  public static volatile SingularAttribute<Subproceso, Proceso> idproceso;
  
  public static volatile SingularAttribute<Subproceso, String> nombresubproceso;
  
  public static volatile CollectionAttribute<Subproceso, Actividad> actividadCollection;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Subproceso_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */