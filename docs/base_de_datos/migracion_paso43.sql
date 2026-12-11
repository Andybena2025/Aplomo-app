SET @ddl = IF(EXISTS(SELECT 1 FROM information_schema.columns
 WHERE table_schema=DATABASE() AND table_name='evaluacion' AND column_name='notas_preguntas'),
 'SELECT 1', 'ALTER TABLE evaluacion ADD COLUMN notas_preguntas TEXT NULL COMMENT ''Notas libres del evaluador por pregunta (RNF-007).''');
PREPARE paso43 FROM @ddl;
EXECUTE paso43;
DEALLOCATE PREPARE paso43;
