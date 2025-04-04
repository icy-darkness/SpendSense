# A01-G05-Ctrl+Alt+Invest

## Purpose
SpendSense a simple personal finance tracker that can efficiently manage people's finances by tracking: their income, spending and savings goals.

## Tests
### Log In Credentials in the database

**User:** QuantumWanderer
**Pass:** quantumLeap42!

**User:** CodeAlchemist
**Pass:** compileMagic!

**User:** CyberNomad
**Pass:** glitchHacker007

**User:** PixelPirate
**Pass:** arrMatey99

**User:** EchoPhantom
**Pass:** whisperInTheVoid

**User:** NeonSamurai
**Pass:** bladeRunner2049

### Switching databases from StubDB to HSQLB or vice versa
- This involves a line of code from our services in our business layer, it can be found in the comp3350.spense/business
    - comp3350.spense/business/GoalService.java
        - " boolean passed to PersistenceManager.getGoalDB(boolean) ":
            - if it is true then it uses HSQLDB, 
            - if it is false then it uses StubDB
    - comp3350.spense/business/TransactionService.java
        - " boolean passed to PersistenceManager.getTransactionDB(boolean) ":
            - if it is true then it uses HSQLDB, 
            - if it is false then it uses StubDB
    - comp3350.spense/business/UserService.java
        - " boolean passed to PersistenceManager.getAccountDB(boolean) ":
            - if it is true then it uses HSQLDB, 
            - if it is false then it uses StubDB

## Presentation
### How To Run The Website:

1. **Download or clone the project repository.**
2. Open the [SpendSense Presentation](SpendSense%20Presentation) folder.
3. **Launch `home.html`** in any web browser (Chrome, Firefox, etc.)  
   → This is the main landing page of the site.
4. Navigate through the rest of the website using the top navigation bar.

- You can also access the website hosted on GitHub Pages [here](https://JosephBernardin.github.io/SpendSense)

## Iteration Documents 

- For the markers:
    - [Iteration 1](.docs/Iteration1.md)
    - [Iteration 2](.docs/Iteration2.md)
    - [Iteration 3](.docs/Iteration3.md)

## Vision Statement

Our [VISION.md](.docs/VISION.md) for Iteration 0


## Features

Feature [List](https://code.cs.umanitoba.ca/comp3350-winter2025/a01-g05-ctrl-alt-invest/-/issues/?sort=closed_at_desc&state=all&label_name%5B%5D=Feature&first_page_size=100)


## User Stories

User Story [List](https://code.cs.umanitoba.ca/comp3350-winter2025/a01-g05-ctrl-alt-invest/-/issues/?sort=closed_at_desc&state=all&label_name%5B%5D=User%20Story&first_page_size=100)


## Developer Tasks

Developer Task [List](https://code.cs.umanitoba.ca/comp3350-winter2025/a01-g05-ctrl-alt-invest/-/issues/?sort=closed_at_desc&state=all&label_name%5B%5D=Developer%20Task&first_page_size=100)


## Architecture

The [ARCHITECTURE.md](.docs/ARCHITECTURE.md) for our project

## Retrospective

- The Retrospective Wiki
    - [Retrospective1](.docs/Retrospective1.md)
    - [Retrospective2](.docs/Retrospective2.md)
    - [RETROSPECTIVE.md](.docs/RETROSPECTIVE.md)


## Contributers
- Stephen L.
- Aryan G.
- Deep P.
- Joseph B.
- Xavier T.

