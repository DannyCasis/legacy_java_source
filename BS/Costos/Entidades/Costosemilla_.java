package BS.Costos.Entidades;

import BS.Produccion.Entidades.Estacion;
import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Costosemilla.class)
public class Costosemilla_ {
  public static volatile SingularAttribute<Costosemilla, Integer> idcostosemilla;
  
  public static volatile SingularAttribute<Costosemilla, Integer> idespecie;
  
  public static volatile SingularAttribute<Costosemilla, Integer> idunidad;
  
  public static volatile SingularAttribute<Costosemilla, BigDecimal> valor;
  
  public static volatile SingularAttribute<Costosemilla, Integer> idcategoria;
  
  public static volatile SingularAttribute<Costosemilla, Integer> idvariedad;
  
  public static volatile SingularAttribute<Costosemilla, Estacion> idestacion;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Costosemilla_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */