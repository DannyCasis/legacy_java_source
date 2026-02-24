package BS.Produccion.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Provincia.class)
public class Provincia_ {
  public static volatile SingularAttribute<Provincia, Zona> idzona;
  
  public static volatile SingularAttribute<Provincia, String> provinciadescripcion;
  
  public static volatile SingularAttribute<Provincia, String> estadoprovincia;
  
  public static volatile CollectionAttribute<Provincia, Canton> cantonCollection;
  
  public static volatile SingularAttribute<Provincia, Integer> idprovincia;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Provincia_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */