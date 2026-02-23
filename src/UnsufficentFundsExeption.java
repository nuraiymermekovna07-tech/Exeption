public class UnsufficentFundsExeption extends RuntimeException {
    public UnsufficentFundsExeption(double shortage) {

        super("Не хватает еще :  " + shortage + "для снятия денег");

    }
}
