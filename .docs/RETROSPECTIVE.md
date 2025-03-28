# Part of our project that has not been as successful
One part of our project that has not been as successful as we would have liked is the transaction management system. Previously, users had limited control over adding and deleting transactions, making our transactions feature not work as intended. The problem is that users could only see, add and delete pre-made or prebuilt transactions rather than being able to add their own custom transactions, where they can fill in the information of their transactions. This restricted their ability to track their expenses accurately, as they had no way to enter transactions that reflected their real spending habits. This can be improved by, changing our button for adding transactions from simply adding an example transaction, to bringing them into a place where they can fill in information for their new custom transaction. And changing our button for deleteing transactions from deleting the last made transaction to needing to select a specific transaction to delete before deleting anything.

# Ways to improve
- Enhance Input Validation – Ensure that users enter valid transaction data by preventing empty category and description inputs and allowing only valid numerical values for amounts. This would help eliminate errors caused by invalid inputs.

- Improve UI Feedback – Instead of relying solely on Toast messages, consider adding clearer feedback when users select a transaction type from the dropdown menu. This would make the selection process more intuitive and reduce potential confusion.

- Refine Transaction Type Selection – Ensure that the spinner properly displays transaction types (Income/Expense) and that the selected type is accurately reflected in the transaction details. This would help prevent misclassification of transactions.

- Allow Deletion of Specific Transactions – Currently, users may only be able to delete the most recent transaction. Implementing a feature that allows users to remove any transaction of their choice would improve accuracy in managing financial records.

# Measurable and Objective Success Criteria
## Transaction Addition:
- Success Criterion: We will ensure that transactions are successfully added to the system when users provide valid transaction data (including category, description, and amount).
- How to Measure:
We will test that when a transaction is added, the system should reflect the added transaction in the list for that specific account. The transaction ID should match the added transaction.
- Objective Pass Criteria: The system should return the correct number of transactions, including the newly added one, and the transaction ID should be consistent with the expected ID.

## Transaction Deletion:
- Success Criterion: We will ensure that users can delete transactions accurately by selecting the specific transaction they wish to delete, rather than only deleting the most recent one.
- How to Measure:
We will test the deletion feature by adding multiple transactions, deleting one, and verifying that only the deleted transaction is removed, while the others remain intact.
- Objective Pass Criteria: After deleting a transaction, the list should show the correct remaining transactions. The system should confirm that the deleted transaction is no longer part of the account’s transaction history.



# Project Velocity 
## Our project velocity for iteration 1 and 2
![Project Velocity](https://code.cs.umanitoba.ca/comp3350-winter2025/a01-g05-ctrl-alt-invest/-/blob/techdebt-testsAndRefactoring/.docs/Project_Velocity.png?ref_type=heads)

