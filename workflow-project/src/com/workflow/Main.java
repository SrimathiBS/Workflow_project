package com.workflow;

import com.workflow.model.Request;
import com.workflow.service.ApprovalService;
import com.workflow.service.AutoApprovalService;
import com.workflow.service.ConsoleNotificationService;
import com.workflow.service.WorkflowService;

import java.util.List;
import java.util.Scanner;

/** Console entry point. */
public class Main {

    public static void main(String[] args) {
        ApprovalService approvalService = new AutoApprovalService();
        // swap the line above to `new ManagerApprovalService()` to see
        // the decision logic change without touching WorkflowService

        WorkflowService workflowService = new WorkflowService(approvalService);
        workflowService.addNotificationService(new ConsoleNotificationService());

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Workflow Automation Engine ===");
            System.out.println("1. Submit new request");
            System.out.println("2. Process pending requests");
            System.out.println("3. View all requests");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Employee name: ");
                    String name = scanner.nextLine();
                    System.out.print("Amount: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    System.out.print("Type (EXPENSE/LEAVE): ");
                    String type = scanner.nextLine();
                    Request r = workflowService.submitRequest(name, amount, type);
                    System.out.println("Created: " + r);
                    break;

                case "2":
                    List<Request> pending = workflowService.getPendingRequests();
                    if (pending.isEmpty()) {
                        System.out.println("No pending requests.");
                    }
                    for (Request req : pending) {
                        workflowService.processRequest(req);
                    }
                    break;

                case "3":
                    List<Request> all = workflowService.getAllRequests();
                    if (all.isEmpty()) {
                        System.out.println("No requests yet.");
                    }
                    for (Request req : all) {
                        System.out.println(req);
                    }
                    break;

                case "4":
                    running = false;
                    System.out.println("Thankyou.");
                    break;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }

        scanner.close();
    }
}
