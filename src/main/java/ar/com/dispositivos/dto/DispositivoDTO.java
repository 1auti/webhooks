/**
 * 
 */
package ar.com.dispositivos.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;

import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;

/**
 * 
 */
@NoArgsConstructor
@AllArgsConstructor
public class DispositivoDTO {
    public int id;
    public String contexto;
    public String nombre;
    public Integer tipoDeDispositivoId;
    public Integer marcaId;
    public Integer modeloId;
    public Integer municipioId;
    public Integer provinciaId;
    public Integer empresaId;
    public Integer leyId;
    public Integer juzgadoId;
    
    @JsonProperty("frecuencia_de_recoleccion")
    @SerializedName("frecuencia_de_recoleccion")
    public int frecuenciaDeRecoleccion;
    
    public String equipamiento;
    public boolean relay;
    public String localidad;
    public String ubicacion;
    public Object geolocalizacion;
    
    @JsonProperty("ejido_urbano")
    @SerializedName("ejido_urbano")
    public String ejidoUrbano;
    
    public String homologacion;
    public String sentido;
    public String mano;
    
    @JsonProperty("tiempo_luz_roja")
    @SerializedName("tiempo_luz_roja")
    public Integer tiempoLuzRoja;
    @JsonProperty("tiempo_luz_amarilla")
    @SerializedName("tiempo_luz_amarilla")
    public Integer tiempoLuzAmarilla;
    @JsonProperty("tiempo_luz_verde")
    @SerializedName("tiempo_luz_verde")    
    public Integer tiempoLuzVerde;
    @JsonProperty("cantidad_de_carriles")
    @SerializedName("cantidad_de_carriles")
    public Integer cantidadDeCarriles;
    
    //public Date createdTimestamp;
    
    @JsonProperty("fecha_emision_disposicion_provincial")    
    @SerializedName("fecha_emision_disposicion_provincial")    
    public String fechaEmisionDisposicionProvincial;
    @JsonProperty("fecha_emision_disposicion_nacional")
    @SerializedName("fecha_emision_disposicion_nacional")
    public String fechaEmisionDisposicionNacional;
    
    public String status;
    
    @JsonProperty("path_disposicion_provincial")
    @SerializedName("path_disposicion_provincial")
    public String pathDisposicionProvincial;
    @JsonProperty("path_disposicion_nacional")
    @SerializedName("path_disposicion_nacional")
    public String pathDisposicionNacional;

    public Object provincia;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getContexto() {
		return contexto;
	}

	public void setContexto(String contexto) {
		this.contexto = contexto;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getTipoDeDispositivoId() {
		return tipoDeDispositivoId;
	}

	public void setTipoDeDispositivoId(Integer tipoDeDispositivoId) {
		this.tipoDeDispositivoId = tipoDeDispositivoId;
	}

	public Integer getMarcaId() {
		return marcaId;
	}

	public void setMarcaId(Integer marcaId) {
		this.marcaId = marcaId;
	}

	public Integer getModeloId() {
		return modeloId;
	}

	public void setModeloId(Integer modeloId) {
		this.modeloId = modeloId;
	}

	public Integer getMunicipioId() {
		return municipioId;
	}

	public void setMunicipioId(Integer municipioId) {
		this.municipioId = municipioId;
	}

	public Integer getProvinciaId() {
		return provinciaId;
	}

	public void setProvinciaId(Integer provinciaId) {
		this.provinciaId = provinciaId;
	}

	public Integer getEmpresaId() {
		return empresaId;
	}

	public void setEmpresaId(Integer empresaId) {
		this.empresaId = empresaId;
	}

	public Integer getLeyId() {
		return leyId;
	}

	public void setLeyId(Integer leyId) {
		this.leyId = leyId;
	}

	public Integer getJuzgadoId() {
		return juzgadoId;
	}

	public void setJuzgadoId(Integer juzgadoId) {
		this.juzgadoId = juzgadoId;
	}

	public int getFrecuenciaDeRecoleccion() {
		return frecuenciaDeRecoleccion;
	}

	public void setFrecuenciaDeRecoleccion(int frecuenciaDeRecoleccion) {
		this.frecuenciaDeRecoleccion = frecuenciaDeRecoleccion;
	}

	public String getEquipamiento() {
		return equipamiento;
	}

	public void setEquipamiento(String equipamiento) {
		this.equipamiento = equipamiento;
	}

	public boolean isRelay() {
		return relay;
	}

	public void setRelay(boolean relay) {
		this.relay = relay;
	}

	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	public String getUbicacion() {
		return ubicacion;
	}

	public void setUbicacion(String ubicacion) {
		this.ubicacion = ubicacion;
	}

	public Object getGeolocalizacion() {
		return geolocalizacion;
	}

	public void setGeolocalizacion(Object geolocalizacion) {
		this.geolocalizacion = geolocalizacion;
	}

	public String getEjidoUrbano() {
		return ejidoUrbano;
	}

	public void setEjidoUrbano(String ejidoUrbano) {
		this.ejidoUrbano = ejidoUrbano;
	}

	public String getHomologacion() {
		return homologacion;
	}

	public void setHomologacion(String homologacion) {
		this.homologacion = homologacion;
	}

	public String getSentido() {
		return sentido;
	}

	public void setSentido(String sentido) {
		this.sentido = sentido;
	}

	public String getMano() {
		return mano;
	}

	public void setMano(String mano) {
		this.mano = mano;
	}

	public Integer getTiempoLuzRoja() {
		return tiempoLuzRoja;
	}

	public void setTiempoLuzRoja(Integer tiempoLuzRoja) {
		this.tiempoLuzRoja = tiempoLuzRoja;
	}

	public Integer getTiempoLuzAmarilla() {
		return tiempoLuzAmarilla;
	}

	public void setTiempoLuzAmarilla(Integer tiempoLuzAmarilla) {
		this.tiempoLuzAmarilla = tiempoLuzAmarilla;
	}

	public Integer getTiempoLuzVerde() {
		return tiempoLuzVerde;
	}

	public void setTiempoLuzVerde(Integer tiempoLuzVerde) {
		this.tiempoLuzVerde = tiempoLuzVerde;
	}

	public Integer getCantidadDeCarriles() {
		return cantidadDeCarriles;
	}

	public void setCantidadDeCarriles(Integer cantidadDeCarriles) {
		this.cantidadDeCarriles = cantidadDeCarriles;
	}

	public String getFechaEmisionDisposicionProvincial() {
		return fechaEmisionDisposicionProvincial;
	}

	public void setFechaEmisionDisposicionProvincial(String fechaEmisionDisposicionProvincial) {
		this.fechaEmisionDisposicionProvincial = fechaEmisionDisposicionProvincial;
	}

	public String getFechaEmisionDisposicionNacional() {
		return fechaEmisionDisposicionNacional;
	}

	public void setFechaEmisionDisposicionNacional(String fechaEmisionDisposicionNacional) {
		this.fechaEmisionDisposicionNacional = fechaEmisionDisposicionNacional;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPathDisposicionProvincial() {
		return pathDisposicionProvincial;
	}

	public void setPathDisposicionProvincial(String pathDisposicionProvincial) {
		this.pathDisposicionProvincial = pathDisposicionProvincial;
	}

	public String getPathDisposicionNacional() {
		return pathDisposicionNacional;
	}

	public void setPathDisposicionNacional(String pathDisposicionNacional) {
		this.pathDisposicionNacional = pathDisposicionNacional;
	}

	public Object getProvincia() {
		return provincia;
	}

	public void setProvincia(Object provincia) {
		this.provincia = provincia;
	}
    
    
    
    
    
}
