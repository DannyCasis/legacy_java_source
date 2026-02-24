package BS.Costos.Entidades;

import BS.Produccion.Entidades.Librodecampo;
import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Costofijo.class)
public class Costofijo_ {
  public static volatile SingularAttribute<Costofijo, String> unidad;
  
  public static volatile SingularAttribute<Costofijo, Integer> idunidad;
  
  public static volatile SingularAttribute<Costofijo, BigDecimal> total;
  
  public static volatile SingularAttribute<Costofijo, Librodecampo> idlibrocampo;
  
  public static volatile SingularAttribute<Costofijo, String> nombre;
  
  public static volatile SingularAttribute<Costofijo, Long> idcostofijo;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Costofijo_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */