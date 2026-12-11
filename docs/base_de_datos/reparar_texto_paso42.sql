SET NAMES utf8mb4;
START TRANSACTION;
CREATE TEMPORARY TABLE reparacion42 AS
SELECT id_regla, segmento, puntaje_minimo, condicion,
 CONVERT(CAST(CONVERT(texto_sugerido USING latin1) AS BINARY) USING utf8mb4) AS limpio
FROM regla_sugerencia WHERE REGEXP_LIKE(texto_sugerido,'[ÃÂ]','c');
CREATE TEMPORARY TABLE destinos42 AS
SELECT r.id_regla, COALESCE(MIN(IF(BINARY c.texto_sugerido=BINARY r.limpio,c.id_regla,NULL)),
 IF(COUNT(c.id_regla)=1,MIN(c.id_regla),NULL),MIN(r.id_regla) OVER
 (PARTITION BY r.segmento,r.puntaje_minimo,r.condicion,BINARY r.limpio)) AS destino
FROM reparacion42 r LEFT JOIN regla_sugerencia c
 ON c.segmento=r.segmento AND c.puntaje_minimo=r.puntaje_minimo AND c.condicion=r.condicion
 AND NOT REGEXP_LIKE(c.texto_sugerido,'[ÃÂ]','c')
GROUP BY r.id_regla,r.segmento,r.puntaje_minimo,r.condicion,r.limpio;
UPDATE sugerencia s JOIN destinos42 d ON s.id_regla=d.id_regla SET s.id_regla=d.destino;
UPDATE regla_sugerencia c JOIN reparacion42 r USING(id_regla) JOIN destinos42 d USING(id_regla)
 SET c.texto_sugerido=r.limpio,c.condicion=IF(d.destino=c.id_regla,c.condicion,'DUPLICADO_PASO42');
UPDATE sugerencia SET descripcion=CONVERT(CAST(CONVERT(descripcion USING latin1) AS BINARY) USING utf8mb4)
 WHERE REGEXP_LIKE(descripcion,'[ÃÂ]','c');
SELECT (SELECT COUNT(*) FROM reparacion42) AS reglas_reparadas,
 (SELECT COUNT(*) FROM destinos42 WHERE id_regla<>destino) AS duplicadas, ROW_COUNT() AS sugerencias_reparadas;
COMMIT;
DROP TEMPORARY TABLE destinos42,reparacion42;
