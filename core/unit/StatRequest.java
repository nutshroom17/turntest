package unit;

public record StatRequest(
        StatOperationType type,
        int amount
    ) {}