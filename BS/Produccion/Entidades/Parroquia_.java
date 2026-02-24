package BS.Produccion.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Parroquia.class)
public class Parroquia_ {
  public static volatile CollectionAttribute<Parroquia, Estacion> estacionCollection;
  
  public static volatile SingularAttribute<Parroquia, String> descripcionparroquia;
  
  public static volatile SingularAttribute<Parroquia, String> estadoparroquia;
  
  public static volatile SingularAttribute<Parroquia, Canton> idcanton;
  
  public static volatile SingularAttribute<Parroquia, Integer> idparroquia;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Parroquia_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */