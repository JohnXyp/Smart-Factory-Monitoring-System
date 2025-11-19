package main.java.com.sfms;

import main.java.com.sfms.domain.Machine;
import main.java.com.sfms.service.MachineService;

import java.time.LocalDate;
import java.util.List;

public class TestMachines {

    public static void main(String[] args) {
        MachineService service = new MachineService();

        try {
            /*
            Machine newM = new Machine(
                    "M-003",
                    "Third CNC",
                    "Line C",
                    "online",
                    LocalDate.now(),
                    "Mazak",
                    "M300"
            );
            int newId = service.createMachine(newM);
            System.out.println("Created machine with id = " + newId);
            */

            List<Machine> machines = service.getAllMachines();
            System.out.println("Machines in DB (before update):");
            for (Machine m : machines) {
                System.out.println(m);
            }

            if (!machines.isEmpty()) {
                Machine first = machines.get(0);
                System.out.println("\nUpdating first machine status to 'maintenance'...");

                Machine updated = new Machine(
                        first.getId(),
                        first.getCode(),
                        first.getName(),
                        first.getLine(),
                        "maintenance",
                        first.getInstalledAt(),
                        first.getManufacturer(),
                        first.getModel()
                );

                service.updateMachine(updated);
            }

            machines = service.getAllMachines();
            System.out.println("\nMachines in DB (after update):");
            for (Machine m : machines) {
                System.out.println(m);
            }

            /*
            if (!machines.isEmpty()) {
                Machine last = machines.get(machines.size() - 1);
                System.out.println("\nDeleting machine with id = " + last.getId());
                service.deleteMachine(last.getId());
            }

            machines = service.getAllMachines();
            System.out.println("\nMachines in DB (after delete):");
            for (Machine m : machines) {
                System.out.println(m);
            }
            */

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}