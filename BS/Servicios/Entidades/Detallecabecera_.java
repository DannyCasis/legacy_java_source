package BS.Servicios.Entidades;

import BS.Produccion.Entidades.Kardex;
import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Detallecabecera.class)
public class Detallecabecera_ {
  public static volatile SingularAttribute<Detallecabecera, String> descripcion;
  
  public static volatile SingularAttribute<Detallecabecera, Integer> idunidad;
  
  public static volatile SingularAttribute<Detallecabecera, BigDecimal> cantidaddetallecabecera;
  
  public static volatile SingularAttribute<Detallecabecera, Analisis> idanalisis;
  
  public static volatile SingularAttribute<Detallecabecera, Integer> iddetallecabecera;
  
  public static volatile SingularAttribute<Detallecabecera, String> estadodetallecabecera;
  
  public static volatile SingularAttribute<Detallecabecera, BigDecimal> valorunitariodetallecabecera;
  
  public static volatile SingularAttribute<Detallecabecera, BigDecimal> basegravadadetallecabecera;
  
  public static volatile SingularAttribute<Detallecabecera, Integer> idcategoria;
  
  public static volatile SingularAttribute<Detallecabecera, BigDecimal> basecerodetallecabecera;
  
  public static volatile SingularAttribute<Detallecabecera, String> estadoivadetallecabecera;
  
  public static volatile SingularAttribute<Detallecabecera, BigDecimal> basenoobjetodetallecabecera;
  
  public static volatile SingularAttribute<Detallecabecera, BigDecimal> valortotaldetallecabecera;
  
  public static volatile SingularAttribute<Detallecabecera, String> tipoimpuestodetallecabecera;
  
  public static volatile SingularAttribute<Detallecabecera, Boolean> kardex;
  
  public static volatile SingularAttribute<Detallecabecera, Cabeceradocumento> idcabeceradocumento;
  
  public static volatile SingularAttribute<Detallecabecera, Kardex> idkardex;
  
  public static volatile SingularAttribute<Detallecabecera, Integer> idvariedad;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Detallecabecera_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */