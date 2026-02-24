package BS.Seguridad.Entidades;

import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Perfilusuario.class)
public class Perfilusuario_ {
  public static volatile SingularAttribute<Perfilusuario, Boolean> estado;
  
  public static volatile SingularAttribute<Perfilusuario, Perfil> idperfil;
  
  public static volatile SingularAttribute<Perfilusuario, Long> id;
  
  public static volatile SingularAttribute<Perfilusuario, Usuario> idusuario;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Perfilusuario_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */