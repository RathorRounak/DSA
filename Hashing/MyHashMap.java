package Hashing;
class Node{
    String key;
    int value;

    Node next;

    Node(String key, int value){
        this.key = key;
        this.value = value;
    }
}

public class MyHashMap {
    Node[] bucket;
    int size;
    MyHashMap(int size){
        bucket = new Node[size];
    }

    int hashFunction(String key){
        return Math.abs(key.hashCode()) % bucket.length;
    }

    void put(String key , int value){

        int index = hashFunction(key);

        Node newNode = new Node(key , value);

        if(bucket[index] == null){
            bucket[index]= newNode;
            size++;
        }
        else{

        Node temp = bucket[index];

        while(temp !=null){
            if(temp.key.equals(key)){
                temp.value = value;
                return;
            }
            if(temp.next == null){
                break;
            }

            temp = temp.next;
        }

        temp.next = newNode;
        size++;
        }
        double loadFactor = (double)size/bucket.length;

        if(loadFactor>0.75){
            rehash();
        }
    }
    void rehash(){
        Node[] newBucket  = bucket;
        bucket = new Node[newBucket.length*2];

        size=0;

        for( Node table : newBucket){
            Node temp = table;

            while(temp != null){

                put(temp.key ,temp.value);

                temp = temp.next;
            }
        }
    }

    int get(String key){
        int index = hashFunction(key);

        Node temp = bucket[index];
        while(temp != null){
            if(temp.key.equals(key)){
                return temp.value;
            }

            temp= temp.next;
        }
        return -1;
    }

    void remove(String key){
        int index = hashFunction(key);

        Node temp = bucket[index];
        Node prev = null;

        while(temp != null){

            if(temp.key.equals(key)){

                if(prev == null){
                    bucket[index] = temp.next;
                }
                else{
                    prev.next = temp.next;
                }
            }
            temp = temp.next;
            prev = temp;
        }
    }
}
