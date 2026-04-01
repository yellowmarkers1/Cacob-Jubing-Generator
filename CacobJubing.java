import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        
        System.out.println("If the person's name is just one word, include a period or comma as the delimiter. If the person's name is just two words, use a space as the delimiter\n");
        
        String[] norms;
        String[] spoons;
        String delimiter = "";
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter person's name: ");
        String normtemp = sc.nextLine();
        System.out.print("Enter spoonerism: ");
        String spoontemp = sc.nextLine();
        if (normtemp.contains(".") || normtemp.contains(",")) {
            norms = normtemp.split("[,\\.]");
            spoons = spoontemp.split("[,\\.]");
        }
        else{
            System.out.print("Enter delimiter (press enter for single space): ");
            delimiter = sc.nextLine();
            if (delimiter == ""){
                delimiter = " ";
            }
            else{
                System.out.print("Include whitespace at either side of the delimiter? (y/n): ");
                String whitesp = sc.nextLine();
                
                if (whitesp.equals("yes") || whitesp.equals("y")){
                    delimiter = " ".concat(delimiter).concat(" ");
                }
            }
            norms = normtemp.split(delimiter);
            spoons = spoontemp.split(delimiter);
        }
        
        String[] alls = { norms[0], spoons[0], spoons[1], norms[1] };
        
        for (int i = 0; i < 4; i++){
            for (int j = 3; j >= 0; j--){
                System.out.print(alls[i].concat(delimiter).concat(alls[j]));
                if (!(i == 3 && j == 0)){
                    System.out.print(", ");
                }
            }
        }
    }
}
