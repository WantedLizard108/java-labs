
package edu.course.lab05;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SampleFileLoader {

    public LoadResult load(Path path) {

        List<String> lines = new ArrayList<>();

        // Читаем файл построчно в кодировке UTF-8
        try (BufferedReader reader = Files.newBufferedReader(
                path,
                StandardCharsets.UTF_8
        )) {
            String line;

            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }

        } catch (IOException e) {
            throw new DataLoadingException(
                    "Cannot read file: " + path,
                    e
            );
        }

        // Проверяем, что файл не пустой
        if (lines.isEmpty()) {
            throw new DataLoadingException(
                    "File is empty: " + path,
                    null
            );
        }

        // Проверяем заголовок
        String expectedHeader = "id;label;source;featureCount;status";

        if (!lines.get(0).equals(expectedHeader)) {
            throw new DataLoadingException(
                    "Invalid file header: " + path,
                    null
            );
        }

        List<SampleRecord> records = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        // Обрабатываем записи, начиная со второй строки
        for (int i = 1; i < lines.size(); i++) {

            String line = lines.get(i);

            if (line.trim().isEmpty()) {
                continue;
            }

            // Разделяем строку на поля
            String[] parts = line.split(";", -1);

            // Убираем пробелы по краям каждого поля
            for (int j = 0; j < parts.length; j++) {
                parts[j] = parts[j].trim();
            }

            // Проверяем количество полей
            if (parts.length != 5) {
                errors.add(new ValidationError(
                        i + 1,
                        "line",
                        "Expected 5 fields, but got " + parts.length
                ));
                continue;
            }

            // Проверяем пустые поля
            boolean hasEmptyField = false;

            for (String part : parts) {
                if (part.isEmpty()) {
                    hasEmptyField = true;
                    break;
                }
            }

            if (hasEmptyField) {
                errors.add(new ValidationError(
                        i + 1,
                        "fields",
                        "Fields must not be empty"
                ));
                continue;
            }

            // Преобразуем featureCount в целое число
            int featureCount;

            try {
                featureCount = Integer.parseInt(parts[3]);
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(
                        i + 1,
                        "featureCount",
                        "Feature count must be an integer"
                ));
                continue;
            }

            // Проверяем, что количество признаков больше нуля
            if (featureCount <= 0) {
                errors.add(new ValidationError(
                        i + 1,
                        "featureCount",
                        "Feature count must be greater than zero"
                ));
                continue;
            }

            // Преобразуем текстовый статус в SampleStatus
            SampleStatus status;

            try {
                status = SampleStatus.valueOf(parts[4]);
            } catch (IllegalArgumentException e) {
                errors.add(new ValidationError(
                        i + 1,
                        "status",
                        "Unknown status: " + parts[4]
                ));
                continue;
            }

            // Создаём корректную запись
            SampleRecord record = new SampleRecord(
                    parts[0],
                    parts[1],
                    parts[2],
                    featureCount,
                    status
            );

            records.add(record);
        }

        // Возвращаем результат загрузки
        return new LoadResult(records, errors);
    }
}
