package BS.Costos.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Tipopersonal.class)
public class Tipopersonal_ {
  public static volatile SingularAttribute<Tipopersonal, Integer> idtipopersonal;
  
  public static volatile SingularAttribute<Tipopersonal, String> nombretipo;
  
  public static volatile CollectionAttribute<Tipopersonal, Personal> personalCollection;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Tipopersonal_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */