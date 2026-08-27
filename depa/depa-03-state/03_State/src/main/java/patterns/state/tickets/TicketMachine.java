package patterns.state.tickets;

//Interface used by the TicketMachine GUI
public interface TicketMachine {

    // user events (performed at the ticket machine)
    void setDestination(int destination);

    void setFirstClass(boolean firstClass);
    void setDayTicket(boolean dayTicket);
    void setHalfPrice(boolean halfPrice);

    void enterMoney(double amount);

    void cancel();

    // query methods (display on the ticket machine)
    double getPrice();
    double getEnteredMoney();

    boolean isHalfPrice();
    boolean isFirstClass();
    boolean isDayTicket();

    boolean isInStateInit();
    boolean isInStateDestSelected();
    boolean isInStateMoneyEntered();
}