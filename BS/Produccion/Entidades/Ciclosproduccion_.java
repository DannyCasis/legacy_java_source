package BS.Produccion.Entidades;

import java.util.Date;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Ciclosproduccion.class)
public class Ciclosproduccion_ {
  public static volatile SingularAttribute<Ciclosproduccion, String> estadociclo;
  
  public static volatile SingularAttribute<Ciclosproduccion, String> descripcion;
  
  public static volatile SingularAttribute<Ciclosproduccion, Integer> idciclo;
  
  public static volatile SingularAttribute<Ciclosproduccion, Date> iniciociclo;
  
  public static volatile SingularAttribute<Ciclosproduccion, Date> finalciclo;
  
  public static volatile SingularAttribute<Ciclosproduccion, String> tipociclo;
  
  public static volatile SingularAttribute<Ciclosproduccion, Estacion> idestacion;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Ciclosproduccion_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */