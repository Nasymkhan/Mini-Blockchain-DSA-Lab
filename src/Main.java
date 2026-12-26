import java.util.Scanner;
public class Main {
 private static final Scanner INPUT = new Scanner(System.in);
 public static void main(String[] args) {
  Blockchain chain = new Blockchain(3);
  System.out.println("==============================================");
  System.out.println("          MINI BLOCKCHAIN - DSA LAB");
  System.out.println("==============================================");
  System.out.println("SHA-256 hashing | Proof-of-Work | Chain validation");
  boolean running=true;
  while(running) {
   System.out.println("\n--------------- MAIN MENU -------------------");
   System.out.println("1. Add a new block (mine transaction)");
   System.out.println("2. Display the blockchain");
   System.out.println("3. Validate the blockchain");
   System.out.println("4. Demonstrate tampering detection");
   System.out.println("5. Exit");
   System.out.print("Choose an option: ");
   String choice=INPUT.nextLine().trim();
   switch(choice) {
    case "1":
     System.out.print("Enter transaction/data: ");
     String data=INPUT.nextLine().trim();
     if(data.isEmpty()) System.out.println("Data cannot be empty.");
     else {
      Block block=chain.addBlock(data);
      System.out.println("\nBlock mined successfully!");
      System.out.println("Index : "+block.getIndex());
      System.out.println("Nonce : "+block.getNonce());
      System.out.println("Hash  : "+block.getHash());
     }
     break;
    case "2": chain.displayChain(); break;
    case "3": System.out.println(chain.isChainValid()?"RESULT: Blockchain is VALID.":"RESULT: Blockchain is INVALID."); break;
    case "4": if(chain.size()<2) System.out.println("Add at least one block first."); else chain.demonstrateTampering(); break;
    case "5": running=false; System.out.println("Thank you for using Mini Blockchain."); break;
    default: System.out.println("Invalid choice. Select 1 to 5.");
   }
  }
  INPUT.close();
 }
}