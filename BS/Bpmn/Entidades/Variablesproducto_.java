package BS.Bpmn.Entidades;

import BS.Produccion.Entidades.Unidadmedida;
import java.math.BigDecimal;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Variablesproducto.class)
public class Variablesproducto_ {
  public static volatile SingularAttribute<Variablesproducto, String> filtro;
  
  public static volatile SingularAttribute<Variablesproducto, String> tipo;
  
  public static volatile SingularAttribute<Variablesproducto, String> estado;
  
  public static volatile SingularAttribute<Variablesproducto, Unidadmedida> idunidad;
  
  public static volatile SingularAttribute<Variablesproducto, BigDecimal> valor;
  
  public static volatile SingularAttribute<Variablesproducto, Integer> idvariable;
  
  public static volatile SingularAttribute<Variablesproducto, String> nombre;
  
  public static volatile SingularAttribute<Variablesproducto, String> descripciontabla;
  
  public static volatile CollectionAttribute<Variablesproducto, Controlvariable> controlvariableCollection;
  
  public static volatile SingularAttribute<Variablesproducto, String> tablareferencia;
  
  public static volatile SingularAttribute<Variablesproducto, String> idtablarefereancia;
  
  public static volatile SingularAttribute<Variablesproducto, Producto> idproducto;
  
  public static volatile SingularAttribute<Variablesproducto, String> campofiltro;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Variablesproducto_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */