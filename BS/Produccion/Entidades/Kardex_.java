package BS.Produccion.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Kardex.class)
public class Kardex_ {
  public static volatile SingularAttribute<Kardex, Integer> idunidad;
  
  public static volatile SingularAttribute<Kardex, Boolean> esinsumo;
  
  public static volatile SingularAttribute<Kardex, Integer> idlibrocampo;
  
  public static volatile CollectionAttribute<Kardex, Detallekardex> detallekardexCollection;
  
  public static volatile SingularAttribute<Kardex, Categoria> idcategoria;
  
  public static volatile SingularAttribute<Kardex, BigDecimal> saldo;
  
  public static volatile SingularAttribute<Kardex, BigDecimal> totalingreso;
  
  public static volatile SingularAttribute<Kardex, Estacion> idestacion;
  
  public static volatile SingularAttribute<Kardex, String> detalle;
  
  public static volatile SingularAttribute<Kardex, Integer> idusuario;
  
  public static volatile SingularAttribute<Kardex, Boolean> utilizado;
  
  public static volatile SingularAttribute<Kardex, String> unidad;
  
  public static volatile SingularAttribute<Kardex, String> estadokardex;
  
  public static volatile SingularAttribute<Kardex, Bodega> idbodega;
  
  public static volatile SingularAttribute<Kardex, Integer> idkardex;
  
  public static volatile SingularAttribute<Kardex, BigDecimal> totalegreso;
  
  public static volatile SingularAttribute<Kardex, Variedad> idvariedad;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Kardex_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */