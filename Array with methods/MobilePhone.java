class MobilePhone {

    // ================= Mobile Phone Contacts =================

    static long contact1 = 7411407073L;
    static long contact2 = 9488270162L;
    static long contact3 = 8412508221L;
    static long contact4 = 7204014027L;
    static long contact5 = 9482347687L;
    static long contact6 = 8723127888L;
    static long contact7 = 7482738382L;
    static long contact8 = 9787897833L;
    static long contact9 = 8788778678L;
    static long contact10 = 9432877853L;
    static long contact11 = 8765678765L;
    static long contact12 = 9856786543L;
    static long contact13 = 7656432145L;
    static long contact14 = 9876545676L;
    static long contact15 = 7656784321L;
    static long contact16 = 9878657645L;
    static long contact17 = 8787654565L;
    static long contact18 = 7684321232L;
    static long contact19 = 8324121232L;
    static long contact20 = 9780504321L;

    static long contacts[] = {
        contact1, contact2, contact3, contact4, contact5,
        contact6, contact7, contact8, contact9, contact10,
        contact11, contact12, contact13, contact14, contact15,
        contact16, contact17, contact18, contact19, contact20
    };

    static void getContacts() {
        System.out.println("----- Mobile Phone Contacts -----");
        for(long contact : contacts) {
            System.out.println(contact);
        }
    }

    public static void main(String[] args) {
        getContacts();
    }
}