package BS.Produccion.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Especie.class)
public class Especie_ {
  public static volatile SingularAttribute<Especie, String> nombrecientificoespecie;
  
  public static volatile SingularAttribute<Especie, Integer> aislamientominimoespecie;
  
  public static volatile SingularAttribute<Especie, BigDecimal> germinacionespecie;
  
  public static volatile SingularAttribute<Especie, BigDecimal> purezafisicaespecie;
  
  public static volatile SingularAttribute<Especie, Integer> idespecie;
  
  public static volatile SingularAttribute<Especie, Boolean> machohembra;
  
  public static volatile SingularAttribute<Especie, String> nombrevulgarespece;
  
  public static volatile SingularAttribute<Especie, String> observacionesespecie;
  
  public static volatile SingularAttribute<Especie, Proyecto> idproyecto;
  
  public static volatile CollectionAttribute<Especie, Variedad> variedadCollection;
  
  public static volatile SingularAttribute<Especie, String> estadoespecie;
  
  public static volatile SingularAttribute<Especie, Estacion> idestacion;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Especie_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */