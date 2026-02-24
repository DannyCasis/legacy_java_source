package BS.Produccion.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Insumo.class)
public class Insumo_ {
  public static volatile SingularAttribute<Insumo, Integer> idunidad;
  
  public static volatile SingularAttribute<Insumo, Tipoinsumo> idtipoinsumo;
  
  public static volatile SingularAttribute<Insumo, String> descripcioninsumo;
  
  public static volatile SingularAttribute<Insumo, String> estadoinsumo;
  
  public static volatile SingularAttribute<Insumo, Estacion> idestacion;
  
  public static volatile SingularAttribute<Insumo, String> unidad;
  
  public static volatile SingularAttribute<Insumo, Boolean> esproducion;
  
  public static volatile SingularAttribute<Insumo, String> ingredienteactivoinsumo;
  
  public static volatile SingularAttribute<Insumo, BigDecimal> presentacioninsumo;
  
  public static volatile SingularAttribute<Insumo, BigDecimal> valorinsumo;
  
  public static volatile SingularAttribute<Insumo, Integer> idkardex;
  
  public static volatile SingularAttribute<Insumo, Marcainsumo> idmarcainsumo;
  
  public static volatile SingularAttribute<Insumo, Integer> idinsumo;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Insumo_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */