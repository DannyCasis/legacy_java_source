package BS.Servicios.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Unidadanalisis.class)
public class Unidadanalisis_ {
  public static volatile SingularAttribute<Unidadanalisis, Integer> idunidadanilisis;
  
  public static volatile SingularAttribute<Unidadanalisis, String> estadounidadanalisis;
  
  public static volatile CollectionAttribute<Unidadanalisis, Analisis> analisisCollection;
  
  public static volatile SingularAttribute<Unidadanalisis, String> descripcionunidadanalisis;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Unidadanalisis_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */