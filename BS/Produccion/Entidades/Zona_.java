package BS.Produccion.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Zona.class)
public class Zona_ {
  public static volatile SingularAttribute<Zona, Integer> idzona;
  
  public static volatile SingularAttribute<Zona, String> descripcionzona;
  
  public static volatile SingularAttribute<Zona, String> estadozona;
  
  public static volatile CollectionAttribute<Zona, Provincia> provinciaCollection;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Zona_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */