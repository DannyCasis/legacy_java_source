package BS.Bpmn.Entidades;

import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Estadocumplimiento.class)
public class Estadocumplimiento_ {
  public static volatile SingularAttribute<Estadocumplimiento, String> nombreestadocumplimiento;
  
  public static volatile SingularAttribute<Estadocumplimiento, String> estado;
  
  public static volatile CollectionAttribute<Estadocumplimiento, Controlproducto> controlproductoCollection;
  
  public static volatile SingularAttribute<Estadocumplimiento, Integer> idestadocumplimiento;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Estadocumplimiento_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */