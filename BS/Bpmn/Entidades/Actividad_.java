package BS.Bpmn.Entidades;

import java.util.Date;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Actividad.class)
public class Actividad_ {
  public static volatile SingularAttribute<Actividad, Subproceso> idsubproceso;
  
  public static volatile SingularAttribute<Actividad, String> estado;
  
  public static volatile SingularAttribute<Actividad, Unidad> idunidad;
  
  public static volatile SingularAttribute<Actividad, String> nombreactividad;
  
  public static volatile SingularAttribute<Actividad, String> descripcionactividad;
  
  public static volatile SingularAttribute<Actividad, Date> fechamodifica;
  
  public static volatile SingularAttribute<Actividad, Integer> orden;
  
  public static volatile CollectionAttribute<Actividad, Producto> productoCollection;
  
  public static volatile SingularAttribute<Actividad, Integer> idactividad;
  
  public static volatile SingularAttribute<Actividad, Long> diasdemora;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Actividad_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */