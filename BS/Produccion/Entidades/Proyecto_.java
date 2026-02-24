package BS.Produccion.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Proyecto.class)
public class Proyecto_ {
  public static volatile SingularAttribute<Proyecto, String> descripcion;
  
  public static volatile SingularAttribute<Proyecto, Integer> idsubproceso;
  
  public static volatile SingularAttribute<Proyecto, Integer> idproyecto;
  
  public static volatile CollectionAttribute<Proyecto, Poa> poaCollection;
  
  public static volatile SingularAttribute<Proyecto, Estacion> idestacion;
  
  public static volatile CollectionAttribute<Proyecto, Especie> especieCollection;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Proyecto_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */