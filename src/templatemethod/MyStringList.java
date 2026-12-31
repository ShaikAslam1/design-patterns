package templatemethod;

import java.util.AbstractList;
import java.util.List;

public class MyStringList extends AbstractList<String> {

    private String[] myList;

    public MyStringList(String[] strings) {
        this.myList = strings;
    }

    @Override
    public String get(int index) {
        return myList[index];
    }

    @Override
    public int size() {
        return myList.length;
    }

    @Override
    public String set(int index, String item) {
        String oldString = myList[index];
        myList[index] = item;
        return oldString;
    }

    public static void main(String[] args) {
        String[] ducks = { "Mallard Duck", "Redhead Duck", "Rubber Duck", "Decoy Duck"};
        MyStringList ducksList = new MyStringList(ducks);
        List ducksSubList = ducksList.subList(2, 3);
        System.out.println("duck sub list" + ducksSubList);
    }
}
