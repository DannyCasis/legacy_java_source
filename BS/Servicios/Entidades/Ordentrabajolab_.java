package BS.Servicios.Entidades;

import BS.Produccion.Entidades.Cliente;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Ordentrabajolab.class)
public class Ordentrabajolab_ {
  public static volatile SingularAttribute<Ordentrabajolab, String> codigo;
  
  public static volatile SingularAttribute<Ordentrabajolab, Date> fechafactura;
  
  public static volatile SingularAttribute<Ordentrabajolab, BigInteger> idordentrabajolab;
  
  public static volatile SingularAttribute<Ordentrabajolab, Date> fechafin;
  
  public static volatile SingularAttribute<Ordentrabajolab, Cliente> idcliente;
  
  public static volatile SingularAttribute<Ordentrabajolab, Date> fechapaga;
  
  public static volatile SingularAttribute<Ordentrabajolab, Date> fechainicio;
  
  public static volatile SingularAttribute<Ordentrabajolab, String> estadoproforma;
  
  public static volatile SingularAttribute<Ordentrabajolab, BigDecimal> total;
  
  public static volatile SingularAttribute<Ordentrabajolab, String> numfactura;
  
  public static volatile SingularAttribute<Ordentrabajolab, Date> fechaasigna;
  
  public static volatile SingularAttribute<Ordentrabajolab, String> estadoorden;
  
  public static volatile SingularAttribute<Ordentrabajolab, Date> fechafinaliza;
  
  public static volatile SingularAttribute<Ordentrabajolab, Date> fechacreacion;
  
  public static volatile SingularAttribute<Ordentrabajolab, BigDecimal> iva;
  
  public static volatile SingularAttribute<Ordentrabajolab, String> obsordenfin;
  
  public static volatile SingularAttribute<Ordentrabajolab, BigDecimal> subtotal;
  
  public static volatile SingularAttribute<Ordentrabajolab, String> observaciones;
  
  public static volatile SingularAttribute<Ordentrabajolab, Laboratorio> idlaboratorio;
  
  public static volatile SingularAttribute<Ordentrabajolab, BigInteger> numeroorden;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Ordentrabajolab_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */