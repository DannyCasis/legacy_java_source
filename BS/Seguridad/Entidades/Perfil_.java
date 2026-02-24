package BS.Seguridad.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Perfil.class)
public class Perfil_ {
  public static volatile SingularAttribute<Perfil, String> descripcion;
  
  public static volatile SingularAttribute<Perfil, Boolean> estado;
  
  public static volatile SingularAttribute<Perfil, Boolean> esservicios;
  
  public static volatile SingularAttribute<Perfil, String> nombre;
  
  public static volatile SingularAttribute<Perfil, Boolean> puedeActivar;
  
  public static volatile SingularAttribute<Perfil, Boolean> puedeAnular;
  
  public static volatile CollectionAttribute<Perfil, Perfilopcion> perfilopcionCollection;
  
  public static volatile SingularAttribute<Perfil, Boolean> estecnico;
  
  public static volatile SingularAttribute<Perfil, Boolean> esadmincentral;
  
  public static volatile SingularAttribute<Perfil, Boolean> esadmin;
  
  public static volatile SingularAttribute<Perfil, Boolean> puedePagar;
  
  public static volatile SingularAttribute<Perfil, Long> id;
  
  public static volatile CollectionAttribute<Perfil, Perfilusuario> perfilusuarioCollection;
  
  public static volatile SingularAttribute<Perfil, Boolean> esadminestacion;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Perfil_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */