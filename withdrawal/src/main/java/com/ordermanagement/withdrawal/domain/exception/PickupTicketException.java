package com.ordermanagement.withdrawal.domain.exception;

public class PickupTicketException extends RuntimeException {

    private PickupTicketException(String message) {
        super(message);
    }

    public static PickupTicketException alreadyUsedWithTicketId(long ticketId) {
        return new PickupTicketException("Pickup ticket " + ticketId + " has already been used");
    }

    public static PickupTicketException notFoundWithTicketId(long ticketId) {
        return new PickupTicketException("Pickup ticket " + ticketId + " not found");
    }

    public static PickupTicketException notFoundWithOrderId(Long orderId) {
        return new PickupTicketException("Pickup ticket for order " + orderId + " not found");
    }

    public static PickupTicketException notFoundWithBarcode(String barcode) {
        return new PickupTicketException("Pickup ticket with barcode " + barcode + " not found");
    }

    public static PickupTicketException alreadyExistsWithBarcode(String barcode) {
        return new PickupTicketException("Pickup ticket with barcode " + barcode + " already exists");
    }




}
