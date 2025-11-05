
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float tarif1 = 0.8f;
        float tarif2 = 1.2f;
        float tarif3 = 1.5f;
        float montant = 0;

        System.out.println("=====================================");
        System.out.println(" Système de Facturation Électrique ");
        System.out.println("=====================================");


        System.out.print("Enter Consommation: ");
        float Consommation = input.nextFloat();

        if(Consommation <= 100){
            montant = Consommation * tarif1;
        }else if(Consommation <= 300){
            montant = (100 * tarif1) + (Consommation - 100) * tarif2;
        }else if(Consommation > 300){
            montant = (100 * tarif1) + (200 * tarif2) + (Consommation - 300) * tarif3;
        }

        float taxe = montant * 0.10f;
        float total = montant + taxe;

        System.out.println("Facture avant taxe: " + montant);
        System.out.println("Taxe (10%): " + taxe);
        System.out.println("Facture totale: " + total);


    }
