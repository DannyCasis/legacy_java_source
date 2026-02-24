package BS.Servicios.Entidades;

import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Stock.class)
public class Stock_ {
  public static volatile SingularAttribute<Stock, Integer> hastastock;
  
  public static volatile SingularAttribute<Stock, String> estadostock;
  
  public static volatile SingularAttribute<Stock, String> codigosristock;
  
  public static volatile SingularAttribute<Stock, Integer> ultimovendidostock;
  
  public static volatile SingularAttribute<Stock, Integer> idstock;
  
  public static volatile SingularAttribute<Stock, Puntoemision> idpuntoemision;
  
  public static volatile SingularAttribute<Stock, Integer> desdestock;
  
  public static volatile SingularAttribute<Stock, Integer> idcomprobanteautorizado;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Stock_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */