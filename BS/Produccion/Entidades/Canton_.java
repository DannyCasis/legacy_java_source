package BS.Produccion.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Canton.class)
public class Canton_ {
  public static volatile SingularAttribute<Canton, String> estadocanton;
  
  public static volatile SingularAttribute<Canton, String> descripcioncanton;
  
  public static volatile SingularAttribute<Canton, Integer> idcanton;
  
  public static volatile CollectionAttribute<Canton, Parroquia> parroquiaCollection;
  
  public static volatile SingularAttribute<Canton, Provincia> idprovincia;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Canton_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */