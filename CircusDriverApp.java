package abc;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CircusDriverApp {
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");
              
                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
			  // Student Code
                    choice = validateInput(scanner);
                    validInput = true;
                    } catch (CustomInputMismatchException e) {
                        // Student Code to print error message 
                    	System.out.println(e.getMessage());
                    }
                }

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("---------------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("---------------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("---------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;                       
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume the leftover newline
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        System.out.println("Programmer name: Laura Jimena Nino Castillo");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
       
                } catch (Exception e) {
		            System.out.println("An unexpected error occurred: " + e.getMessage());
		            e.printStackTrace();
                } 
            
        }

        scanner.close();
    }

    
    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
             // Student Code
        	int choice = scanner.nextInt();
        	scanner.nextLine();
        	return choice;
        } catch (InputMismatchException e) {
            // Student Code
        	scanner.nextLine();
        	// StudentCode
            throw new CustomInputMismatchException("Invalid. Please try again.");
        }
    }
    
    // handleAddAnimal()
    // Student Code
    private static void handleAddAnimal(Circus circus, Scanner scanner) {
    	System.out.println("Choose a type of animal: ");
    	System.out.println("1. Dog");
    	System.out.println("2. Bird");
    	System.out.println("3. Horse");
    	System.out.println("4. Lion");
    	System.out.println("Enter Choice: ");
    	int typeOfAnimal = scanner.nextInt();
    	scanner.nextLine();
    	System.out.println("Enter the animal name: ");
    	String animalName = scanner.nextLine();
    	System.out.println("Enter animal age: ");
    	int animalAge = scanner.nextInt();
    	scanner.nextLine();
    	System.out.println("Enter specie of animal: ");
    	String animalSpecie = scanner.nextLine();
    	System.out.println("Enter animal color: ");
    	String animalColor = scanner.nextLine();
    	//add more 
    	Animal animal = null;
    	switch(typeOfAnimal) {
    	case 1:
    		animal = new Dog(animalName, animalAge, animalSpecie, animalColor);
    		break;
    	case 2:
    		animal = new Bird(animalName, animalAge, animalSpecie, animalColor);
    		break;
    	case 3:
    		animal = new Horse(animalName, animalAge, animalSpecie, animalColor);
    		break;
    	case 4:
    		animal = new Lion(animalName, animalAge, animalSpecie, animalColor);
    		break;
    		default:
    			System.out.println("Invalid.");
    			return;
    	}
    	circus.addAnimal(animal);
    	System.out.println("Animal added. Thanks for using the program!");
        System.out.println("Programmer name: Laura Jimena Nino Castillo");
    	return;
    }
	
    // handleAddPerson()
    // Student Code
    private static void handleAddPerson(Circus circus, Scanner scanner) {
    	System.out.println("Choose a professional: ");
    	System.out.println("1. Acrobatic");
    	System.out.println("2. Clerk");
    	System.out.println("Enter Choice: ");
    	int typeOfProfession = scanner.nextInt();
    	scanner.nextLine();
    	System.out.println("Enter person name: ");
    	String personName = scanner.nextLine();
    	System.out.println("Enter person age: ");
    	int personAge = scanner.nextInt();
    	scanner.nextLine();
    	System.out.println("Enter years worked at the circus: ");
    	int yearsOfWork = scanner.nextInt();
    	scanner.nextLine();
    	System.out.println("Enter professional job: ");
    	String personJob = scanner.nextLine();
    	//add more 
    	Person person = null;
    	switch(typeOfProfession) {
    	case 1:
    		person = new Acrobatic(personName, personAge, yearsOfWork, personJob);
    		break;
    	case 2:
    		person = new Clerk(personName, personAge, yearsOfWork, personJob);
    		break;
    		default:
    			System.out.println("Invalid.");
    			return;
    	}
    	circus.addPerson(person);
    	System.out.println("Person added. Thanks for using the program!");
    	
    	return;
    }
	
    // handleAddBuilding()
    // Student Code
    private static void handleAddBuilding(Circus circus, Scanner scanner) {
    	System.out.println("Choose a type of building: ");
    	System.out.println("1. Arena");
    	System.out.println("2. TicketingOffice");
    	System.out.println("Enter Choice: ");
    	int buildingType = scanner.nextInt();
    	scanner.nextLine();
    	System.out.println("Enter building color: ");
    	String buildingColor = scanner.nextLine();
    	System.out.println("Enter building length: ");
    	double length = scanner.nextDouble();
    	scanner.nextLine();
    	System.out.println("Enter building width: ");
    	double width = scanner.nextDouble();
    	scanner.nextLine();
    	//add more 
    	Building building = null;
    	switch(buildingType) {
    	case 1:
    		building = new Arena(buildingColor, length, width);
    		break;
    	case 2:
    		building = new TicketingOffice(buildingColor, length, width);
    		break;
    		default:
    			System.out.println("Invalid.");
    			return;
    	}
    	circus.addBuilding(building);
    	System.out.println("Building added. Thanks for using the program!");
    	return;
    }


    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        System.out.print("\nEnter ticket base price: ");
        basePrice = scanner.nextDouble();
        scanner.nextLine();

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            System.out.print("\nEnter your choice: ");
            int dayChoice = scanner.nextInt();
            scanner.nextLine();

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            System.out.print("\nEnter your choice: ");
            int customerType = scanner.nextInt();
            scanner.nextLine();

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            System.out.print("\nEnter your choice: ");
            int seatLocation = scanner.nextInt();
            scanner.nextLine();

            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

            System.out.print("Enter number of tickets: ");
            int numberOfTickets = scanner.nextInt();
            scanner.nextLine();

            // Calculate discounts and total price for this batch of tickets
            // Student Code
            double totalDiscount = dayDiscount + customerDiscount + seatDiscount;
            double finalTotal = basePrice * seatMultiplier *(1-totalDiscount) * numberOfTickets;
            // Add to total amount
            // Student Code
            totalAmount += finalTotal;
            
            // Append details of this batch to the ticket details
            // Student Code
            ticketDetails.append(numberOfTickets + "\n" + customerTypeName + "\n" + finalTotal + "\n" + selectedDay + " ");
            // Append details of this batch to the ticket details
            // Student Code           

            // Ask user to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
        System.out.println("Programmer name: Laura Jimena Nino Castillo");
    }


   
}
