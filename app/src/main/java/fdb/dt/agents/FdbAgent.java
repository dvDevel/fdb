package fdb.dt.agents;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class FdbAgent<T> {
    
    //#region for properties
    private Map<String, T> mem = new HashMap<>();
    private Map<String, LocalDateTime> when = new HashMap<>();
    private Iterator<String> keys = null;
    //#endregion


    //#region CRUD
    public void write(String k, T d) throws Exception {
        mem.put(k, d);
        when.put(k, LocalDateTime.now());
        updateKeys();
    }

    public T read(String k) throws Exception {
        return mem.get(k);
    }

    public void remove(String k) throws Exception {
        mem.remove(k);
        when.remove(k);
        updateKeys();
    }
    //#endregion



    //#region for public methods

    public Iterator<String> getKeys() throws Exception { 
        return keys;
    }

    public boolean isKey(String k) throws Exception {

        if(mem.isEmpty()) return false;

        return mem.containsKey(k);
    }

    public String getKeyByValue(T v) throws Exception {
        if(!isKeyByValue(v)) return null;


        for (Entry<String, T> entry : mem.entrySet()) {
            if (entry.getValue().equals(v)) {
                return entry.getKey();
            }
        }

        return null;
    }

    public boolean isKeyByValue(T v) throws Exception {
        return mem.containsValue(v);
    }

    public LocalDateTime getDttm(String k) throws Exception {
        if(!isKey(k)) return null;
        return when.get(k);
    }
    //#endregion


    //#region for private methods

    private void updateKeys() throws Exception {
        Set<String> ks = mem.keySet();
        keys = ks.iterator();
    }

    //#endregion



    

}
