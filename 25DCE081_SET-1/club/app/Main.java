package club.app;

import club.model.*;

public class Main 
{
    public static void main(String[] args) 
    {
        Membership[] members = new Membership[4];
        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        System.out.println(members[0].getName() + " BASIC 3 Rs.3000");
        System.out.println(members[1].getName() + " BASIC 1 Rs.1000");
        System.out.println(members[2].getName() + " PREMIUM 6 Rs.13500");
        System.out.println(members[3].getName() + " PREMIUM 12 Rs.27000");
    
     try {
            new BasicMembership("Tina", 0);
        }
        catch (InvalidDurationException e) {
            System.out.println("\nInvalid duration");
        }

    try {
            Freezable f = (Freezable) members[2];
            f.freeze(20);
            System.out.println("\nMeera frozen 20 days");
        }
        catch (FreezeLimitException e) {
            System.out.println(e.getMessage());
        }

        try {
            Freezable f = (Freezable) members[2];
            f.freeze(15);
            System.out.println("Meera frozen 15 days");
        }
        catch (FreezeLimitException e) {
            System.out.println("Meera only 10 days left");
        }
        try 
        {
        Freezable f = (Freezable) members[3];
        f.freeze(30);
        System.out.println("Karan frozen 30 days");
        }
        catch (FreezeLimitException e) 
        {
            System.out.println(e.getMessage());
        }
         if (members[0] instanceof Freezable) {
            System.out.println("Asha can freeze");
        }
        else {
            System.out.println("Asha cannot freeze");
        }

        double total = 0;
        for (int i = 0; i < 4; i++) 
        {
        total = total + members[i].totalFee();
        }
        System.out.println("\nTotal members: " + Membership.getCreated());
        System.out.println("Total fees: Rs." + (int)total);
    }
}