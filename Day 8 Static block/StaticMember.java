class StaticMember {

    static String collegeName = "HICET";

    public static void main(String[] args) {

        StaticMember s1 = new StaticMember();
        StaticMember s2 = new StaticMember();

        System.out.println(s1.collegeName);
        System.out.println(s2.collegeName);
    }
}