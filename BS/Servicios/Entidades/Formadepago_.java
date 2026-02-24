package BS.Servicios.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Formadepago.class)
public class Formadepago_ {
  public static volatile CollectionAttribute<Formadepago, Cabeceradocumento> cabeceradocumentoCollection;
  
  public static volatile SingularAttribute<Formadepago, String> descripcionformapago;
  
  public static volatile SingularAttribute<Formadepago, String> estadoformapago;
  
  public static volatile SingularAttribute<Formadepago, Integer> idformapgo;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Formadepago_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */