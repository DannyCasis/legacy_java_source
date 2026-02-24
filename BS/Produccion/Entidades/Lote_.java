package BS.Produccion.Entidades;

import BS.Bpmn.Entidades.Proceso;
import java.math.BigDecimal;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Lote.class)
public class Lote_ {
  public static volatile SingularAttribute<Lote, Proceso> idproceso;
  
  public static volatile CollectionAttribute<Lote, Poa> poaCollection;
  
  public static volatile SingularAttribute<Lote, String> latitudgeo;
  
  public static volatile SingularAttribute<Lote, BigDecimal> hectareaslote;
  
  public static volatile SingularAttribute<Lote, String> tipolote;
  
  public static volatile SingularAttribute<Lote, Estacion> idestacion;
  
  public static volatile SingularAttribute<Lote, Integer> idlote;
  
  public static volatile SingularAttribute<Lote, String> longitudgeo;
  
  public static volatile CollectionAttribute<Lote, Librodecampo> librodecampoCollection;
  
  public static volatile SingularAttribute<Lote, String> numerolote;
  
  public static volatile SingularAttribute<Lote, BigDecimal> hadisponible;
  
  public static volatile SingularAttribute<Lote, String> nombrelote;
  
  public static volatile SingularAttribute<Lote, String> estadolote;
  
  public static volatile SingularAttribute<Lote, Parroquia> idparroquia;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Lote_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */