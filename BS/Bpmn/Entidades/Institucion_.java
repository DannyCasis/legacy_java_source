package BS.Bpmn.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Institucion.class)
public class Institucion_ {
  public static volatile SingularAttribute<Institucion, Boolean> fechaActual;
  
  public static volatile SingularAttribute<Institucion, String> nombreinstitucion;
  
  public static volatile SingularAttribute<Institucion, String> estado;
  
  public static volatile SingularAttribute<Institucion, BigDecimal> valoriva;
  
  public static volatile SingularAttribute<Institucion, String> carpetareportes;
  
  public static volatile SingularAttribute<Institucion, String> link;
  
  public static volatile SingularAttribute<Institucion, String> nombrebase;
  
  public static volatile SingularAttribute<Institucion, Integer> idinstitucion;
  
  public static volatile SingularAttribute<Institucion, String> nombreapp;
  
  public static volatile SingularAttribute<Institucion, String> codigoinstitucion;
  
  public static volatile CollectionAttribute<Institucion, Unidadesadministrativas> unidadesadministrativasCollection;
  
  public static volatile SingularAttribute<Institucion, Integer> timeout;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Institucion_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */