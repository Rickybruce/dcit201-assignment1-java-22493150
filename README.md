NAME: RICKY BRUCE AMISSAH \
STUDENT ID: 22493150

LINK TO REPO: https://github.com/Rickybruce/dcit201-assignment1-java-22493150
\

QUESTION 1:\
The absence of setBalance() and getBalance() methods is intended to protect the wallet's data through encapsulation. The balance should only be modified through authorized transaction methods, such as deposit(), withdraw(), and transfer(), which ensure that all necessary validation rules are followed.

If the balance were public, other classes could directly access and manipulate it without following these rules. This could result in unauthorized changes, incorrect balances, and loss of data integrity. Therefore, keeping the balance private ensures that it remains secure and that all modifications are properly controlled.





