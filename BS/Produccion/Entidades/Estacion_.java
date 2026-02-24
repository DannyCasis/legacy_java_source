package BS.Produccion.Entidades;

import java.math.BigDecimal;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Estacion.class)
public class Estacion_ {
  public static volatile CollectionAttribute<Estacion, Parametros> parametrosCollection;
  
  public static volatile CollectionAttribute<Estacion, Kardex> kardexCollection;
  
  public static volatile CollectionAttribute<Estacion, Poa> poaCollection;
  
  public static volatile CollectionAttribute<Estacion, Proyecto> proyectoCollection;
  
  public static volatile CollectionAttribute<Estacion, Ciclosproduccion> ciclosproduccionCollection;
  
  public static volatile CollectionAttribute<Estacion, Especie> especieCollection;
  
  public static volatile SingularAttribute<Estacion, Integer> idestacion;
  
  public static volatile CollectionAttribute<Estacion, Librodecampo> librodecampoCollection;
  
  public static volatile CollectionAttribute<Estacion, Estacion> estacionCollection;
  
  public static volatile CollectionAttribute<Estacion, Bodega> bodegaCollection;
  
  public static volatile SingularAttribute<Estacion, Estacion> hijaestacion;
  
  public static volatile SingularAttribute<Estacion, String> nombreestacion;
  
  public static volatile CollectionAttribute<Estacion, Lote> loteCollection;
  
  public static volatile CollectionAttribute<Estacion, Insumo> insumoCollection;
  
  public static volatile SingularAttribute<Estacion, BigDecimal> temperaturapromedioestacion;
  
  public static volatile SingularAttribute<Estacion, BigDecimal> humedadrelativapromedioestacion;
  
  public static volatile CollectionAttribute<Estacion, Empleado> empleadoCollection;
  
  public static volatile SingularAttribute<Estacion, BigDecimal> altitudestacion;
  
  public static volatile SingularAttribute<Estacion, String> direccionestacion;
  
  public static volatile SingularAttribute<Estacion, String> estadoestacion;
  
  public static volatile SingularAttribute<Estacion, Parroquia> idparroquia;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Estacion_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */