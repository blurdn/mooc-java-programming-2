public class Program {

    public static void main(String[] args) {
        List<String> myList = new List<>();

        System.out.println(myList.contains("haii"));

        for (int i = 0; i < 10; i++) {
            myList.add("haii");
        }

        System.out.println(myList.contains("haii"));
        System.out.println(myList.size());
        System.out.println(myList);

        myList.remove(5);
        myList.add("Scientists reveal the");
        myList.remove(8);
        myList.add("hi");

        System.out.println(myList);

        myList.remove("Scientists reveal the");
        System.out.println(myList);

        System.out.println(myList.size());
        System.out.println(myList.get(8));

        for (int i = 0; i < 420; i++) {
            myList.add("yippee");
        }

        System.out.println(myList.size());
        System.out.println(myList);
    }

}
