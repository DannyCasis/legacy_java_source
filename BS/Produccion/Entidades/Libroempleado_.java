package BS.Produccion.Entidades;

import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Libroempleado.class)
public class Libroempleado_ {
  public static volatile SingularAttribute<Libroempleado, Librodecampo> idlibrocampo;
  
  public static volatile SingularAttribute<Libroempleado, Integer> idlibroempleado;
  
  public static volatile SingularAttribute<Libroempleado, Empleado> idempleado;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Libroempleado_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */