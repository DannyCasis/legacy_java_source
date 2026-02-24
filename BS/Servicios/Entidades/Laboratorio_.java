package BS.Servicios.Entidades;

import BS.Produccion.Entidades.Estacion;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Laboratorio.class)
public class Laboratorio_ {
  public static volatile SingularAttribute<Laboratorio, Integer> idsubproceso;
  
  public static volatile SingularAttribute<Laboratorio, String> codigo;
  
  public static volatile SingularAttribute<Laboratorio, String> codlaboratorio;
  
  public static volatile SingularAttribute<Laboratorio, String> nombredpto;
  
  public static volatile CollectionAttribute<Laboratorio, Analisis> analisisCollection;
  
  public static volatile SingularAttribute<Laboratorio, String> nombrelaboratorio;
  
  public static volatile SingularAttribute<Laboratorio, Integer> idlaboratorio;
  
  public static volatile SingularAttribute<Laboratorio, byte[]> logo;
  
  public static volatile SingularAttribute<Laboratorio, String> estadolaboratorio;
  
  public static volatile SingularAttribute<Laboratorio, Estacion> idestacion;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Laboratorio_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */