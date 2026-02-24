package BS.Produccion.Entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(Librodecampo.class)
public class Librodecampo_ {
  public static volatile SingularAttribute<Librodecampo, Date> fechainiciclo;
  
  public static volatile SingularAttribute<Librodecampo, Integer> plantasporhalotehibrido;
  
  public static volatile SingularAttribute<Librodecampo, Integer> idanalisis;
  
  public static volatile SingularAttribute<Librodecampo, String> codigolibrocampo;
  
  public static volatile SingularAttribute<Librodecampo, Date> fechasiembralote;
  
  public static volatile SingularAttribute<Librodecampo, Integer> cantSemGerm;
  
  public static volatile SingularAttribute<Librodecampo, Integer> segundotrimestre;
  
  public static volatile SingularAttribute<Librodecampo, Integer> tercertrimestre;
  
  public static volatile CollectionAttribute<Librodecampo, Detallelibro> detallelibroCollection;
  
  public static volatile SingularAttribute<Librodecampo, BigDecimal> cantidadsiembralotehibrido;
  
  public static volatile SingularAttribute<Librodecampo, Date> fechasiembra;
  
  public static volatile SingularAttribute<Librodecampo, Bodega> idbodega;
  
  public static volatile SingularAttribute<Librodecampo, String> estadolibrocampo;
  
  public static volatile SingularAttribute<Librodecampo, String> origensemillalibrocampo;
  
  public static volatile SingularAttribute<Librodecampo, Integer> cuartotrimestre;
  
  public static volatile SingularAttribute<Librodecampo, BigDecimal> rendimientoporha;
  
  public static volatile SingularAttribute<Librodecampo, BigDecimal> cantProd;
  
  public static volatile SingularAttribute<Librodecampo, Integer> idlaboratorio;
  
  public static volatile SingularAttribute<Librodecampo, Integer> cantSemNoGerm;
  
  public static volatile SingularAttribute<Librodecampo, Variedad> idvariedad;
  
  public static volatile SingularAttribute<Librodecampo, Empleado> idempleado;
  
  public static volatile SingularAttribute<Librodecampo, BigDecimal> produccionanual;
  
  public static volatile SingularAttribute<Librodecampo, Integer> idlibrocampo;
  
  public static volatile SingularAttribute<Librodecampo, BigDecimal> areautilvivero;
  
  public static volatile SingularAttribute<Librodecampo, BigDecimal> cantidadsemillamacho;
  
  public static volatile SingularAttribute<Librodecampo, Integer> primertrimestre;
  
  public static volatile SingularAttribute<Librodecampo, Categoria> idcategoria;
  
  public static volatile SingularAttribute<Librodecampo, Date> fechafinciclo;
  
  public static volatile SingularAttribute<Librodecampo, Estacion> idestacion;
  
  public static volatile SingularAttribute<Librodecampo, BigDecimal> cantidadsemillahembra;
  
  public static volatile SingularAttribute<Librodecampo, Lote> idlote;
  
  public static volatile SingularAttribute<Librodecampo, Poa> idpoa;
  
  public static volatile SingularAttribute<Librodecampo, Integer> plantasporhalote;
  
  public static volatile SingularAttribute<Librodecampo, Date> fechalibrocampo;
  
  public static volatile SingularAttribute<Librodecampo, BigDecimal> cantInsumoProd;
  
  public static volatile SingularAttribute<Librodecampo, BigDecimal> cantidadsiembralote;
  
  public static volatile SingularAttribute<Librodecampo, Date> fechaemergencialote;
  
  public static volatile SingularAttribute<Librodecampo, Date> fechacosecha;
}


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Librodecampo_.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */