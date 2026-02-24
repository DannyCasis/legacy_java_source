package BS.Produccion.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Variedad.class)
public class Variedad_ {
  public static volatile SingularAttribute<Variedad, Integer> ciclo;
  
  public static volatile CollectionAttribute<Variedad, Kardex> kardexCollection;
  
  public static volatile SingularAttribute<Variedad, BigDecimal> subtotalanalisis;
  
  public static volatile CollectionAttribute<Variedad, Poa> poaCollection;
  
  public static volatile SingularAttribute<Variedad, String> descripcionvariedad;
  
  public static volatile SingularAttribute<Variedad, String> estadovariedad;
  
  public static volatile SingularAttribute<Variedad, String> tiempociclo;
  
  public static volatile CollectionAttribute<Variedad, Librodecampo> librodecampoCollection;
  
  public static volatile SingularAttribute<Variedad, String> observacionvariedad;
  
  public static volatile SingularAttribute<Variedad, BigDecimal> totalanalisis;
  
  public static volatile SingularAttribute<Variedad, Especie> idespecie;
  
  public static volatile SingularAttribute<Variedad, Boolean> hidridosn;
  
  public static volatile SingularAttribute<Variedad, Integer> idvariedad;
  
  public static volatile SingularAttribute<Variedad, BigDecimal> ivaanalisis;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Variedad_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */