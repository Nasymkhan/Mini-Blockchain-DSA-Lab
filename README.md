# Mini Blockchain — DSA Lab Project

**Course:** Data Structures and Algorithms (Lab)  
**Department:** Faculty of Computing, Shifa Tameer-e-Millat University  
**Instructor:** Mr. Hammad Abbasi  
**Student:** Naseem Khan and Musa 
**Roll No:** BSSE-25s-0102 - BSSE-25s-0101

## Project Overview
A console-based Java mini blockchain demonstrating how blocks are linked using cryptographic hashes. Each block stores data, a timestamp, its SHA-256 hash, and the previous block's hash.

## Objectives
- Understand dynamic lists and linked block records.
- Implement SHA-256 hashing in Java.
- Demonstrate Proof-of-Work mining using a nonce.
- Detect changes made to stored block data.
- Validate the integrity of the complete chain.

## Features
- Create a genesis block automatically.
- Add and mine new blocks.
- Display all block details.
- Validate hashes and previous-block links.
- Demonstrate tampering detection and restoration.

## Technologies
Java 17+, SHA-256, ArrayList, and any Java IDE.

## How to Run
    javac -d out src\*.java
    java -cp out Main

See INSTRUCTIONS.md for detailed setup, implementation, complexity, and test steps.

## Output Screenshots
### Main menu
![Main Menu](screenshots/main-menu.png)

### Mined blocks and hashes
![Blockchain Output](screenshots/blockchain-output.png)

### Tampering detection
![Tampering Validation](screenshots/tampering-validation.png)

## Author
**Naseem Khan**  
BS Software Engineering — STMU  
Roll No: [Enter your roll number]

## Submission Report
See [SUBMISSION_REPORT.pdf](SUBMISSION_REPORT.pdf) for the formatted project report and execution evidence.
