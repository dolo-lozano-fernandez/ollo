package com.ollo.api.controller;

import com.ollo.api.dto.LatestReadingResponseDto;
import com.ollo.api.dto.ReadingPointResponseDto;
import com.ollo.api.dto.ReadingRequestDto;
import com.ollo.api.exception.ResourceNotFoundException;
import com.ollo.api.service.LatestReadingServiceImpl;
import com.ollo.api.service.ReadingServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;


/**
 * Controlador REST de las variables de proceso.
 *
 * Expone los endpoints bajo {@code /api/readings} para dos propósitos:
 * recibir las lecturas publicadas por los dispositivos (o por los
 * clientes de prueba) e inyectarlas en el histórico, y consultar el
 * último valor de cada sensor activo para pintarlo en el panel.
 */


@RestController
@RequestMapping("/api/readings")
public class ReadingController {
    private final ReadingServiceImpl readingService;
    private final LatestReadingServiceImpl latestReadingService;

    public ReadingController(ReadingServiceImpl readingService, LatestReadingServiceImpl latestReadingService) {
        this.readingService = readingService;
        this.latestReadingService = latestReadingService;
    }

        /**
     * Recibe una lectura de telemetría enviada por un dispositivo o un
     * cliente de prueba y la guarda en el histórico. Si incluye una
     * lectura de FT-101 válida, también calcula y guarda RT-101. Tras
     * guardar cada lectura, se evalúa si genera o cierra una alarma.
     *
     * @param dto cuerpo de la petición: código del dispositivo, momento
     *            de la medida y lista de lecturas por sensor.
     * @return HTTP 201 sin cuerpo si la ingesta se completó correctamente.
     * @throws ResourceNotFoundException si el dispositivo o alguno de los
     *         sensores no existen.
     */

    @PostMapping
    public ResponseEntity<Void> ingest(@Valid @RequestBody ReadingRequestDto dto) {
        readingService.ingest(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


        /**
     * Devuelve el último valor de cada sensor activo. Lo usa el panel de
     * inicio del frontend, que consulta este endpoint cada segundo.
     *
     * @return HTTP 200 con la lista de los últimos valores de cada sensor
     *         activo, con tag, nombre, tipo, unidad, valor, calidad y
     *         momento de medida.
     */
    @GetMapping("/latest")
    public ResponseEntity<List<LatestReadingResponseDto>> getLatestReadings() {
        List<LatestReadingResponseDto> response = latestReadingService.findLatest();
        return ResponseEntity.ok(response);
    }

    /**
     * Devuelve el histórico de lecturas de un sensor en un intervalo de tiempo.
     *
     * @param tag  identificador del sensor (tag ISA 5.1, p. ej. {@code TT-101}).
     * @param from instante inicial del intervalo (inclusive).
     * @param to   instante final del intervalo (inclusive).
     * @return lista de puntos (valor, calidad e instante) del sensor, ordenados del más antiguo al más reciente.
     * @throws com.ollo.api.exception.InvalidRequestException si {@code from} no es anterior a {@code to} o el intervalo supera las 8 horas.
     * @throws ResourceNotFoundException si no existe ningún sensor con ese tag.
     */
    @GetMapping()
    List<ReadingPointResponseDto> findHistory(@RequestParam String tag,@RequestParam Instant from,@RequestParam Instant to){
       return readingService.findHistory(tag,from,to);
    }
}
