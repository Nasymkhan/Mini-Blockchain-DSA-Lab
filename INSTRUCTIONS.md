# Project Instructions — Mini Blockchain

## Requirements
- JDK 17 or newer
- Windows, macOS, or Linux
- Any Java IDE or terminal

## Project Structure
- src/Main.java — menu and application entry point
- src/Block.java — block data and mining logic
- src/Blockchain.java — chain management and validation
- src/HashUtil.java — SHA-256 utility
- screenshots/ — program output evidence

## Data Structures and Algorithms
- ArrayList stores blocks in insertion order and provides indexed access.
- Each block stores the previous block's hash to link the chain.
- SHA-256 generates a fixed-length 256-bit hash for block content.
- Proof of Work increments a nonce until the hash begins with three zeroes.
- Validation checks each hash, mining condition, genesis link, and previous-hash connection.

## Complexity
Let n be the number of blocks and m the number of nonce attempts.
- Adding a block: O(m) hash attempts; each hash is O(k), where k is input length.
- Displaying the chain: O(n).
- Validating the chain: O(n) hash calculations.
- Accessing a block by ArrayList index: O(1).

## Run the Project
Windows PowerShell:
    javac -d out src\*.java
    java -cp out Main

macOS / Linux:
    mkdir -p out
    javac -d out src/*.java
    java -cp out Main

## Test Plan
1. Start the program and choose option 2 to view the genesis block.
2. Choose option 1 and add a transaction such as Alice pays Bob 10 coins.
3. Choose option 3; the chain should be valid.
4. Choose option 4; tampering should make validation fail, then restoring the data should make it valid.
5. Choose option 5 to exit.

## Important Note
This is an educational mini blockchain, not a production cryptocurrency. It does not implement peer-to-peer networking, digital signatures, wallets, or distributed consensus.
