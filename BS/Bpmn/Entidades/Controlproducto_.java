package BS.Bpmn.Entidades;

import java.util.Date;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Controlproducto.class)
public class Controlproducto_ {
  public static volatile SingularAttribute<Controlproducto, Integer> cantidadAdjuntos;
  
  public static volatile SingularAttribute<Controlproducto, String> estado;
  
  public static volatile SingularAttribute<Controlproducto, String> estadoescaneo;
  
  public static volatile SingularAttribute<Controlproducto, String> estadoimpresion;
  
  public static volatile SingularAttribute<Controlproducto, Date> fechacumplimiento;
  
  public static volatile SingularAttribute<Controlproducto, Boolean> ingresar;
  
  public static volatile CollectionAttribute<Controlproducto, Observacionesproducto> observacionesproductoCollection;
  
  public static volatile SingularAttribute<Controlproducto, Date> fechainicio;
  
  public static volatile SingularAttribute<Controlproducto, Integer> iddetallelibro;
  
  public static volatile SingularAttribute<Controlproducto, Boolean> seleccionado;
  
  public static volatile CollectionAttribute<Controlproducto, Controlvariable> controlvariableCollection;
  
  public static volatile SingularAttribute<Controlproducto, String> estadoControl;
  
  public static volatile SingularAttribute<Controlproducto, Integer> idcontrol;
  
  public static volatile SingularAttribute<Controlproducto, Producto> idproducto;
  
  public static volatile SingularAttribute<Controlproducto, String> observacion;
  
  public static volatile SingularAttribute<Controlproducto, Estadocumplimiento> idestadocumplimiento;
  
  public static volatile SingularAttribute<Controlproducto, String> documentoreferencia;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Controlproducto_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */