package BS.Servicios.Entidades;

import java.util.Date;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Puntoemision.class)
public class Puntoemision_ {
  public static volatile SingularAttribute<Puntoemision, String> autorizacionpuntoemision;
  
  public static volatile SingularAttribute<Puntoemision, Establecimiento> idestablecimiento;
  
  public static volatile SingularAttribute<Puntoemision, String> autorizacionantpuntoemision;
  
  public static volatile CollectionAttribute<Puntoemision, Stock> stockCollection;
  
  public static volatile SingularAttribute<Puntoemision, String> codigosripuntoemision;
  
  public static volatile SingularAttribute<Puntoemision, Integer> idpuntoemision;
  
  public static volatile SingularAttribute<Puntoemision, String> autoimpresorpuntoemision;
  
  public static volatile CollectionAttribute<Puntoemision, Usuariosri> usuariosriCollection;
  
  public static volatile SingularAttribute<Puntoemision, String> codigopuntoemision;
  
  public static volatile SingularAttribute<Puntoemision, Integer> tramiteautpuntoemision;
  
  public static volatile SingularAttribute<Puntoemision, String> estadopuntoemision;
  
  public static volatile SingularAttribute<Puntoemision, Date> fechafinpuntoemision;
  
  public static volatile SingularAttribute<Puntoemision, Date> fechainiciopuntoemision;
  
  public static volatile SingularAttribute<Puntoemision, Integer> fechafinnumericapuntoemision;
  
  public static volatile SingularAttribute<Puntoemision, Integer> fechainicionumericapuntoemision;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Puntoemision_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */