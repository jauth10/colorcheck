package colorcheck.contrast;

public record ContrastResult(
        double ratio,
        boolean aaNormal,
        boolean aaLarge,
        boolean aaaNormal,
        boolean aaaLarge) {
}
