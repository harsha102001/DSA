package Singlylinkedlist;

public class Demo 
{
    static String bankname="SBI";
    int balance;

    Demo()
    {
        this.balance=0;
    }

    void credit(int amount)
    {
        this.balance=this.balance+amount;
        return;
    }

    void debit(int amount)
    {
        if(amount>this.balance)
        {
            System.out.println("Low balance");
        }
        else
        {
            this.balance=this.balance-amount;
        }
        return;
    }

    void checkBalance()
    {
        System.out.println("Your bank "+bankname+" has balance of ");
        System.out.println(this.balance);
        return;
    }

    public static void main(String[] args)
    {
        Demo harsha = new  Demo();
        Demo janardhan = new Demo();

        janardhan.checkBalance();
        janardhan.credit(100);
        janardhan.checkBalance();
        janardhan.debit(50);
        janardhan.checkBalance();


        System.out.println();
        harsha.checkBalance();
        harsha.credit(20);
        harsha.checkBalance();

    }
    
}
