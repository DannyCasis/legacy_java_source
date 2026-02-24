package BS.Servicios.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Tipoanalisis.class)
public class Tipoanalisis_ {
  public static volatile SingularAttribute<Tipoanalisis, Integer> idtipoanalisis;
  
  public static volatile SingularAttribute<Tipoanalisis, Boolean> estado;
  
  public static volatile SingularAttribute<Tipoanalisis, Boolean> modificaprecio;
  
  public static volatile CollectionAttribute<Tipoanalisis, Analisis> analisisCollection;
  
  public static volatile SingularAttribute<Tipoanalisis, Boolean> recursosobligatorios;
  
  public static volatile SingularAttribute<Tipoanalisis, Categorialab> idcategorialab;
  
  public static volatile SingularAttribute<Tipoanalisis, BigDecimal> valor;
  
  public static volatile SingularAttribute<Tipoanalisis, String> descripciontipoanalisis;
  
  public static volatile SingularAttribute<Tipoanalisis, String> nombre;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Tipoanalisis_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */