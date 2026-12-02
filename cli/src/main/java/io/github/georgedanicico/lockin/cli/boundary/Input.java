package io.github.georgedanicico.lockin.cli.boundary;

import org.springframework.boot.ApplicationArguments;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

/**
 * Reads a command's JSON input from {@code --json='…'}, or else from stdin:
 * {@code lockin areas save --json='[…]'} or {@code echo '[…]' | lockin areas save}.
 * The option is for callers that may run only one plain {@code lockin} command, such as the
 * unattended weekly review, whose permissions deny here-documents and pipes.
 */
@Component
public class Input {

	private final JsonMapper json;

	Input(JsonMapper json) {
		this.json = json;
	}

	public <T> T read(ApplicationArguments args, TypeReference<T> type) {
		var option = Command.option(args, "json");
		if (option.isPresent()) {
			return json.readValue(option.get(), type);
		}
		var console = System.console();
		if (console != null && console.isTerminal()) {
			throw new IllegalArgumentException("pass the JSON input with --json='…' or pipe it into stdin");
		}
		return json.readValue(System.in, type);
	}

}
