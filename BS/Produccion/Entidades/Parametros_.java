package BS.Produccion.Entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Parametros.class)
public class Parametros_ {
  public static volatile SingularAttribute<Parametros, Integer> idparametro;
  
  public static volatile SingularAttribute<Parametros, String> descripcionparametro;
  
  public static volatile SingularAttribute<Parametros, BigDecimal> valores;
  
  public static volatile SingularAttribute<Parametros, Date> fechas;
  
  public static volatile SingularAttribute<Parametros, Estacion> idestacion;
  
  public static volatile SingularAttribute<Parametros, String> estadoparametro;
  
  public static volatile SingularAttribute<Parametros, String> constantes;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Parametros_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */