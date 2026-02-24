package BS.Bpmn.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Producto.class)
public class Producto_ {
  public static volatile SingularAttribute<Producto, String> estado;
  
  public static volatile SingularAttribute<Producto, Boolean> seguimientoreq;
  
  public static volatile SingularAttribute<Producto, String> nombrereporte;
  
  public static volatile CollectionAttribute<Producto, Controlproducto> controlproductoCollection;
  
  public static volatile SingularAttribute<Producto, String> nombrerequisito;
  
  public static volatile SingularAttribute<Producto, String> tiporequisito;
  
  public static volatile SingularAttribute<Producto, String> enlace;
  
  public static volatile SingularAttribute<Producto, Integer> orden;
  
  public static volatile SingularAttribute<Producto, String> carpetareporte;
  
  public static volatile SingularAttribute<Producto, Actividad> idactividad;
  
  public static volatile SingularAttribute<Producto, Integer> idproducto;
  
  public static volatile CollectionAttribute<Producto, Variablesproducto> variablesproductoCollection;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Producto_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */