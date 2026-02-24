package BS.Servicios.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Tipodocumento.class)
public class Tipodocumento_ {
  public static volatile CollectionAttribute<Tipodocumento, Cabeceradocumento> cabeceradocumentoCollection;
  
  public static volatile SingularAttribute<Tipodocumento, String> nombrecortotipofactura;
  
  public static volatile SingularAttribute<Tipodocumento, Integer> idtipofactura;
  
  public static volatile SingularAttribute<Tipodocumento, String> estadotipofactura;
  
  public static volatile SingularAttribute<Tipodocumento, String> nombrelargotipofactura;
  
  public static volatile SingularAttribute<Tipodocumento, String> formactbtipofactura;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Tipodocumento_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */