package BS.Seguridad.Entidades;

import java.math.BigInteger;
import java.util.Date;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Opcion.class)
public class Opcion_ {
  public static volatile SingularAttribute<Opcion, String> accion;
  
  public static volatile SingularAttribute<Opcion, Long> idpadre;
  
  public static volatile CollectionAttribute<Opcion, Perfilopcion> perfilopcionCollection;
  
  public static volatile SingularAttribute<Opcion, Boolean> estado;
  
  public static volatile SingularAttribute<Opcion, BigInteger> idnieto;
  
  public static volatile SingularAttribute<Opcion, Date> fechamodifica;
  
  public static volatile SingularAttribute<Opcion, Integer> orden;
  
  public static volatile SingularAttribute<Opcion, Long> id;
  
  public static volatile SingularAttribute<Opcion, Sistema> idsistema;
  
  public static volatile SingularAttribute<Opcion, String> nombre;
  
  public static volatile SingularAttribute<Opcion, Long> idhijo;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Opcion_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */