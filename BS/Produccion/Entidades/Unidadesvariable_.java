package BS.Produccion.Entidades;

import BS.Bpmn.Entidades.Proceso;
import BS.Bpmn.Entidades.Variables;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Unidadesvariable.class)
public class Unidadesvariable_ {
  public static volatile SingularAttribute<Unidadesvariable, Proceso> idproceso;
  
  public static volatile SingularAttribute<Unidadesvariable, Integer> idunidadesvariable;
  
  public static volatile SingularAttribute<Unidadesvariable, Variables> idvariable;
  
  public static volatile SingularAttribute<Unidadesvariable, Unidadmedida> idunidadmedida;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Unidadesvariable_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */