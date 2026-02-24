package BS.Produccion.Entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Detallekardex.class)
public class Detallekardex_ {
  public static volatile SingularAttribute<Detallekardex, Date> fechakardex;
  
  public static volatile SingularAttribute<Detallekardex, Integer> idlibrocampo;
  
  public static volatile SingularAttribute<Detallekardex, Date> fechacreacion;
  
  public static volatile SingularAttribute<Detallekardex, Boolean> kardexmanual;
  
  public static volatile SingularAttribute<Detallekardex, Integer> iddetallekardex;
  
  public static volatile SingularAttribute<Detallekardex, BigDecimal> valor;
  
  public static volatile SingularAttribute<Detallekardex, String> detalles;
  
  public static volatile SingularAttribute<Detallekardex, String> estadodetalle;
  
  public static volatile SingularAttribute<Detallekardex, Kardex> idkardex;
  
  public static volatile SingularAttribute<Detallekardex, BigDecimal> cantidaddetalle;
  
  public static volatile SingularAttribute<Detallekardex, Integer> tipokardex;
  
  public static volatile SingularAttribute<Detallekardex, Integer> idusuario;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Detallekardex_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */