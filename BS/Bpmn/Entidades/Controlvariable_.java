package BS.Bpmn.Entidades;

import BS.Seguridad.Entidades.Usuario;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Controlvariable.class)
public class Controlvariable_ {
  public static volatile SingularAttribute<Controlvariable, String> descripcion;
  
  public static volatile SingularAttribute<Controlvariable, String> estado;
  
  public static volatile SingularAttribute<Controlvariable, Integer> idunidad;
  
  public static volatile SingularAttribute<Controlvariable, String> dirfoto;
  
  public static volatile SingularAttribute<Controlvariable, Boolean> android;
  
  public static volatile SingularAttribute<Controlvariable, Boolean> mailenviado;
  
  public static volatile SingularAttribute<Controlvariable, String> nombrefoto;
  
  public static volatile SingularAttribute<Controlvariable, Variablesproducto> idvariable;
  
  public static volatile SingularAttribute<Controlvariable, Date> fechacumplimiento;
  
  public static volatile SingularAttribute<Controlvariable, BigInteger> idestacion;
  
  public static volatile SingularAttribute<Controlvariable, Usuario> idusuario;
  
  public static volatile SingularAttribute<Controlvariable, Date> fechainicio;
  
  public static volatile SingularAttribute<Controlvariable, String> unidad;
  
  public static volatile SingularAttribute<Controlvariable, Long> idcontrolvariable;
  
  public static volatile SingularAttribute<Controlvariable, BigDecimal> superficie;
  
  public static volatile SingularAttribute<Controlvariable, Boolean> enstock;
  
  public static volatile SingularAttribute<Controlvariable, String> cantidad;
  
  public static volatile SingularAttribute<Controlvariable, Integer> idkardex;
  
  public static volatile SingularAttribute<Controlvariable, Boolean> multiplicasup;
  
  public static volatile SingularAttribute<Controlvariable, Controlproducto> idcontrol;
  
  public static volatile SingularAttribute<Controlvariable, String> observacion;
  
  public static volatile SingularAttribute<Controlvariable, BigDecimal> totalvariable;
  
  public static volatile SingularAttribute<Controlvariable, Integer> idinsumo;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Controlvariable_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */