package BS.Bpmn.Entidades;

import java.util.Date;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Observacionesproducto.class)
public class Observacionesproducto_ {
  public static volatile SingularAttribute<Observacionesproducto, Date> fecha;
  
  public static volatile SingularAttribute<Observacionesproducto, Controlproducto> idcontrolproducto;
  
  public static volatile SingularAttribute<Observacionesproducto, Long> idobservacion;
  
  public static volatile SingularAttribute<Observacionesproducto, String> observacion;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Observacionesproducto_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */