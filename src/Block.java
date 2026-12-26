import java.time.Instant;
public class Block {
 private final int index;
 private final String timestamp;
 private String data;
 private final String previousHash;
 private String hash;
 private int nonce;
 public Block(int index,String data,String previousHash) {
  this.index=index; this.timestamp=Instant.now().toString(); this.data=data;
  this.previousHash=previousHash; this.nonce=0; this.hash=calculateHash();
 }
 public String calculateHash() {
  String input=index+timestamp+data+previousHash+nonce;
  return HashUtil.sha256(input);
 }
 public void mineBlock(int difficulty) {
  String target="0".repeat(difficulty);
  while(!hash.startsWith(target)) { nonce++; hash=calculateHash(); }
 }
 public int getIndex(){return index;}
 public String getTimestamp(){return timestamp;}
 public String getData(){return data;}
 public String getPreviousHash(){return previousHash;}
 public String getHash(){return hash;}
 public int getNonce(){return nonce;}
 public void changeDataForTest(String newData){this.data=newData;}
}