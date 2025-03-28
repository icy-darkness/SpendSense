# Architecture Diagram

Below is the system architecture diagram.

```mermaid
graph LR;
    
    subgraph Presentation
        classDef presentation fill:#ADD8E6,stroke:#000,stroke-width:2px;
        MainActivity 
        TransactionActivity 
        TransactionAdapter 
        GoalAdapter
        GoalActivity
        AddGoalActivity
        AddTransactionActivity
    end

    subgraph Business_Logic
        classDef business fill:#90EE90,stroke:#000,stroke-width:2px;
        TransactionService
        UserService
        GoalService
    end

    subgraph Persistence
        classDef persistence fill:#FFC0CB,stroke:#000,stroke-width:2px;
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
        classDef domain fill:#FFFF99,stroke:#000,stroke-width:2px;
        Account
        Transaction
        Goal
    end

    %% Define Relationships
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

    %% Assign Colors to Groups
    class MainActivity,TransactionActivity,TransactionAdapter,GoalAdapter,GoalActivity,AddGoalActivity,AddTransactionActivity presentation;
    class TransactionService,UserService,GoalService business;
    class AccountStubDatabase,TransactionStubDatabase,GoalStubDatabase,TransactionHSQLDB,AccountHSQLDB,GoalHSQLDB,IAccountDatabase,IGoalDatabase,ITransactionDatabase persistence;
    class Account,Transaction,Goal domain;
    



    
   
   




  