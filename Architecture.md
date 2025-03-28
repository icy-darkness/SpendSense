# Architecture Diagram

Below is the system architecture diagram.

```mermaid
graph LR;
    

    subgraph Presentation
        MainActivity 
        TransactionActivity 
        TransactionAdapter 
        GoalAdapter
        GoalActivity
        AddGoalActivity
        AddTransactionActivity
    end

    subgraph Business_Logic
        TransactionService
        UserService
        GoalService
    end

    subgraph Persistence
        AccountStubDatabase
        TransactionStubDatabase
        GoalStubDatabase
        TransactionHSQLDB
        AccountHSQLDB
        GoalHSQLDB
        IAccountDatabase
        IGoalDatabase
        ITransactionDatabase

    end

    subgraph Domain_Objects
        Account
        Transaction
        Goal
    end

    
    GoalActivity <--> GoalService
    GoalAdapter <--> GoalService
    GoalAdapter <--> GoalActivity
    GoalActivity <--> UserService
    TransactionActivity <--> TransactionService
    TransactionAdapter <--> TransactionService
    TransactionActivity <--> TransactionAdapter
    MainActivity <--> UserService
    AddGoalActivity <--> GoalService
    AddGoalActivity <--> UserService
    AddTransactionActivity <--> TransactionService
    AddTransactionActivity <--> UserService
    
    
    UserService <--> IAccountDatabase
    IAccountDatabase <--> AccountHSQLDB
    IAccountDatabase <--> AccountStubDatabase
    GoalService <--> IGoalDatabase
    IGoalDatabase <--> GoalHSQLDB
    IGoalDatabase <--> GoalStubDatabase
    TransactionService <--> ITransactionDatabase
    ITransactionDatabase <--> TransactionHSQLDB
    ITransactionDatabase <--> TransactionStubDatabase
    



    
   
   




  