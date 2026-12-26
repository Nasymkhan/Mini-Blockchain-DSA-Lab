import java.util.ArrayList;
import java.util.List;
public class Blockchain {
 private final List<Block> chain;
 private final int difficulty;
 public Blockchain(int difficulty) {
  this.chain=new ArrayList<>(); this.difficulty=difficulty;
  Block genesis=new Block(0,"Genesis Block - chain created","0");
  genesis.mineBlock(difficulty); chain.add(genesis);
 }
 public Block addBlock(String data) {
  Block previous=chain.get(chain.size()-1);
  Block next=new Block(chain.size(),data,previous.getHash());
  next.mineBlock(difficulty); chain.add(next); return next;
 }
 public boolean isChainValid() {
  String target="0".repeat(difficulty);
  for(int i=0;i<chain.size();i++) {
   Block current=chain.get(i);
   if(!current.getHash().equals(current.calculateHash())) return false;
   if(!current.getHash().startsWith(target)) return false;
   if(i==0) { if(!current.getPreviousHash().equals("0")) return false; }
   else if(!current.getPreviousHash().equals(chain.get(i-1).getHash())) return false;
  }
  return true;
 }
 public void displayChain() {
  System.out.println("\n============== BLOCKCHAIN ===================");
  for(Block block:chain) {
   System.out.println("\nBlock #"+block.getIndex());
   System.out.println("Timestamp    : "+block.getTimestamp());
   System.out.println("Data         : "+block.getData());
   System.out.println("Previous Hash: "+block.getPreviousHash());
   System.out.println("Hash         : "+block.getHash());
   System.out.println("Nonce        : "+block.getNonce());
  }
  System.out.println("\nTotal blocks : "+chain.size());
  System.out.println("Chain status : "+(isChainValid()?"VALID":"INVALID"));
 }
 public void demonstrateTampering() {
  Block target=chain.get(1); String original=target.getData();
  target.changeDataForTest(original+" [TAMPERED]");
  System.out.println("\nTampering demonstration:");
  System.out.println("Changed data in Block #1 without recalculating its hash.");
  System.out.println("Validation result: "+(isChainValid()?"VALID":"INVALID"));
  target.changeDataForTest(original);
  System.out.println("Original data restored. Validation result: "+(isChainValid()?"VALID":"INVALID"));
 }
 public int size(){return chain.size();}
}