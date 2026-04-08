package com.pao.laboratory07.exercise1;

import com.pao.laboratory07.exercise1.exceptions.CannotCancelFinalOrderException;
import com.pao.laboratory07.exercise1.exceptions.CannotRevertInitialOrderStateException;
import com.pao.laboratory07.exercise1.exceptions.OrderIsAlreadyFinalException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        OrderState initialState = OrderState.valueOf(scanner.next());
        Order order = new Order(initialState);

        System.out.println("Initial order state: " + initialState);

        while (true) {
            String input = scanner.next();

            if (input.equals("QUIT")) {
                System.out.println("User quit the program.");
                return;
            }

            OrderCommand command = OrderCommand.valueOf(input.toUpperCase());

            switch (command) {
                case NEXT -> {
                    try {
                        order.nextState();
                    } catch (OrderIsAlreadyFinalException e) {
                        System.out.println("Order is already in a final state.");
                    }
                }

                case CANCEL -> {
                    try {
                        order.cancel();
                    } catch (CannotCancelFinalOrderException e) {
                        System.out.println("Cannot cancel a final state order.");
                    }
                }

                case UNDO -> {
                    try {
                        order.undoState();
                    } catch (CannotRevertInitialOrderStateException e) {
                        System.out.println("Cannot undo the initial order state.");
                    }
                }

                default -> {}
            }
        }
    }
}