package BS.Produccion.Entidades;

import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Empleadoestacion.class)
public class Empleadoestacion_ {
  public static volatile SingularAttribute<Empleadoestacion, Integer> idempleadoestacion;
  
  public static volatile SingularAttribute<Empleadoestacion, Estacion> idestacion;
  
  public static volatile SingularAttribute<Empleadoestacion, Empleado> idempleado;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Empleadoestacion_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */