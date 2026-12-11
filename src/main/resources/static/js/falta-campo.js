/* Paso 44 · RNF-007: aviso "Falta 1 respuesta" que se limpia solo y comentario directo por parte.
   No cambia el cálculo RULA ni los valores que se envían: solo marca, desmarca y muestra textos. */
(function (raiz) {
  'use strict';
  const TEXTO_AVISO = '⚠ Elige una opción para seguir.';
  const TEXTO_BARRA = 'Falta 1 respuesta';
  // Partes del cuerpo cuyo bloque "¿Algo más en…?" lleva comentario siempre visible.
  const PARTES_DIRECTAS = ['BRAZO', 'ANTEBRAZO', 'MUNECA', 'CUELLO', 'TRONCO', 'PIERNAS'];
  const NOTA_BRAZO = 'Brazo que hace el esfuerzo';

  const etiqueta = el => String(el?.tagName || '').toUpperCase();
  const esControl = el => ['INPUT', 'SELECT', 'TEXTAREA'].includes(etiqueta(el));

  /** Devuelve el botón que contiene al elemento (o el propio elemento si es un botón). */
  function botonDe(el) {
    for (let n = el; n; n = n.parentElement) if (etiqueta(n) === 'BUTTON') return n;
    return null;
  }

  /** Devuelve el contenedor role="group" más cercano, o null. */
  function grupoDe(el) {
    for (let n = el; n; n = n.parentElement) if (n.getAttribute?.('role') === 'group') return n;
    return null;
  }

  /** Dice si el elemento se ve: ni él ni sus padres están ocultos con hidden. */
  function visible(el) {
    for (let n = el; n; n = n.parentElement) if (n.hidden) return false;
    return true;
  }

  /** Busca el elemento marcado como faltante al que pertenece un aviso. */
  function duenoDe(mensaje) {
    if (mensaje.duenoFalta) return mensaje.duenoFalta;
    for (let n = mensaje.parentElement; n; n = n.parentElement) if (n.classList?.contains('campo-falta')) return n;
    return null;
  }

  /** RNF-007: marca un elemento como faltante y pone el aviso fuera de cualquier botón. */
  function marcar(el, documento) {
    if (!el) return null;
    el.classList.add('campo-falta');
    el.setAttribute('aria-invalid', 'true');
    if (el.avisoFalta && el.avisoFalta.parentElement) return el.avisoFalta;
    const doc = documento || el.ownerDocument || raiz.document;
    const mensaje = doc.createElement('p');
    mensaje.dataset.errorOpcion = '';
    mensaje.className = 'alerta';
    mensaje.setAttribute('role', 'alert');
    mensaje.textContent = TEXTO_AVISO;
    mensaje.duenoFalta = el;
    el.avisoFalta = mensaje;
    const boton = botonDe(el);
    if (boton) (grupoDe(boton) || boton).after(mensaje);   // nunca dentro de un <button>
    else if (esControl(el)) el.parentElement.append(mensaje);
    else el.append(mensaje);
    return mensaje;
  }

  /** Quita la marca de faltante y su aviso de un elemento. */
  function quitar(el) {
    el.classList.remove('campo-falta');
    el.removeAttribute('aria-invalid');
    el.avisoFalta?.remove();
    el.avisoFalta = null;
    el.querySelectorAll?.('[data-error-opcion]').forEach(m => m.remove());
  }

  /** RNF-007: recorre todas las marcas y quita las que ya no faltan; devuelve cuántas siguen visibles. */
  function limpiar(contenedor, sigueFaltando) {
    for (const el of [...contenedor.querySelectorAll('.campo-falta')]) if (!sigueFaltando(el)) quitar(el);
    for (const m of [...contenedor.querySelectorAll('[data-error-opcion]')]) {
      const dueno = duenoDe(m);
      if (!dueno || !dueno.classList.contains('campo-falta')) m.remove();
    }
    return [...contenedor.querySelectorAll('.campo-falta')].filter(visible).length;
  }

  /** Texto de la barra inferior: solo avisa si hay algo faltante a la vista. */
  function textoBarra(contenedor) {
    return [...contenedor.querySelectorAll('.campo-falta')].some(visible) ? TEXTO_BARRA : '';
  }

  /** RNF-007: cuadro de comentario siempre visible (1 línea que crece hasta 3, máx. 300 caracteres). */
  function comentarioDirecto(documento, nombre, alEscribir) {
    const caja = documento.createElement('div');
    caja.className = 'nota-pregunta nota-directa';
    const texto = documento.createElement('textarea');
    texto.rows = 1;
    texto.maxLength = 300;
    texto.placeholder = 'Comentario (opcional)';
    texto.setAttribute('aria-label', 'Comentario · ' + nombre);
    texto.dataset.comentarioParte = nombre;
    const crecer = () => {
      texto.rows = 1;
      while (texto.rows < 3 && texto.scrollHeight > texto.clientHeight) texto.rows++;
    };
    texto.addEventListener('input', () => { crecer(); alEscribir?.(texto.value); });
    caja.crecer = crecer;
    caja.texto = texto;
    caja.append(texto);
    return caja;
  }

  const api = {TEXTO_AVISO, TEXTO_BARRA, PARTES_DIRECTAS, NOTA_BRAZO, marcar, quitar, limpiar, textoBarra, visible, comentarioDirecto};
  if (typeof module !== 'undefined' && module.exports) module.exports = api;
  else raiz.AplomoFalta = api;
})(typeof window !== 'undefined' ? window : globalThis);
