package BS.Produccion.Entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Stockmanual.class)
public class Stockmanual_ {
  public static volatile SingularAttribute<Stockmanual, Boolean> utilizado;
  
  public static volatile SingularAttribute<Stockmanual, Date> fecha;
  
  public static volatile SingularAttribute<Stockmanual, Integer> idstockmanual;
  
  public static volatile SingularAttribute<Stockmanual, BigDecimal> cantidadinicial;
  
  public static volatile SingularAttribute<Stockmanual, Kardex> idkardex;
  
  public static volatile SingularAttribute<Stockmanual, BigDecimal> cantidadactual;
  
  public static volatile SingularAttribute<Stockmanual, Integer> idusuario;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Stockmanual_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */