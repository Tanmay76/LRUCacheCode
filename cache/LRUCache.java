package cache;

import coustomList.DoubleLinkedList;
import coustomList.LinkedListNode;

import java.util.*;

public class LRUCache<K, V> implements Cache<K,V>{

    private Map<K, LinkedListNode<CacheElement<K, V>>> cacheElementMap;
    private DoubleLinkedList<CacheElement<K, V>> keyLinkList;
    private Integer size = 0;

    public LRUCache(int maxLength){
        this.size = maxLength;
        this.cacheElementMap = new HashMap<>(maxLength);
        this.keyLinkList = new DoubleLinkedList<>();
    }


    @Override
    public void put(K key, V value) {
        CacheElement<K, V> element = new CacheElement<K, V>(key, value);
        LinkedListNode<CacheElement<K, V>> newNode ;
        // check if element already present in map if yes then update the value and shift it to front in linkList
        if(cacheElementMap.containsKey(key)){
            LinkedListNode<CacheElement<K, V>> node = cacheElementMap.get(key);
            newNode = keyLinkList.removeAndUpdateNodeToFront(node, element);
        }else{
            if(this.size() >= this.size){
                this.cacheEviction();
            }
            newNode = keyLinkList.add(element);
        }
       this.cacheElementMap.put(key, newNode);
    }

    @Override
    public Optional<V> get(K key) {
        LinkedListNode<CacheElement<K, V>> node = cacheElementMap.get(key);
        if(node != null && !node.isEmpty()){
            cacheElementMap.put(key, keyLinkList.moveToFront(node));
            return Optional.of(node.getElement().getValue());
        }
        return Optional.empty();
    }

    @Override
    public Integer size() {
        return this.cacheElementMap.size();
    }

    @Override
    public void clear() {
        cacheElementMap.clear();
        keyLinkList.clear();
    }

    public void cacheEviction(){
        // get the tail node and call remove method
        CacheElement<K, V> lastElement =  keyLinkList.removeLastElement();
        this.cacheElementMap.remove(lastElement.getKey());
    }


}
