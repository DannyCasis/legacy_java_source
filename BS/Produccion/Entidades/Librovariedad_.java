package BS.Produccion.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Librovariedad.class)
public class Librovariedad_ {
  public static volatile SingularAttribute<Librovariedad, Integer> idunidad;
  
  public static volatile SingularAttribute<Librovariedad, BigDecimal> presupuestoplanta;
  
  public static volatile SingularAttribute<Librovariedad, Tipocosecha> idtipocosecha;
  
  public static volatile SingularAttribute<Librovariedad, Librodecampo> idlibrocampo;
  
  public static volatile SingularAttribute<Librovariedad, Integer> primertrimestre;
  
  public static volatile SingularAttribute<Librovariedad, Integer> segundotrimestre;
  
  public static volatile SingularAttribute<Librovariedad, Integer> tercertrimestre;
  
  public static volatile SingularAttribute<Librovariedad, BigDecimal> rendimientoestimado;
  
  public static volatile SingularAttribute<Librovariedad, String> unidad;
  
  public static volatile SingularAttribute<Librovariedad, Especie> idespecie;
  
  public static volatile SingularAttribute<Librovariedad, Integer> idlibrovariedad;
  
  public static volatile SingularAttribute<Librovariedad, Integer> cuartotrimestre;
  
  public static volatile SingularAttribute<Librovariedad, Variedad> idvariedad;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Librovariedad_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */