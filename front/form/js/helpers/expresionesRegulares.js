export const REGEX_PATTERNS = {
  nombre: /^[a-zA-ZáéíóúÁÉÍÓÚñÑ\s]{2,30}$/,
  nombreOpcional: /^$|^[a-zA-ZáéíóúÁÉÍÓÚñÑ\s]{2,30}$/, 
  apellido: /^[a-zA-ZáéíóúÁÉÍÓÚñÑ\s]{2,30}$/,
  apellidoOpcional: /^$|^[a-zA-ZáéíóúÁÉÍÓÚñÑ\s]{2,30}$/, 
  documento: /^\d{6,12}$/,
  direccion:
    /^(?=.{5,50}$)(?=.*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ])(?=.*\d)[A-Za-zÁÉÍÓÚÜÑáéíóúüñ0-9#\-\.\,\/\s°ºª]+$/,
};
