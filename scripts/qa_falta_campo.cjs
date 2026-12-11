// Paso 44 · RNF-007: el aviso "Falta 1 respuesta" se limpia y el comentario por parte está siempre visible.
const test = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const F = require('../src/main/resources/static/js/falta-campo.js');

// DOM mínimo de prueba: solo lo que usa falta-campo.js.
class Nodo {
  constructor(tag) {
    this.tagName = tag.toUpperCase(); this.children = []; this.parentElement = null;
    this.attrs = {}; this.dataset = {}; this.hidden = false; this.textContent = '';
    const clases = new Set();
    this.classList = {add: c => clases.add(c), remove: c => clases.delete(c), contains: c => clases.has(c)};
    Object.defineProperty(this, 'className', {get: () => [...clases].join(' '),
      set: v => { clases.clear(); String(v).split(/\s+/).filter(Boolean).forEach(c => clases.add(c)); }});
  }
  setAttribute(k, v) { this.attrs[k] = String(v); }
  getAttribute(k) { return k in this.attrs ? this.attrs[k] : null; }
  removeAttribute(k) { delete this.attrs[k]; }
  addEventListener() {}
  append(...nodos) { for (const n of nodos) { n.remove(); n.parentElement = this; this.children.push(n); } }
  after(n) { n.remove(); const p = this.parentElement; n.parentElement = p; p.children.splice(p.children.indexOf(this) + 1, 0, n); }
  remove() { const p = this.parentElement; if (p) { p.children.splice(p.children.indexOf(this), 1); this.parentElement = null; } }
  cumple(sel) {
    if (sel === '.campo-falta') return this.classList.contains('campo-falta');
    if (sel === '[data-error-opcion]') return 'errorOpcion' in this.dataset;
    return this.tagName === sel.toUpperCase();
  }
  querySelectorAll(sel) {
    const out = [];
    const recorrer = n => n.children.forEach(h => { if (h.cumple(sel)) out.push(h); recorrer(h); });
    recorrer(this);
    return out;
  }
  querySelector(sel) { return this.querySelectorAll(sel)[0] || null; }
}
const doc = {createElement: t => new Nodo(t)};
const dentroDeBoton = m => { for (let n = m.parentElement; n; n = n.parentElement) if (n.tagName === 'BUTTON') return true; return false; };

function pantallaPostura() {
  const form = new Nodo('form');
  const chips = new Nodo('div'); chips.setAttribute('role', 'group');
  const botones = {};
  for (const lado of ['AUTO', 'DERECHO', 'IZQUIERDO', 'AMBOS']) { const b = new Nodo('button'); b.dataset.ladoCampo = lado; botones[lado] = b; chips.append(b); }
  const muneca = new Nodo('section'); muneca.dataset.parte = 'MUNECA';
  const campoMuneca = new Nodo('div'); campoMuneca.className = 'campo-muneca'; muneca.append(campoMuneca);
  const cuello = new Nodo('section'); cuello.dataset.parte = 'CUELLO'; cuello.hidden = true;
  form.append(chips, muneca, cuello);
  return {form, chips, botones, muneca, campoMuneca, cuello};
}

test('Seguir sin brazo muestra aviso; al elegir Izquierdo no queda ninguna marca ni texto en la barra', () => {
  const p = pantallaPostura();
  let modoLado = 'AUTO';
  const sigue = el => modoLado === 'AUTO' && el === p.botones.DERECHO;
  F.marcar(p.botones.DERECHO, doc);
  assert.equal(F.textoBarra(p.form), 'Falta 1 respuesta');
  assert.equal(p.form.querySelectorAll('[data-error-opcion]').length, 1);
  modoLado = 'IZQUIERDO';
  assert.equal(F.limpiar(p.form, sigue), 0);
  assert.equal(p.form.querySelectorAll('.campo-falta').length, 0);
  assert.equal(p.form.querySelectorAll('[data-error-opcion]').length, 0);
  assert.equal(p.botones.DERECHO.getAttribute('aria-invalid'), null);
  assert.equal(F.textoBarra(p.form), '');
});

test('falta la muñeca: aviso; al elegir "Muy doblada" la barra queda vacía', () => {
  const p = pantallaPostura();
  let muneca = '';
  F.marcar(p.campoMuneca, doc);
  assert.equal(F.textoBarra(p.form), 'Falta 1 respuesta');
  muneca = 'MUY_DOBLADA';
  F.limpiar(p.form, () => !muneca);
  assert.equal(F.textoBarra(p.form), '');
  assert.equal(p.form.querySelectorAll('[data-error-opcion]').length, 0);
});

test('ningún aviso queda dentro de un botón; va después del grupo de chips', () => {
  const p = pantallaPostura();
  for (const b of Object.values(p.botones)) F.marcar(b, doc);
  const avisos = p.form.querySelectorAll('[data-error-opcion]');
  assert.ok(avisos.length > 0);
  for (const m of avisos) assert.equal(dentroDeBoton(m), false);
  assert.equal(p.form.children[p.form.children.indexOf(p.chips) + 1].dataset.errorOpcion, '');
});

test('el aviso de una parte oculta no se arrastra a la parte a la vista', () => {
  const p = pantallaPostura();
  F.marcar(p.cuello, doc);
  assert.equal(F.limpiar(p.form, () => true), 0);
  assert.equal(F.textoBarra(p.form), '');
  p.cuello.hidden = false;
  assert.equal(F.textoBarra(p.form), 'Falta 1 respuesta');
});

test('un aviso huérfano (su elemento ya no falta) se borra', () => {
  const p = pantallaPostura();
  const m = F.marcar(p.botones.DERECHO, doc);
  p.botones.DERECHO.classList.remove('campo-falta');
  F.limpiar(p.form, () => true);
  assert.equal(m.parentElement, null);
});

test('cada bloque "¿Algo más…?" tiene comentario visible y sin "+ Agregar nota"', () => {
  assert.deepEqual(F.PARTES_DIRECTAS, ['BRAZO', 'ANTEBRAZO', 'MUNECA', 'CUELLO', 'TRONCO', 'PIERNAS']);
  const guardadas = new Map();
  for (const nombre of ['Brazo', 'Antebrazo', 'Muñeca', 'Cuello', 'Tronco', 'Piernas', F.NOTA_BRAZO]) {
    const caja = F.comentarioDirecto(doc, nombre, v => guardadas.set(nombre, v));
    const texto = caja.querySelector('textarea');
    assert.ok(texto, nombre);
    assert.equal(F.visible(texto), true);
    assert.equal(caja.tagName, 'DIV');
    assert.equal(caja.querySelector('summary'), null);
    assert.ok(!JSON.stringify(caja.children.map(c => c.textContent)).includes('Agregar nota'));
    assert.equal(texto.placeholder, 'Comentario (opcional)');
    assert.equal(texto.maxLength, 300);
    assert.equal(texto.rows, 1);
  }
  const fuente = fs.readFileSync(path.join(__dirname, '../src/main/resources/static/js/conversacion-evaluacion.js'), 'utf8');
  assert.match(fuente, /agregarNota\(chipAuto\.parentElement,window\.AplomoFalta\.NOTA_BRAZO,false,true/);
  assert.match(fuente, /PARTES_DIRECTAS\.includes\(grupo\.dataset\.parte\)/);
  // Las demás preguntas (jornada, carga, esfuerzo, tirones, condiciones) conservan "+ Agregar nota".
  assert.match(fuente, /'\+ Agregar nota'/);
});
