package BS.Produccion.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Tipocliente.class)
public class Tipocliente_ {
  public static volatile SingularAttribute<Tipocliente, String> estadotipocliente;
  
  public static volatile SingularAttribute<Tipocliente, Integer> idtipocliente;
  
  public static volatile SingularAttribute<Tipocliente, String> descripccioncliente;
  
  public static volatile CollectionAttribute<Tipocliente, Cliente> clienteCollection;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Tipocliente_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */