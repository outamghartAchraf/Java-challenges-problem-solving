
void main() {
    Scanner input = new Scanner(System.in);
    int x = 0;
    int y = 0;


    System.out.print("Entrez les commandes(UP,DOWN,LEFT,RIGHT):");
    String commandsLine = input.nextLine();
    String[] commands = commandsLine.split(",");

    for(String command : commands) {
        command = command.trim().toUpperCase();

        switch (command) {
            case "UP":
                y += 1;
                break;
            case "DOWN":
                y -= 1;
                break;
            case "LEFT":
                x -= 1;
                break;
            case "RIGHT":
                x += 1;
                break;
            default:
                System.out.println("Commande not valid: " + command);
        }
    }

    System.out.println("Position finale : (" + x + ", " + y + ")");
    if (x == 0 && y == 0) {
        System.out.println("Le robot est revenu au point de départ (0,0) ");
    }


}



