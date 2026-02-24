package BS.Bpmn.Entidades;

import java.math.BigInteger;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Unidadesadministrativas.class)
public class Unidadesadministrativas_ {
  public static volatile CollectionAttribute<Unidadesadministrativas, Unidad> unidadCollection;
  
  public static volatile SingularAttribute<Unidadesadministrativas, String> nombredireccion;
  
  public static volatile SingularAttribute<Unidadesadministrativas, String> estado;
  
  public static volatile SingularAttribute<Unidadesadministrativas, String> codigodireccion;
  
  public static volatile SingularAttribute<Unidadesadministrativas, Integer> idunidadesadministrativas;
  
  public static volatile SingularAttribute<Unidadesadministrativas, Institucion> idinstitucion;
  
  public static volatile SingularAttribute<Unidadesadministrativas, BigInteger> idestacion;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Unidadesadministrativas_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */