package org.example;

public class ExpenseTracker {
    PaymentService ps;
    NotificationService ns;

//    public ExpenseTracker(PaymentService ps) {
//        this.ps = ps;
//    }

    public ExpenseTracker() {
    }

    public PaymentService getPs() {
        return ps;
    }

    public void setPs(PaymentService ps) {
        this.ps = ps;
    }

    public NotificationService getNs() {
        return ns;
    }

    public void setNs(NotificationService ns) {
        this.ns = ns;
    }

    public void payRent(double amount){
        System.out.println("paying rent of Rs."+amount);
        ps.makePayment(amount);
        ns.sendMessage();
    }

    public void rechargeMobile(double amount){
        System.out.println("Made mobile recharge of Rs."+amount);
        ps.makePayment(amount);
        ns.sendMessage();
    }

    public void electricityBill(double amount){
        System.out.println("Paid electricity Bill of Rs."+amount);
        ps.makePayment(amount);
        ns.sendMessage();
    }
}
