
void main() {

    Scanner input = new Scanner(System.in);
    System.out.print("Entre nombre etudiants (N) : ");
    int N = input.nextInt();

    System.out.print("Entre nombre bancs (M) : ");
    int M = input.nextInt();

    int capaciteT  = M * 2;

    if(N > capaciteT ){
        System.out.println("palace not found");
    }

    int etudiant = 1;

    for (int i = 1; i <= M; i++) {
        System.out.print("Banc " + i + " : ");

        // first student
        if (etudiant <= N) {
            System.out.print("Étudiant " + etudiant);
            etudiant++;
        }

        // second student
        if (etudiant <= N) {
            System.out.print(", Étudiant " + etudiant);
            etudiant++;
        }
        System.out.println();
    }

    if (etudiant <= N) {
        for (int j = etudiant; j <= N; j++) {
            System.out.println("Étudiant " + j + " ne trouve pas de place.");
        }
    }




}

