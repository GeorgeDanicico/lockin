package io.github.georgedanicico.lockin.review.boundary;

import java.util.Set;

import io.github.georgedanicico.lockin.cli.boundary.Command;
import io.github.georgedanicico.lockin.cli.boundary.Input;
import io.github.georgedanicico.lockin.review.control.ReviewRepository;
import io.github.georgedanicico.lockin.review.entity.AreaScore;
import io.github.georgedanicico.lockin.review.entity.Review;

import org.springframework.aot.hint.annotation.RegisterReflectionForBinding;
import org.springframework.boot.ApplicationArguments;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;

/**
 * {@code lockin review save [--json='…']}: reads a review of a completed week from {@code --json}
 * or stdin, validates it and saves it, replacing the week's earlier review. Prints the saved review.
 */
@Component
@RegisterReflectionForBinding({ Review.class, AreaScore.class })
class ReviewSave implements Command {

	private final Input input;

	private final ReviewRepository reviews;

	ReviewSave(Input input, ReviewRepository reviews) {
		this.input = input;
		this.reviews = reviews;
	}

	@Override
	public String name() {
		return "review save";
	}

	@Override
	public Set<String> options() {
		return Set.of(Input.OPTION);
	}

	@Override
	public Review run(ApplicationArguments args) {
		return reviews.save(input.read(args, new TypeReference<Review>() {
		}));
	}

}
