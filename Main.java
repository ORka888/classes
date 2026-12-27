class Main {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("or", 19000);
        BankAccount b2 = new BankAccount("oran", 5000);

        System.out.println("b1 id: " + b1.getBankId());
        System.out.println("b2 id: " + b2.getBankId());

        System.out.println("deposit 500 to b1: " + b1.deposit(500));
        System.out.println("withdraw 200 from b2: " + b2.withdraw(200));
        System.out.println("transfer 300 b1 -> b2: " + b1.transferTo(b2, 300));

        double before = b1.getBalance();
        System.out.println("withdraw 10000000 from b1: " + b1.withdraw(10000000));
        System.out.println("b1 balance unchanged: " + (b1.getBalance() == before));

        System.out.println(b1.getAccountInfo());
        System.out.println(b2.getAccountInfo());

        System.out.println("total accounts: " + BankAccount.getTotalAccounts());

        int expectedId = BankAccount.getNextAccountId();
        System.out.println("next id: " + expectedId);
        BankAccount b3 = new BankAccount("yonatan");
        System.out.println("b3 id: " + b3.getBankId() + ", as expected: " + (b3.getBankId() == expectedId));

        System.out.println("deposit -1000 to b3: " + b3.deposit(-1000));
        System.out.println("transfer b1 -> b1: " + b1.transferTo(b1, 100));

        System.out.println("transfer to null: " + b1.transferTo(null, 100));
        System.out.println("close b1 (has money): " + b1.closeAccount());
        System.out.println("close b3 (balance 0): " + b3.closeAccount());
        double b1Before = b1.getBalance();
        System.out.println("transfer 50 b1 -> closed b3: " + b1.transferTo(b3, 50)
                + ", b1 balance unchanged: " + (b1.getBalance() == b1Before));
        System.out.println("deposit to closed b3: " + b3.deposit(100));
        System.out.println("set empty name: " + b2.setOwnerName(""));
        System.out.println("negative initial balance -> " + new BankAccount("test", -50).getBalance());

        Bank b = new Bank("ors bank", 1);
        b.setAccounts(b1, b2);
        System.out.println(b.getBankInfo());
        System.out.println("total balance in " + b.getBankName() + ": " + b.getTotalBalance());
    }
}

// ---------- Bank questions ----------
// 1. למה nextId חייב להיות static?
//    כי המונה שייך למחלקה ולא לחשבון מסוים. כל החשבונות חולקים מונה אחד, וכך כל חשבון חדש מקבל מספר ייחודי ועוקב.
//
// 2. מה היה קורה אם nextId היה משתנה מופע רגיל?
//    לכל אובייקט היה עותק משלו שמתחיל ב-1000, ולכן כל החשבונות היו מקבלים את המספר 1000 והמספרים לא היו ייחודיים.
//
// 3. למה deposit() לא static?
//    כי הפעולה משנה את היתרה של חשבון מסוים, ולכן היא צריכה אובייקט (this) כדי לדעת לאיזה חשבון להפקיד.
//
// 4. האם מתודה סטטית יכולה לגשת ישירות ל-balance בלי אובייקט?
//    לא. למתודה סטטית אין this, ולכן היא לא יודעת של איזה חשבון ה-balance. היא יכולה לגשת אליו רק דרך הפניה לאובייקט.
//
// 5. האם מתודת מופע יכולה לגשת למשתנה סטטי?
//    כן. משתנה סטטי משותף לכל המופעים, וכל מתודת מופע יכולה לקרוא אותו ולשנות אותו (למשל ה-constructor שמקדם את nextId).
//
// 6. למה לא מומלץ להגדיר את balance כ-public?
//    כי אז כל קוד חיצוני יוכל לשנות את היתרה ישירות, למשל לערך שלילי או בחשבון סגור, ולעקוף את הבדיקות של deposit ו-withdraw.
//
// 7. למה setBalance() ציבורי הוא בחירה גרועה?
//    כי הוא מאפשר לקבוע יתרה שרירותית בלי הפקדה, משיכה או העברה, ובלי לבדוק אם החשבון פעיל. כסף "נוצר" או "נעלם".
//
// 8. האם שני חשבונות יכולים להחזיק יתרות שונות ובכל זאת לחלוק את אותו nextId?
//    כן. balance הוא משתנה מופע, ולכל חשבון יש עותק משלו. nextId הוא סטטי ויש ממנו עותק אחד שמשותף לכולם.
//
// 9. מה ההבדל בין החזרת String שמתאר חשבון לבין החזרת האובייקט BankAccount?
//    String הוא עותק לקריאה בלבד, ואי אפשר לשנות דרכו את החשבון. החזרת האובייקט מחזירה הפניה לאותו חשבון,
//    ומי שמקבל אותה יכול לקרוא לפעולות שמשנות אותו. זה לא בהכרח מסוכן, כי השדות private וכל שינוי עובר דרך מתודות עם בדיקות.
