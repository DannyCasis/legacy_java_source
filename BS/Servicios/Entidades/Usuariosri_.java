package BS.Servicios.Entidades;

import BS.Seguridad.Entidades.Usuario;
import BS.Sri.Entidades.Comprobanteautorizado;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Usuariosri.class)
public class Usuariosri_ {
  public static volatile SingularAttribute<Usuariosri, String> establecimientousuariosri;
  
  public static volatile SingularAttribute<Usuariosri, String> nombreusuariosri;
  
  public static volatile SingularAttribute<Usuariosri, String> puntoemisionusuariosri;
  
  public static volatile SingularAttribute<Usuariosri, Puntoemision> idpuntoemision;
  
  public static volatile SingularAttribute<Usuariosri, Comprobanteautorizado> idcomprobanteautorizado;
  
  public static volatile SingularAttribute<Usuariosri, String> estadousuariosri;
  
  public static volatile SingularAttribute<Usuariosri, Integer> idusuariosri;
  
  public static volatile SingularAttribute<Usuariosri, String> codigosriusuariosri;
  
  public static volatile SingularAttribute<Usuariosri, Usuario> idusuario;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Usuariosri_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */