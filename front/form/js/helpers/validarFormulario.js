// js/helpers/validarFormulario.js
import { REGEX_PATTERNS } from "./expresionesRegulares.js";

const EDAD_MIN = 14;
const $ = (id) => document.getElementById(id);

function markInvalid(el, msg) {
  el.classList.add("incorrecto");
  if (msg) el.setAttribute("title", msg);
}
function clearInvalid(el) {
  el.classList.remove("incorrecto");
  el.removeAttribute("title");
}

function minEdadOk(fechaYYYYMMDD, min = EDAD_MIN) {
  if (!fechaYYYYMMDD) return false;
  const hoy = new Date();
  const [y, m, d] = fechaYYYYMMDD.split("-").map((n) => parseInt(n, 10));
  if (!y || !m || !d) return false;
  let edad = hoy.getFullYear() - y;
  const mes = hoy.getMonth() + 1 - m;
  if (mes < 0 || (mes === 0 && hoy.getDate() < d)) edad--;
  return edad >= min;
}

/** Añade validación “en vivo” (focus/blur/keyup) */
export function initValidation() {
  const map = [
    {
      id: "primerNombre",
      regex: REGEX_PATTERNS.nombre,
      msg: "Solo letras (2-30)",
    },
    {
      id: "segundoNombre",
      regex: REGEX_PATTERNS.nombre,
      msg: "Solo letras (2-30)",
      optional: true,
    },
    {
      id: "primerApellido",
      regex: REGEX_PATTERNS.apellido,
      msg: "Solo letras (2-30)",
    },
    {
      id: "segundoApellido",
      regex: REGEX_PATTERNS.apellido,
      msg: "Solo letras (2-30)",
      optional: true,
    },
    { id: "numeroId", regex: REGEX_PATTERNS.documento, msg: "6 a 12 números" },
    {
      id: "direccion",
      regex: REGEX_PATTERNS.direccion,
      msg: "Verifique la dirección",
    },
  ];

  for (const f of map) {
    const el = $(f.id);
    if (!el) continue;

    el.addEventListener("keyup", () => {
      const val = el.value.trim();
      if (f.optional && val === "") {
        clearInvalid(el);
        return;
      }
      if (f.regex.test(val)) clearInvalid(el);
      else markInvalid(el, f.msg);
    });

    el.addEventListener("focus", () => {
      const val = el.value.trim();
      if (f.optional && val === "") return;
      if (!f.regex.test(val)) markInvalid(el, f.msg);
    });

    el.addEventListener("blur", () => clearInvalid(el));
  }

  // Fecha (edad mínima)
  const fecha = $("fechaNacimiento");
  if (fecha) {
    fecha.addEventListener("change", () => {
      if (minEdadOk(fecha.value)) clearInvalid(fecha);
      else markInvalid(fecha, `Edad mínima: ${EDAD_MIN}`);
    });
    fecha.addEventListener("blur", () => clearInvalid(fecha));
  }
}

/**
 * Valida TODO el formulario y, si está OK, devuelve el payload listo para el POST.
 * @returns {{ ok: boolean, payload?: object }}
 */
export function validateAndBuildPayload() {
  let ok = true;
  const idsToClear = [
    "numeroId",
    "primerNombre",
    "segundoNombre",
    "primerApellido",
    "segundoApellido",
    "fechaNacimiento",
    "direccion",
    "tipoId",
    "paisId",
    "departamentoId",
    "ciudadId",
    "marcaId",
  ];
  idsToClear.forEach((id) => {
    const el = document.getElementById(id);
    if (el) clearInvalid(el);
  });

  // Campos de texto
  const primerNombre = $("primerNombre").value.trim();
  const segundoNombre = $("segundoNombre")?.value.trim() || "";
  const primerApellido = $("primerApellido").value.trim();
  const segundoApellido = $("segundoApellido")?.value.trim() || "";
  const direccion = $("direccion").value.trim();
  const fechaNacimiento = $("fechaNacimiento").value;

  if (!REGEX_PATTERNS.nombre.test(primerNombre)) {
    markInvalid($("primerNombre"), "Solo letras (2-30)");
    ok = false;
  }
  if (segundoNombre && !REGEX_PATTERNS.nombre.test(segundoNombre)) {
    markInvalid($("segundoNombre"), "Solo letras (2-30)");
    ok = false;
  }
  if (!REGEX_PATTERNS.apellido.test(primerApellido)) {
    markInvalid($("primerApellido"), "Solo letras (2-30)");
    ok = false;
  }
  if (segundoApellido && !REGEX_PATTERNS.apellido.test(segundoApellido)) {
    markInvalid($("segundoApellido"), "Solo letras (2-30)");
    ok = false;
  }
  if (!REGEX_PATTERNS.direccion.test(direccion)) {
    markInvalid($("direccion"), "Verifique la dirección");
    ok = false;
  }
  if (!minEdadOk(fechaNacimiento)) {
    markInvalid($("fechaNacimiento"), `Edad mínima: ${EDAD_MIN}`);
    ok = false;
  }

  // Numéricos / selects
  const numeroId = Number($("numeroId").value);
  if (!REGEX_PATTERNS.documento.test(String(numeroId))) {
    markInvalid($("numeroId"), "6 a 12 números");
    ok = false;
  }

  const tipoId = Number($("tipoId").value);
  const paisId = Number($("paisId").value);
  const departamentoId = Number($("departamentoId").value);
  const ciudadId = Number($("ciudadId").value);
  const marcaId = Number($("marcaId").value);

  const selects = [
    { id: "tipoId", val: tipoId, msg: "Seleccione un tipo" },
    { id: "paisId", val: paisId, msg: "Seleccione un país" },
    {
      id: "departamentoId",
      val: departamentoId,
      msg: "Seleccione un departamento",
    },
    { id: "ciudadId", val: ciudadId, msg: "Seleccione una ciudad" },
    { id: "marcaId", val: marcaId, msg: "Seleccione una marca" },
  ];
  for (const s of selects) {
    if (!Number.isFinite(s.val) || s.val <= 0) {
      markInvalid($(s.id), s.msg);
      ok = false;
    }
  }

  if (!ok) return { ok: false };

  // Si todo OK, armamos el payload para el backend
  const payload = {
    numeroId,
    primerNombre,
    segundoNombre,
    primerApellido,
    segundoApellido,
    fechaNacimiento, // "YYYY-MM-DD"
    direccion,
    tipoId,
    paisId,
    departamentoId,
    ciudadId,
    marcaId,
  };
  return { ok: true, payload };
}
