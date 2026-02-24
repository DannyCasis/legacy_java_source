package BS.Seguridad.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Usuario.class)
public class Usuario_ {
  public static volatile SingularAttribute<Usuario, String> clave;
  
  public static volatile SingularAttribute<Usuario, Boolean> estado;
  
  public static volatile SingularAttribute<Usuario, Boolean> cambiaclave;
  
  public static volatile SingularAttribute<Usuario, Long> id;
  
  public static volatile CollectionAttribute<Usuario, Perfilusuario> perfilusuarioCollection;
  
  public static volatile SingularAttribute<Usuario, Integer> idempleado;
  
  public static volatile SingularAttribute<Usuario, String> username;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Usuario_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */