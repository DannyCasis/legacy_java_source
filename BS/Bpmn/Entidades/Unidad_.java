package BS.Bpmn.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Unidad.class)
public class Unidad_ {
  public static volatile SingularAttribute<Unidad, String> codigounidad;
  
  public static volatile SingularAttribute<Unidad, Integer> idunidad;
  
  public static volatile SingularAttribute<Unidad, String> estado;
  
  public static volatile SingularAttribute<Unidad, Unidadesadministrativas> idunidadesadministrativas;
  
  public static volatile SingularAttribute<Unidad, String> nombreunidad;
  
  public static volatile CollectionAttribute<Unidad, Actividad> actividadCollection;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Unidad_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */