package BS.Produccion.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Tipoinsumo.class)
public class Tipoinsumo_ {
  public static volatile SingularAttribute<Tipoinsumo, String> estadotipoinsumo;
  
  public static volatile CollectionAttribute<Tipoinsumo, Insumo> insumoCollection;
  
  public static volatile SingularAttribute<Tipoinsumo, Integer> idtipoinsumo;
  
  public static volatile SingularAttribute<Tipoinsumo, String> descripciontipoinsumo;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Tipoinsumo_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */