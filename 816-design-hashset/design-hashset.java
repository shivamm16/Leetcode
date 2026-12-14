import java.util.ArrayList;

class MyHashSet {
    int size = 1009;
    ArrayList<Integer> data[];
    MyHashSet() {
        data = new ArrayList[size];
        for(int i = 0;i< size; i++){
            data[i] = new ArrayList<>();
        }
    }
    
    public int findIndex(int key){
        return (key % size);
    }

    public void add(int key) {
        if(contains(key)) return ;
        //index - mapping - insertion
        data[findIndex(key)].add(key);
    }
    
    public void remove(int key) {
        if(!contains(key)) return;
        data[findIndex(key)].remove(Integer.valueOf(key));
    }
    
    public boolean contains(int key) {
        return data[findIndex(key)].contains(key);
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet* obj = new MyHashSet();
 * obj->add(key);
 * obj->remove(key);
 * bool param_3 = obj->contains(key);
 */

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */