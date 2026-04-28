/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author seniorsalvaje
 */
import java.util.ArrayList;
import java.util.HashMap;

public class StorageFacility {

    private HashMap<String, ArrayList<String>> unidades;

    public StorageFacility() {
        this.unidades = new HashMap<>();
    }

    public void add(String unit, String item) {
        this.unidades.putIfAbsent(unit, new ArrayList<>());
        this.unidades.get(unit).add(item);
    }

    public ArrayList<String> contents(String storageUnit) {
        return this.unidades.getOrDefault(storageUnit, new ArrayList<>());
    }

    public void remove(String storageUnit, String item) {

        ArrayList<String> lista = this.unidades.get(storageUnit);

        if (lista != null) {
            lista.remove(item);
            if (lista.isEmpty()) {
                this.unidades.remove(storageUnit);
            }
        }

    }

    public ArrayList<String> storageUnits() {

        return new ArrayList<>(this.unidades.keySet());

    }

}
