# Architecture Diagram

Below is the system architecture diagram.

```mermaid
graph TD;
    subgraph Presentation
        MainActivity 
        TransactionActivity 
        TransactionAdapter 
    end

    subgraph Business_Logic
        TransactionService
        UserService
    end

    subgraph Persistence
        AccountStubDatabase
        TransactionStubDatabase
    end

    subgraph Domain_Objects
        Account
        Transaction
    end

    MainActivity -->|Uses| TransactionService
    TransactionActivity -->|Uses| TransactionService
    TransactionAdapter -->|Uses| TransactionService
    MainActivity -->|Uses| UserService

    TransactionService -->|Interacts with| TransactionStubDatabase
    UserService -->|Interacts with| AccountStubDatabase

    AccountStubDatabase -->|Stores| Account
    TransactionStubDatabase -->|Stores| Transaction