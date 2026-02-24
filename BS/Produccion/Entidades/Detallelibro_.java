package BS.Produccion.Entidades;

import java.util.Date;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Detallelibro.class)
public class Detallelibro_ {
  public static volatile SingularAttribute<Detallelibro, Date> fechainicio;
  
  public static volatile SingularAttribute<Detallelibro, Integer> iddetallelibro;
  
  public static volatile SingularAttribute<Detallelibro, String> observacionesdetallelibro;
  
  public static volatile SingularAttribute<Detallelibro, Librodecampo> idlibrocampo;
  
  public static volatile SingularAttribute<Detallelibro, Date> fechacumplimiento;
  
  public static volatile SingularAttribute<Detallelibro, String> estadodetallelibro;
  
  public static volatile SingularAttribute<Detallelibro, Integer> idactividad;
  
  public static volatile SingularAttribute<Detallelibro, Date> fechainicioasignada;
  
  public static volatile SingularAttribute<Detallelibro, Integer> idestadocumplimiento;
  
  public static volatile SingularAttribute<Detallelibro, Integer> anio;
  
  public static volatile SingularAttribute<Detallelibro, Empleado> idempleado;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Detallelibro_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */