package BS.Produccion.Entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Poa.class)
public class Poa_ {
  public static volatile SingularAttribute<Poa, Date> fechapoa;
  
  public static volatile SingularAttribute<Poa, BigDecimal> preciokgpoa;
  
  public static volatile SingularAttribute<Poa, Integer> idanalisis;
  
  public static volatile SingularAttribute<Poa, Proyecto> idproyecto;
  
  public static volatile SingularAttribute<Poa, BigDecimal> presupuestopoa;
  
  public static volatile SingularAttribute<Poa, String> estadopoa;
  
  public static volatile SingularAttribute<Poa, Categoria> idcategoria;
  
  public static volatile SingularAttribute<Poa, BigDecimal> semillakgpoa;
  
  public static volatile SingularAttribute<Poa, Estacion> idestacion;
  
  public static volatile SingularAttribute<Poa, BigDecimal> superficiehapoa;
  
  public static volatile SingularAttribute<Poa, Lote> idlote;
  
  public static volatile CollectionAttribute<Poa, Librodecampo> librodecampoCollection;
  
  public static volatile SingularAttribute<Poa, Integer> idpoa;
  
  public static volatile SingularAttribute<Poa, BigDecimal> productividadpoa;
  
  public static volatile SingularAttribute<Poa, BigDecimal> superficieporcentajepoa;
  
  public static volatile SingularAttribute<Poa, Integer> idlaboratorio;
  
  public static volatile SingularAttribute<Poa, BigDecimal> ingresopoa;
  
  public static volatile SingularAttribute<Poa, Lote> idlote2;
  
  public static volatile SingularAttribute<Poa, Lote> idlote1;
  
  public static volatile SingularAttribute<Poa, Lote> idlote4;
  
  public static volatile SingularAttribute<Poa, Lote> idlote3;
  
  public static volatile SingularAttribute<Poa, Variedad> idvariedad;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Poa_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */