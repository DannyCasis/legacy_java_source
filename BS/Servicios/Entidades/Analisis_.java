package BS.Servicios.Entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Analisis.class)
public class Analisis_ {
  public static volatile SingularAttribute<Analisis, Unidadanalisis> idunidadanalisis;
  
  public static volatile SingularAttribute<Analisis, BigDecimal> descuentoanalisis;
  
  public static volatile SingularAttribute<Analisis, Integer> idanalisis;
  
  public static volatile SingularAttribute<Analisis, String> metodoanalisis;
  
  public static volatile SingularAttribute<Analisis, String> descripcionanalisis;
  
  public static volatile SingularAttribute<Analisis, Integer> lotesanalisis;
  
  public static volatile SingularAttribute<Analisis, Date> desdeanalisis;
  
  public static volatile SingularAttribute<Analisis, BigDecimal> subtotalanalisis;
  
  public static volatile SingularAttribute<Analisis, Metodoreferencia> idmetodorefer;
  
  public static volatile SingularAttribute<Analisis, Metodo> idmetodo;
  
  public static volatile SingularAttribute<Analisis, BigDecimal> totalanalisis;
  
  public static volatile SingularAttribute<Analisis, Tipoanalisis> idtipoanalisis;
  
  public static volatile SingularAttribute<Analisis, BigDecimal> descuentoporcentajeanalisis;
  
  public static volatile SingularAttribute<Analisis, String> unidadanalisis;
  
  public static volatile SingularAttribute<Analisis, Date> hastaanalisis;
  
  public static volatile SingularAttribute<Analisis, Laboratorio> idlaboratorio;
  
  public static volatile SingularAttribute<Analisis, String> estadoanalisis;
  
  public static volatile SingularAttribute<Analisis, String> metodoreferencialanalisis;
  
  public static volatile SingularAttribute<Analisis, BigDecimal> ivaanalisis;
  
  public static volatile SingularAttribute<Analisis, Integer> idempleado;
  
  public static volatile CollectionAttribute<Analisis, Detallecabecera> detallecabeceraCollection;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Analisis_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */