//StudentName: FELIX OFFEI
//Student ID: 22441193
//Question num 1: Encapsulation 

# Question 1: Encapsulation (Mobile Money Wallet)

## Explanation of Encapsulation

The MoMoWallet class uses encapsulation by declaring its fields private. This prevents other classes from accessing or changing the wallet's data directly.

### Why there is no setBalance()

There is no setBalance() method because the balance should only change through deposit(), withdraw() and transfer(). These methods check the rules before changing the balance.

If setBalance() were provided, someone could set the balance to a negative value or increase it without making a proper deposit.

### Why there is no getPin()

There is no getPin() method because the PIN is confidential. Allowing other classes to read it could expose the owner's security information and make unauthorized withdrawals possible.

### What could happen if balance were public?

If balance were public, any other class could change it directly without following the wallet's rules. For example, someone could increase the balance without depositing money or reduce it to a negative value.

Keeping balance private protects the wallet and ensures that all changes go through the methods that validate transactions.

## Conclusion

Encapsulation helps protect the wallet's data, maintain security and ensure that transactions follow the required rules.
