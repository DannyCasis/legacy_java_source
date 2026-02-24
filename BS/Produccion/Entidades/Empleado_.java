package BS.Produccion.Entidades;

import java.util.Date;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Empleado.class)
public class Empleado_ {
  public static volatile SingularAttribute<Empleado, Integer> idunidad;
  
  public static volatile SingularAttribute<Empleado, String> telefonoempleado;
  
  public static volatile SingularAttribute<Empleado, String> nombreempleado;
  
  public static volatile SingularAttribute<Empleado, String> sexoempleado;
  
  public static volatile SingularAttribute<Empleado, Date> fechabajaempleado;
  
  public static volatile SingularAttribute<Empleado, String> estadoempleado;
  
  public static volatile SingularAttribute<Empleado, String> apellidoempleado;
  
  public static volatile SingularAttribute<Empleado, Estacion> idestacionDefecto;
  
  public static volatile CollectionAttribute<Empleado, Librodecampo> librodecampoCollection;
  
  public static volatile CollectionAttribute<Empleado, Detallelibro> detallelibroCollection;
  
  public static volatile SingularAttribute<Empleado, Integer> idcargo;
  
  public static volatile SingularAttribute<Empleado, Date> fecnacimientoempleado;
  
  public static volatile SingularAttribute<Empleado, String> direccionempleado;
  
  public static volatile SingularAttribute<Empleado, String> movilempleado;
  
  public static volatile SingularAttribute<Empleado, Date> fechaingresoempleado;
  
  public static volatile SingularAttribute<Empleado, String> cedulaempleado;
  
  public static volatile SingularAttribute<Empleado, Integer> idempleado;
  
  public static volatile SingularAttribute<Empleado, String> emailempleado;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Empleado_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */