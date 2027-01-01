package iterator;

import java.util.ArrayList;
import java.util.List;

public class PancakeHouseMenuIterator implements Iterator {

    List<MenuItem> pancakeHouseMenus;
    int position;

    public PancakeHouseMenuIterator(List<MenuItem> pancakeHouseMenus) {
        this.pancakeHouseMenus = pancakeHouseMenus;
    }

    @Override
    public boolean hasNext() {
        return position < pancakeHouseMenus.size();
    }

    @Override
    public MenuItem next() {
        return pancakeHouseMenus.get(position++);
    }
}
