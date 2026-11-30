import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;


public class NestedIterator implements Iterator<Integer> {
    private final Iterator<Integer> iter;

    public NestedIterator(List<NestedInteger> nestedList) {
        this.iter = nestedList.stream()
                .flatMap(NestedIterator::toStream)
                .iterator();
    }

    @Override
    public Integer next() {
        return this.iter.next();
    }

    @Override
    public boolean hasNext() {
        return this.iter.hasNext();
    }


    private static Stream<Integer> toStream(NestedInteger v) {
        if (v.isInteger())
            return Stream.of(v.getInteger());
        else
            return v.getList()
                    .stream()
                    .flatMap(NestedIterator::toStream);
    }
}