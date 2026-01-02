# Smart Earthquake Emergency Bag Assistant

A Java application that helps you prepare an emergency bag for earthquakes.

## How to Run

**Compile:**
```bash
javac -d bin src/**/*.java
```

**Run:**
```bash
java -cp bin src.Main
```

## What It Does

- Creates a personalized emergency bag for your family
- Loads items based on earthquake risk level (HIGH, MEDIUM, LOW)
- Adds special items for different people (Adult, Baby, Elderly, Chronic Patient)
- Checks if bag weight is within capacity
- Lets you add new items to categories

## Menu Options

1. Create New Earthquake Bag
2. Add New Item to Category
0. Exit

## Project Structure

```
src/          - Java source code
bin/          - Compiled files
resources/    - Item data files (.txt)
```

## Requirements

- Java 8 or higher

## Author
- [Eren Akkoç](https://github.com/ernakkc)
- School Number: 439185
- ern.akkc@gmail.com
- Software Engineering Department at Karadeniz Technical University
- SE2007 Project Assignment