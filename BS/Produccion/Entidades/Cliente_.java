package BS.Produccion.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Cliente.class)
public class Cliente_ {
  public static volatile SingularAttribute<Cliente, String> movilcliente;
  
  public static volatile SingularAttribute<Cliente, String> contactocliente;
  
  public static volatile SingularAttribute<Cliente, BigDecimal> valorproyecto;
  
  public static volatile SingularAttribute<Cliente, String> direccion;
  
  public static volatile SingularAttribute<Cliente, String> estadocliente;
  
  public static volatile SingularAttribute<Cliente, Tipocliente> idtipocliente;
  
  public static volatile SingularAttribute<Cliente, Integer> idcliente;
  
  public static volatile SingularAttribute<Cliente, Boolean> facturacero;
  
  public static volatile SingularAttribute<Cliente, String> telefonocliente;
  
  public static volatile SingularAttribute<Cliente, String> razonsocialcliente;
  
  public static volatile SingularAttribute<Cliente, String> nombrecomercialcliente;
  
  public static volatile SingularAttribute<Cliente, String> emailcliente;
  
  public static volatile SingularAttribute<Cliente, Canton> idcanton;
  
  public static volatile SingularAttribute<Cliente, String> representantelegalcliente;
  
  public static volatile SingularAttribute<Cliente, String> fax;
  
  public static volatile SingularAttribute<Cliente, String> tipocodigocliente;
  
  public static volatile SingularAttribute<Cliente, String> codigocliente;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Cliente_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */