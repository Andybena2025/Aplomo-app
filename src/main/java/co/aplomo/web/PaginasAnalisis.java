package co.aplomo.web;

import co.aplomo.rula.MotorRula.Calculo;
import co.aplomo.rula.MotorRula.Carga;
import co.aplomo.seguridad.Sesiones.Sesion;
import co.aplomo.servicio.Evaluaciones;

import java.util.Locale;

import static co.aplomo.web.Html.escapar;

/**
 * RF-017 a RF-021, RNF-002: pasos 4–6 y resultado con los componentes originales del mock.
 */
public final class PaginasAnalisis {
    private PaginasAnalisis() {
    }

    /**
     * Nombre y referencia anatómica de cada segmento, compartidos por medición y desglose.
     */
    public static final String[][] SEGMENTOS = {{"BRAZO", "Brazo", "Cadera · Hombro · Codo"}, {"ANTEBRAZO",
            "Antebrazo", "Hombro · Codo · Muñeca"}, {"MUNECA", "Muñeca", "Codo · Muñeca · Nudillos"}, {"CUELLO",
            "Cuello", "Cadera · Hombro · Coronilla"}, {"TRONCO", "Tronco", "Cadera · Hombro · vertical"}};

    /**
     * Casillas observadas por el Administrador; no se infiere nada con IA.
     */
    public static final String[][] AJUSTES = {{"hombroElevado", "Hombro levantado", "+1 al brazo"}, {"brazoSeparado",
            "Brazo separado del cuerpo", "+1 al brazo"}, {"brazoApoyado", "Brazo apoyado", "−1 al brazo"}, {
        "antebrazoCruza", "Antebrazo cruza el cuerpo o sale hacia un lado", "+1 al antebrazo"}, {"munecaDesviada",
            "Muñeca doblada hacia un lado", "+1 a la muñeca"}, {"cuelloGirado", "Cuello girado", "+1 al cuello"}, {
        "cuelloInclinado", "Cabeza inclinada hacia un lado", "+1 al cuello"}, {"troncoGirado", "Tronco girado",
            "+1 " + "al tronco"}, {"troncoInclinado", "Tronco inclinado hacia un lado", "+1 al tronco"}};

    /**
     * Presenta los tres pasos nuevos dentro del mismo formulario, sin cálculos en JavaScript. RNF-011.
     */
    public static String pasos() {
        StringBuilder contenido = new StringBuilder(
                "<section class=\"card stack\" data-paso=\"4\" hidden><h2>Ángulos con 3 punto" +
                        "s</h2><p class=\"muted small\">Marca los seis puntos sobre la foto. Puedes a" +
                        "rrastrarlos o escribir los ángulos a mano. Revisa cada foto por separado.</p" +
                        "><div class=\"tabs\" data-tabs-fotos></div><label class=\"check\"><input typ" +
                        "e=\"checkbox\" data-analizar-foto><span>Analizar esta foto. Si solo sirve de" +
                        " apoyo, conserva la imagen sin calcular un puntaje.</span></label><div data-" +
                        "editor-foto class=\"stack\"><div class=\"field\"><label for=\"ladoAnalisis\"" +
                        ">Lado evaluado</label><select id=\"ladoAnalisis\" class=\"input\" data-lado>" +
                        "<option value=\"DERECHO\">Derecho · mira hacia la derecha</option><option va" +
                        "lue=\"IZQUIERDO\">Izquierdo · mira hacia la izquierda</option></select></div" +
                        "><div class=\"measure\"><div class=\"stack\"><div class=\"foto-zoom\"><div c" +
                        "lass=\"zoom-control\" role=\"group\" aria-label=\"Acercar la foto\"><button " +
                        "type=\"button\" data-zoom-menos aria-label=\"Alejar foto\">−</button><output" +
                        " data-zoom-nivel aria-live=\"polite\">1×</output><button type=\"button\" dat" +
                        "a-zoom-mas aria-label=\"Acercar foto\">+</button></div><div class=\"canvasbo" +
                        "x\"><div class=\"zoom-lamina\"><canvas id=\"lienzo\" aria-label=\"Foto para " +
                        "marcar y arrastrar los puntos del cuerpo\"></canvas></div></div></div><div c" +
                        "lass=\"row\"><button type=\"button\" class=\"btn\" data-detectar-puntos>Dete" +
                        "ctar puntos</button><button type=\"button\" class=\"btn\" data-puntos-deshac" +
                        "er>Deshacer</button><button type=\"button\" class=\"btn\" data-puntos-borrar" +
                        ">Borrar puntos</button></div><p class=\"banner small\" role=\"status\" aria-" +
                        "live=\"polite\" data-estado-deteccion hidden></p><span class=\"hint\">Toca o" +
                        " haz clic para marcar. Arrastra un punto para corregirlo.</span></div><div c" +
                        "lass=\"stack\"><div class=\"banner\" role=\"status\" data-siguiente-punto>To" +
                        "ca: Cadera (1 de 6)</div><div class=\"seglist\">");
        for (String[] texto : SEGMENTOS)
            contenido.append("<div class=\"seg medicion\" data-segmento=\"").append(texto[0]).append("\"><div><div>")
                    .append(texto[1]).append("</div><div class=\"hint\">").append(texto[2])
                    .append("</div></div><span class=\"deg\" data-grados>—</span><span class=\"pts\" data" +
                            "-puntos>—</span><div class=\"correccion\"><label class=\"check\"><input type" +
                            "=\"checkbox\" data-manual><span>Escribir ángulo a mano</span></label><input " +
                            "class=\"input num\" type=\"number\" min=\"")
                    .append(texto[0].equals("ANTEBRAZO") ? "0" : "-180")
                    .append("\" max=\"180\" step=\"0.01\" data-angulo-manual aria-label=\"Ángulo manual de ")
                    .append(texto[1].toLowerCase(Locale.ROOT)).append("\" hidden></div></div>");
        contenido.append("</div><p class=\"hint\">Grados positivos: flexión. Grados negativos: extensi" +
                        "ón. Tolerancia neutra: 5°. Si la foto no permite medir un segmento, escribe " +
                        "una medición válida obtenida en el puesto.</p></div></div></div></section>")
                .append("<section class=\"card stack\" data-paso=\"5\" hidden><h2>Ajustes y carga</h2" +
                        "><p class=\"muted small\">Marca solo lo que observas en el puesto. La activi" +
                        "dad y la carga se aplican a ambos grupos.</p><div class=\"tabs\" data-tabs-a" +
                        "justes></div><div class=\"banner\" data-vista-parcial>Completa los ángulos p" +
                        "ara ver la vista previa.</div><div class=\"card stack\"><span class=\"eyebro" +
                        "w\">1 · Ajustes de la postura</span><div class=\"opts\">");
        for (var texto2 : AJUSTES)
            contenido.append("<label class=\"opt\"><input type=\"checkbox\" data-ajuste=\"").append(texto2[0])
                    .append("\"><span>").append(texto2[1]).append(" <span class=\"pts\">").append(texto2[2])
                    .append("</span></span></label>");
        contenido.append("<label class=\"opt\"><input type=\"checkbox\" data-ningun-ajuste><span>Ningu" +
                "no de estos ajustes</span></label></div><div class=\"grid2\"><div class=\"fi" +
                "eld\"><label for=\"giroAnalisis\">Giro de muñeca</label><select class=\"inpu" +
                "t\" id=\"giroAnalisis\" data-giro><option value=\"\">Elige una respuesta</op" +
                "tion><option value=\"MEDIO\">Medio</option><option value=\"EXTREMO\">Extremo" +
                "</option></select></div><div class=\"field\"><label for=\"piernasAnalisis\">" +
                "Piernas y pies</label><select class=\"input\" id=\"piernasAnalisis\" data-pi" +
                "ernas><option value=\"\">Elige una respuesta</option><option value=\"si\">Bi" +
                "en apoyados y equilibrados</option><option value=\"no\">Sin buen apoyo o des" +
                "equilibrados</option></select></div></div></div><div class=\"card stack\"><s" +
                "pan class=\"eyebrow\">2 · Actividad muscular y carga</span><div class=\"fiel" +
                "d\"><label for=\"actividadAnalisis\">¿La postura se mantiene más de 1 minuto" +
                " o el movimiento se repite más de 4 veces por minuto?</label><select class=" +
                "\"input\" id=\"actividadAnalisis\" data-actividad><option value=\"\">Elige u" +
                "na respuesta</option><option value=\"si\">Sí</option><option value=\"no\">Ni" +
                "nguna de las dos</option></select></div><div class=\"field\"><label for=\"ca" +
                "rgaAnalisis\">Carga o fuerza</label><select class=\"input\" id=\"cargaAnalis" +
                "is\" data-carga><option value=\"\">Elige una respuesta</option>");
        String[] cargas = {"Menos de 2 kg · intermitente", "De 2 a 10 kg · intermitente", "De 2 a 10 kg · estática o " +
                "repetitiva", "Más de 10 kg · intermitente", "Más de 10 kg · estática o repetitiva",
                "Golpes o " + "fuerzas bruscas"};
        for (int i = 0; i < cargas.length; i++)
            contenido.append("<option value=\"").append(Carga.values()[i].name()).append("\">").append(cargas[i])
                    .append("</option>");
        return contenido.append("</select></div></div></section><section class=\"card stack\" data-paso=\"6\"" +
                " hidden><h2>Resultado</h2><div data-resultados></div><p class=\"hint\">Revis" +
                "a el resultado antes de guardar. Cada foto analizada conserva su propio lado" +
                ", mediciones y puntaje.</p></section>").toString();
    }

    /**
     * Genera el semáforo y el desglose únicamente con el resultado del servidor. RNF-011.
     */
    public static String resultado(Calculo elemento) {
        var elemento2 = elemento.resultado();
        var elemento3 = elemento2.nivel();
        StringBuilder contenido = new StringBuilder(
                "<div class=\"resultado-foto stack\" data-calculo><div class=\"result\"><div " +
                        "class=\"score ").append(elemento3.color()).append("\" data-puntaje-final=\"")
                .append(elemento2.puntajeFinal()).append("\" aria-label=\"Puntaje ").append(elemento2.puntajeFinal())
                .append("\">").append(elemento2.puntajeFinal())
                .append("</div><div class=\"stack\" style=\"gap:8px\"><span class=\"eyebrow\">Puntaje" +
                        " RULA final</span><span class=\"pill ").append(elemento3.color()).append("\">")
                .append(elemento2.puntajeFinal()).append(" · ").append(escapar(Formularios.etiqueta(elemento3.color())))
                .append(" · Nivel ").append(elemento3.nivelOficialRula()).append("</span><h3>")
                .append(escapar(elemento3.accion())).append("</h3><p class=\"muted small\">")
                .append(escapar(PaginasPendientes.clasificacion(elemento3.color())))
                .append(" · Nivel de actuación oficial RULA ").append(elemento3.nivelOficialRula())
                .append(".</p></div></div><details class=\"guia desglose-rula\"><summary>Ver desglose" +
                        " del cálculo</summary><div class=\"tablewrap\"><table class=\"num\"><thead><" +
                        "tr><th>Grupo</th><th>Segmento</th><th>Ángulo</th><th>Puntos</th></tr></thead" + "><tbody>");
        for (int i = 0; i < elemento.mediciones().size(); i++) {
            var elemento4 = elemento.mediciones().get(i);
            String[] seg = SEGMENTOS[elemento4.segmento().ordinal()];
            contenido.append("<tr data-medicion=\"").append(elemento4.segmento()).append("\" data-grados=\"")
                    .append(elemento4.grados()).append("\" data-puntos=\"").append(elemento4.puntos()).append("\"><td>")
                    .append(i == 0 ? "A" : i == 3 ? "B" : "").append("</td><td>").append(seg[1]).append("</td><td>")
                    .append(String.format(Locale.ROOT, "%.2f", elemento4.grados())).append("°")
                    .append(elemento4.manual() ? " · manual" : "").append("</td><td>").append(elemento4.puntos())
                    .append("</td></tr>");
            if (i == 2) contenido.append("<tr><td></td><td>Giro de muñeca</td><td>—</td><td>")
                    .append(elemento2.segmentos().giro()).append("</td></tr>");
        }
        contenido.append("<tr><td></td><td>Piernas</td><td>—</td><td>").append(elemento2.segmentos().piernas())
                .append("</td></tr>");
        fila(contenido, "Tabla A · Tabla B", elemento2.tablaA() + " · " + elemento2.tablaB());
        fila(contenido, "Actividad muscular · carga (ambos grupos)",
                "+" + elemento2.actividad() + " · +" + elemento2.carga());
        fila(contenido, "Grupo A ajustado · Grupo B ajustado", elemento2.puntajeA() + " · " + elemento2.puntajeB());
        return contenido.append("</tbody></table></div></details></div>").toString();
    }

    /**
     * Añade análisis con el mismo recorrido de fotos, lado, cuerpo, esfuerzo y resultado. RNF-011.
     */
    public static String continuar(Sesion sesion, Evaluaciones.Consulta evaluacion) {
        return RevisionEvaluacion.continuar(sesion, evaluacion);
    }

    /**
     * RF-014/026: añade análisis con el lugar real y el informe de la empresa autorizada.
     */
    public static String continuar(Sesion sesion, Evaluaciones.Consulta evaluacion, Evaluaciones.Contexto contexto) {
        return ConversacionEvaluacion.continuar(sesion, evaluacion, contexto);
    }

    /**
     * RNF-011: operación del componente.
     */
    public static String botonesGuardar() {
        return "<button type=\"submit\" class=\"btn p\" name=\"destino_guardado\" value=\"SI" +
                "GUIENTE\" data-guardar-evaluacion hidden>Guardar y evaluar siguiente puesto<" +
                "/button><button type=\"submit\" class=\"btn\" name=\"destino_guardado\" valu" +
                "e=\"VOLVER\" data-guardar-volver hidden>Guardar y volver a la visita</button" + ">";
    }

    /**
     * RNF-011: operación del componente.
     */
    public static String scripts() {
        return "<script src=\"/static/js/resultado40.js\" defer></script>" +
                "<script src=\"/static/js/deteccion.js\" defer></script><script src=\"/static" +
                "/js/marcado-manual.js\" defer></script><script src=\"/static/js/analisis.js" +
                "\" defer></script><script src=\"/static/js/recorrido.js\" defer></script><sc" +
                "ript src=\"/static/js/esfuerzo.js\" defer></script><script src=\"/static/js/" +
                "memoria-evaluacion.js\" defer></script><script src=\"/static/js/fotos-guiada" +
                "s.js\" defer></script><script src=\"/static/js/evaluacion.js\" defer></scrip" +
                "t><script src=\"/static/js/accion-evaluacion.js\" defer></script><script src" +
                "=\"/static/js/revision-reglas.js\" defer></script><script src=\"/static/js/r" +
                "evision-evaluacion.js\" defer></script><script src=\"/static/js/fotos-campo." +
                "js\" defer></script><script src=\"/static/js/posturas-campo.js\" defer></scr" +
                "ipt><script src=\"/static/js/galeria-ejemplos.js\" defer></script>" +
                // Paso 44 · RNF-007: avisos de respuesta faltante y comentario directo por parte.
                "<script src=\"/static/js/falta-campo.js\" defer></script><script sr" +
                "c=\"/static/js/conversacion-evaluacion.js\" defer></script>" +
                "<script src=\"/static/js/revision-visual.js\" defer></script>" +
                "<script src=\"/static/js/aviso-salida.js\" defer></script>";
    }

    /**
     * Presenta un análisis guardado, con su resultado, mediciones, fecha y autor. RNF-011.
     */
    public static String guardado(Sesion sesion, co.aplomo.servicio.Analisis.Guardado guardado) {
        var elemento = guardado.ficha();
        String texto =
                PaginasEmpresas.enlace("/evaluaciones/" + elemento.evaluacion(), "← Volver a la evaluación", false) +
                        "<section class=\"card stack\"><span class=\"eyebrow\">" +
                        Html.fecha(elemento.fecha().toLocalDate()) + " · " + elemento.fecha().toLocalTime() +
                        " · Registró " + escapar(elemento.responsable()) + "</span><h2>Foto " + elemento.foto() +
                        " · " + Formularios.etiqueta(elemento.entrada().lado().name()) + "</h2>" +
                        resultado(guardado.calculo()) + "</section>";
        return Html.pagina("Resultado RULA", texto, sesion);
    }

    private static void fila(StringBuilder contenido, String etiqueta, String valor) {
        contenido.append("<tr><td colspan=\"3\">").append(etiqueta).append("</td><td>").append(valor)
                .append("</td></tr>");
    }
}
