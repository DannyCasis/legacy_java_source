package BS.Produccion.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Bodega.class)
public class Bodega_ {
  public static volatile CollectionAttribute<Bodega, Librodecampo> librodecampoCollection;
  
  public static volatile SingularAttribute<Bodega, Integer> idbodega;
  
  public static volatile CollectionAttribute<Bodega, Kardex> kardexCollection;
  
  public static volatile SingularAttribute<Bodega, String> estadobodega;
  
  public static volatile SingularAttribute<Bodega, String> descripcionbodega;
  
  public static volatile SingularAttribute<Bodega, String> tipobodega;
  
  public static volatile SingularAttribute<Bodega, Estacion> idestacion;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Bodega_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */