package com.inventory.inventory.exceptions;

public class DuplicateRecordException extends RuntimeException{

   public DuplicateRecordException(String message){
        super(message);
    }
}
