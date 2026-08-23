public class CreditAndDebitQueue extends LinkedQueue {

    public int sum() {

        if (size == 0) {
            return 0;
        }

        Node temp = head.next;
        int sum = 0;

        while (temp != head) {
            sum += (int) temp.data;
            temp = temp.next;
        }

        return sum;
    }

    public static void main(String[] args) {

        CreditAndDebitQueue credit = new CreditAndDebitQueue();

        credit.add(1000);
        credit.add(2000);
        credit.add(100);
        credit.add(70);
        credit.add(330);

        CreditAndDebitQueue debit = new CreditAndDebitQueue();

        debit.add(200);
        debit.add(660);
        debit.add(580);

        int sumOfCredit = credit.sum();
        int sumOfDebit = debit.sum();

        System.out.println("Total Credit is : " + sumOfCredit);
        System.out.println("Total Debit is : " + sumOfDebit);

        int finalAmount = sumOfCredit - sumOfDebit;

        System.out.println("The net amount is equal to : " + finalAmount);
    }
}