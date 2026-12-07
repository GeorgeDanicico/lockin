package io.github.georgedanicico.lockin.cli.boundary;

import java.util.Optional;
import java.util.Set;

import org.springframework.boot.ApplicationArguments;

/**
 * One CLI command. It gets the arguments after its name, with options written {@code --name=value}
 * and flags {@code --name}. Its result is printed to stdout as JSON.
 */
public interface Command {

	String name();

	/**
	 * The options and flags this command takes, without {@code --}. The command line refuses any
	 * other, so a mistyped or made-up option is an error instead of being ignored.
	 */
	default Set<String> options() {
		return Set.of();
	}

	Object run(ApplicationArguments args);

	/** The value of {@code --name=value}, or empty when the option isn't given. */
	static Optional<String> option(ApplicationArguments args, String name) {
		var values = args.getOptionValues(name);
		if (values == null) {
			return Optional.empty();
		}
		if (values.isEmpty() || values.getFirst().isEmpty()) {
			throw new IllegalArgumentException("--" + name + " needs a value: --" + name + "=…");
		}
		if (values.size() > 1) {
			throw new IllegalArgumentException("--" + name + " may be given only once");
		}
		return Optional.of(values.getFirst());
	}

}
