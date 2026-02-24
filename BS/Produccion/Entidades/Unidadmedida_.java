package BS.Produccion.Entidades;

import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Unidadmedida.class)
public class Unidadmedida_ {
  public static volatile SingularAttribute<Unidadmedida, String> nombrecorto;
  
  public static volatile ListAttribute<Unidadmedida, Unidadesvariable> unidadesvariableList;
  
  public static volatile SingularAttribute<Unidadmedida, Integer> idunidadmedida;
  
  public static volatile SingularAttribute<Unidadmedida, String> estadounidad;
  
  public static volatile SingularAttribute<Unidadmedida, String> nombrelargo;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Unidadmedida_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */