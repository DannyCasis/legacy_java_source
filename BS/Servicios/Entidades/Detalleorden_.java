package BS.Servicios.Entidades;

import java.math.BigDecimal;
import java.math.BigInteger;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Detalleorden.class)
public class Detalleorden_ {
  public static volatile SingularAttribute<Detalleorden, Tipoanalisis> idtipoanalisis;
  
  public static volatile SingularAttribute<Detalleorden, Metodoreferencia> idmetodorefencia;
  
  public static volatile SingularAttribute<Detalleorden, String> observaciones;
  
  public static volatile SingularAttribute<Detalleorden, Ordentrabajolab> idordentrabajolab;
  
  public static volatile SingularAttribute<Detalleorden, Metodo> idmetodo;
  
  public static volatile SingularAttribute<Detalleorden, BigDecimal> valorunitario;
  
  public static volatile SingularAttribute<Detalleorden, BigDecimal> valortotal;
  
  public static volatile SingularAttribute<Detalleorden, BigInteger> iddetalleorden;
  
  public static volatile SingularAttribute<Detalleorden, BigDecimal> cantidaddetalle;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Detalleorden_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */