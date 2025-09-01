// js/main.js
import {
  initValidation,
  validateAndBuildPayload,
} from "./helpers/validarFormulario.js";

// ====== CONFIG de API ======
const BASE_URL =
  location.port === "8080"
    ? `${location.origin}/api/v1`
    : `http://localhost:8080/api/v1`;

// ====== Helpers DOM/Red ======
const $ = (id) => document.getElementById(id);

async function fetchJSON(pathWithQuery, init = {}) {
  const url = `${BASE_URL}${pathWithQuery}`;
  const res = await fetch(url, init);
  if (!res.ok) {
    const text = await res.text().catch(() => "");
    throw new Error(`HTTP ${res.status} ${url}\n${text}`);
  }
  return res.json();
}
function option(text, value = "") {
  const o = document.createElement("option");
  o.value = value;
  o.textContent = text;
  return o;
}
function fillSelect(selectEl, items, idKey, textKey, placeholder) {
  selectEl.innerHTML = "";
  selectEl.appendChild(option(placeholder, ""));
  for (const it of items) {
    const opt = option(String(it[textKey]), String(it[idKey]));
    selectEl.appendChild(opt);
  }
}
function setLoading(selectEl, loadingText = "Cargando...") {
  selectEl.innerHTML = "";
  selectEl.appendChild(option(loadingText, ""));
  selectEl.disabled = true;
}
function detectKey(obj, candidates) {
  for (const c of candidates) if (c in obj) return c;
  return null;
}

// ====== Catálogos ======
async function loadTiposId() {
  const data = await fetchJSON("/tipos-id");
  const first = data[0] || {};
  const idKey = detectKey(first, ["codId", "cod_id", "id"]);
  const textKey = detectKey(first, ["tipo", "nombre"]);
  if (!idKey || !textKey) throw new Error("Estructura desconocida en tipos-id");
  fillSelect($("tipoId"), data, idKey, textKey, "-- Tipo de documento --");
}
async function loadPaises() {
  const data = await fetchJSON("/paises");
  const first = data[0] || {};
  const idKey = detectKey(first, ["codPais", "cod_pais", "id"]);
  const textKey = detectKey(first, ["pais", "nombre"]);
  if (!idKey || !textKey) throw new Error("Estructura desconocida en paises");
  fillSelect($("paisId"), data, idKey, textKey, "Seleccione un país");
}
async function loadMarcas() {
  const data = await fetchJSON("/marcas");
  const first = data[0] || {};
  const idKey = detectKey(first, ["codMarca", "cod_marca", "id"]);
  const textKey = detectKey(first, ["marca", "nombre"]);
  if (!idKey || !textKey) throw new Error("Estructura desconocida en marcas");
  fillSelect($("marcaId"), data, idKey, textKey, "Seleccione una marca");
}
async function loadDepartamentos(paisId) {
  setLoading($("departamentoId"));
  setLoading($("ciudadId"), "Seleccione una ciudad");
  const data = await fetchJSON(
    `/departamentos?paisId=${encodeURIComponent(paisId)}`
  );
  const first = data[0] || {};
  const idKey = detectKey(first, ["id", "codDepartamento", "cod_departamento"]);
  const textKey = detectKey(first, ["nombre", "departamento"]);
  if (!idKey || !textKey)
    throw new Error("Estructura desconocida en departamentos");
  fillSelect(
    $("departamentoId"),
    data,
    idKey,
    textKey,
    "Seleccione un departamento"
  );
  $("departamentoId").disabled = false;
  $("ciudadId").disabled = true;
}
async function loadCiudades(departamentoId) {
  setLoading($("ciudadId"));
  const data = await fetchJSON(
    `/ciudades?departamentoId=${encodeURIComponent(departamentoId)}`
  );
  const first = data[0] || {};
  const idKey = detectKey(first, ["id", "codCiudad", "cod_ciudad"]);
  const textKey = detectKey(first, ["nombre", "ciudad"]);
  if (!idKey || !textKey) throw new Error("Estructura desconocida en ciudades");
  fillSelect($("ciudadId"), data, idKey, textKey, "Seleccione una ciudad");
  $("ciudadId").disabled = false;
}

// ====== INIT ======
document.addEventListener("DOMContentLoaded", async () => {
  // Inicializa validaciones (archivo separado)
  initValidation();

  // Estados iniciales de selects dependientes
  $("departamentoId").disabled = true;
  $("ciudadId").disabled = true;

  // Carga catálogos
  const errores = [];
  try {
    await loadTiposId();
  } catch (e) {
    console.error(e);
    errores.push("tipos-id");
  }
  try {
    await loadPaises();
  } catch (e) {
    console.error(e);
    errores.push("paises");
  }
  try {
    await loadMarcas();
  } catch (e) {
    console.error(e);
    errores.push("marcas");
  }

  if (errores.length) {
    alert(
      `Error cargando catálogos: ${errores.join(
        ", "
      )}.\nRevisa que el backend esté en ${BASE_URL} y las rutas existan.`
    );
    return;
  }

  // Dependencias
  $("paisId").addEventListener("change", (e) => {
    const v = e.target.value;
    if (v) loadDepartamentos(v);
    else {
      $("departamentoId").innerHTML = "";
      $("departamentoId").disabled = true;
      $("ciudadId").innerHTML = "";
      $("ciudadId").disabled = true;
    }
  });

  $("departamentoId").addEventListener("change", (e) => {
    const v = e.target.value;
    if (v) loadCiudades(v);
    else {
      $("ciudadId").innerHTML = "";
      $("ciudadId").disabled = true;
    }
  });

  // Envío
  document.querySelector("form").addEventListener("submit", async (ev) => {
    ev.preventDefault();

    const { ok, payload } = validateAndBuildPayload();
    if (!ok) {
      Swal.fire({
        title: "ups!",
        text: "corrige los campos marcados",
        icon: "error",
      });
      return;
    }

    try {
      const data = await fetchJSON("/clientes", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });
      Swal.fire({
        title: "Registro exitoso!",
        text: "Ahora eres parte de las nuevas tendencias",
        icon: "success",
      });

      // Reset y dejar selects dependientes deshabilitados
      ev.target.reset();
      $("departamentoId").disabled = true;
      $("ciudadId").disabled = true;
    } catch (e) {
      console.error(e);
      Swal.fire({
        title: "The Internet?",
        text: "That thing is still around?",
        icon: "error",
      });
    }
  });
});
