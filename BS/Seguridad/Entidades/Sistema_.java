package BS.Seguridad.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Sistema.class)
public class Sistema_ {
  public static volatile SingularAttribute<Sistema, Boolean> estado;
  
  public static volatile CollectionAttribute<Sistema, Opcion> opcionCollection;
  
  public static volatile SingularAttribute<Sistema, Long> id;
  
  public static volatile SingularAttribute<Sistema, String> nombre;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Sistema_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */