package br.com.bigois.io.write.filewriter;

import br.com.bigois.MainAppRunner;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FileWriterAppTest {
	@TempDir
	Path tempDir;

	@Test
	void shouldRunMainWhenFileAlreadyExists() throws Exception {
		Path output = tempDir.resolve("output");
		Files.createDirectories(output);
		Files.writeString(output.resolve("matrix.json"), "{}", StandardCharsets.UTF_8);

		int exitCode = MainAppRunner.runInNewProcess(FileWriterApp.class, "", tempDir);

		assertEquals(0, exitCode);
	}
}
