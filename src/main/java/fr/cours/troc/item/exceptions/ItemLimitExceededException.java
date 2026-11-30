package fr.cours.troc.item.exceptions;

public class ItemLimitExceededException extends RuntimeException {
    public ItemLimitExceededException(String errorMessage) {
        super(errorMessage);
    }
}
