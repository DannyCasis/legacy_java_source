package BS.Servicios.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Rectipodetorden.class)
public class Rectipodetorden_ {
  public static volatile SingularAttribute<Rectipodetorden, Integer> idrectipodetorden;
  
  public static volatile SingularAttribute<Rectipodetorden, Recursotipoanalisis> idrecursotipoanalisis;
  
  public static volatile SingularAttribute<Rectipodetorden, BigDecimal> cantidad;
  
  public static volatile SingularAttribute<Rectipodetorden, Detalleorden> iddetalleorden;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Rectipodetorden_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */