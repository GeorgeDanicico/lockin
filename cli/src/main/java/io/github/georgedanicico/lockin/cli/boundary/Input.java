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
 * A command that reads input lists {@link #OPTION} in its {@link Command#options()}.
 */
@Component
public class Input {

	/** The option that carries the JSON input: {@code --json='…'}. */
	public static final String OPTION = "json";

	private final JsonMapper json;

	Input(JsonMapper json) {
		this.json = json;
	}

	public <T> T read(ApplicationArguments args, TypeReference<T> type) {
		var given = Command.option(args, OPTION);
		if (given.isPresent()) {
			return json.readValue(given.get(), type);
		}
		var console = System.console();
		if (console != null && console.isTerminal()) {
			throw new IllegalArgumentException("pass the JSON input with --json='…' or pipe it into stdin");
		}
		return json.readValue(System.in, type);
	}

}
