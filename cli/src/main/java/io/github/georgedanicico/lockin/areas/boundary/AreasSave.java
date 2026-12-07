package io.github.georgedanicico.lockin.areas.boundary;

import java.util.List;
import java.util.Set;

import io.github.georgedanicico.lockin.areas.control.AreaRepository;
import io.github.georgedanicico.lockin.areas.entity.Area;
import io.github.georgedanicico.lockin.cli.boundary.Command;
import io.github.georgedanicico.lockin.cli.boundary.Input;

import org.springframework.aot.hint.annotation.RegisterReflectionForBinding;
import org.springframework.boot.ApplicationArguments;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;

/**
 * {@code lockin areas save}: reads an array of one or more areas from {@code --json} or stdin and
 * creates or updates each one by slug. Prints the saved areas.
 */
@Component
@RegisterReflectionForBinding(Area.class)
class AreasSave implements Command {

	private final Input input;

	private final AreaRepository areas;

	AreasSave(Input input, AreaRepository areas) {
		this.input = input;
		this.areas = areas;
	}

	@Override
	public String name() {
		return "areas save";
	}

	@Override
	public Set<String> options() {
		return Set.of(Input.OPTION);
	}

	@Override
	public List<Area> run(ApplicationArguments args) {
		var saved = input.read(args, new TypeReference<List<Area>>() {
		});
		areas.save(saved);
		return saved;
	}

}
