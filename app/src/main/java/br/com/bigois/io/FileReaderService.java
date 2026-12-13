package br.com.bigois.io;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class FileReaderService {
	public static String readWithInputStream(String file) throws IOException {
		// getResourceAsStream expects a file inside the resources folder
		try (InputStream inputStream = FileReaderService.class
				.getClassLoader()
				.getResourceAsStream(file)) {
			if (inputStream == null) {
				throw new IOException("File not found in resources folder: " + file);
			}

			byte[] bytes = inputStream.readAllBytes();
			return new String(bytes, StandardCharsets.UTF_8);
		}
	}
}
