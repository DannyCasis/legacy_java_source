package BS.Servicios.Entidades;

import BS.Produccion.Entidades.Estacion;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Establecimiento.class)
public class Establecimiento_ {
  public static volatile SingularAttribute<Establecimiento, String> celularestablecimiento;
  
  public static volatile SingularAttribute<Establecimiento, String> ruc;
  
  public static volatile SingularAttribute<Establecimiento, Integer> idestablecimiento;
  
  public static volatile SingularAttribute<Establecimiento, String> telefonoestablecimiento;
  
  public static volatile SingularAttribute<Establecimiento, String> estadoestablecimiento;
  
  public static volatile SingularAttribute<Establecimiento, String> direccionestablecimiento;
  
  public static volatile CollectionAttribute<Establecimiento, Puntoemision> puntoemisionCollection;
  
  public static volatile SingularAttribute<Establecimiento, String> codigoestablecimiento;
  
  public static volatile SingularAttribute<Establecimiento, Estacion> idestacion;
  
  public static volatile SingularAttribute<Establecimiento, String> tipoestablecimiento;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Establecimiento_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */