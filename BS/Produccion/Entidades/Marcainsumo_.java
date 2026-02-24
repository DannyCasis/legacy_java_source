package BS.Produccion.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Marcainsumo.class)
public class Marcainsumo_ {
  public static volatile CollectionAttribute<Marcainsumo, Insumo> insumoCollection;
  
  public static volatile SingularAttribute<Marcainsumo, String> estadomarcainsumo;
  
  public static volatile SingularAttribute<Marcainsumo, Integer> idmarcainsumo;
  
  public static volatile SingularAttribute<Marcainsumo, String> descripcionmarcainsumo;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Marcainsumo_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */