package BS.Servicios.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Recurso.class)
public class Recurso_ {
  public static volatile SingularAttribute<Recurso, String> descripcion;
  
  public static volatile SingularAttribute<Recurso, Boolean> estado;
  
  public static volatile SingularAttribute<Recurso, Integer> idunidad;
  
  public static volatile SingularAttribute<Recurso, BigDecimal> valor;
  
  public static volatile SingularAttribute<Recurso, String> nombre;
  
  public static volatile SingularAttribute<Recurso, Integer> idrecurso;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Recurso_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */