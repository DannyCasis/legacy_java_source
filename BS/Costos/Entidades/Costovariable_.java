package BS.Costos.Entidades;

import BS.Bpmn.Entidades.Variablesproducto;
import BS.Produccion.Entidades.Estacion;
import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Costovariable.class)
public class Costovariable_ {
  public static volatile SingularAttribute<Costovariable, BigDecimal> total;
  
  public static volatile SingularAttribute<Costovariable, Variablesproducto> idvariableproducto;
  
  public static volatile SingularAttribute<Costovariable, Long> idcostovariable;
  
  public static volatile SingularAttribute<Costovariable, String> nombre;
  
  public static volatile SingularAttribute<Costovariable, Estacion> idestacion;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Costovariable_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */