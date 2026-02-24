package BS.Produccion.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Librolote.class)
public class Librolote_ {
  public static volatile SingularAttribute<Librolote, BigDecimal> hectareas;
  
  public static volatile SingularAttribute<Librolote, Librodecampo> idlibrocampo;
  
  public static volatile SingularAttribute<Librolote, Boolean> conlote;
  
  public static volatile SingularAttribute<Librolote, Integer> idlibrolote;
  
  public static volatile SingularAttribute<Librolote, Lote> idlote;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Librolote_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */