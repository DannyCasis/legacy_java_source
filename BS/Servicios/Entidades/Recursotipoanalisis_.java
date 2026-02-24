package BS.Servicios.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Recursotipoanalisis.class)
public class Recursotipoanalisis_ {
  public static volatile SingularAttribute<Recursotipoanalisis, Tipoanalisis> idtipoanalisis;
  
  public static volatile SingularAttribute<Recursotipoanalisis, Integer> idrecursotipoanalisis;
  
  public static volatile SingularAttribute<Recursotipoanalisis, BigDecimal> cantidad;
  
  public static volatile SingularAttribute<Recursotipoanalisis, Boolean> cambiacantidad;
  
  public static volatile SingularAttribute<Recursotipoanalisis, Recurso> idrecurso;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Recursotipoanalisis_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */