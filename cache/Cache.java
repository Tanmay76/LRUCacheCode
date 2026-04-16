package cache;

import java.util.Optional;

/**
 * Defines a generic cache contract for storing and retrieving key-value pairs.
 *
 * @param <K> the key type used to identify entries
 * @param <V> the value type stored in the cache
 */
public interface Cache<K, V>{

    /**
     * Stores a value for the given key.
     * If the key already exists, the existing value should be replaced.
     *
     * @param key cache key
     * @param value value to be cached
     */
    public void put(K key, V value);

    /**
     * Fetches the cached value for the given key.
     *
     * @param key cache key to search
     * @return {@link Optional} containing the cached value if present,
     *         otherwise {@link Optional#empty()}
     */
    Optional<V> get(K key);

    /**
     * Get current size of cache.
     * @return {@link Integer} contain the current cached length
     */
    Integer size();

    /**
     * Removes all entries from the cache.
     */
    void clear();



}
