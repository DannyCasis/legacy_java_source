package BS.Seguridad.Entidades;

import java.util.Date;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Auditoria.class)
public class Auditoria_ {
  public static volatile SingularAttribute<Auditoria, String> nombreusuario;
  
  public static volatile SingularAttribute<Auditoria, String> accion;
  
  public static volatile SingularAttribute<Auditoria, String> regnuevo;
  
  public static volatile SingularAttribute<Auditoria, String> idacciones;
  
  public static volatile SingularAttribute<Auditoria, Date> fecha;
  
  public static volatile SingularAttribute<Auditoria, String> ip;
  
  public static volatile SingularAttribute<Auditoria, String> tabla;
  
  public static volatile SingularAttribute<Auditoria, String> reganterior;
  
  public static volatile SingularAttribute<Auditoria, String> datosobjeto;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Auditoria_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */