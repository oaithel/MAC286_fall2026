package com.mac286.graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class OurGraph <T> {
    private Map<T, ArrayList<T>> G;

    //constructor
    public OurGraph(){
        G = new HashMap<>();
    }

    public void addEdge(T src, T dst){
        //Do we have a list for src? If not create one.
        ArrayList<T> adjList = G.get(src);
        if(adjList == null){
            //The list does not exist, we just found out abour src
            //create a list for the src
            adjList = new ArrayList<>();
            //add dst to the list, if it's not null
            if(dst != null && !dst.equals("")) {
                adjList.add(dst);
                //store the list in the map
            }
            G.put(src, adjList);
            return;
        }
        //The list has been created before, just add dst to it if it's not there already
        if(!adjList.contains(dst)){
            adjList.add(dst);
        }else{
            System.out.println("Trying to add the same adjacent node twice");
        }
    }
    public String toString(){
        String st = "";
        //get the keyset.
        Set<T> keys = G.keySet();
        //go through the keys one by one and get the adjacency list of each and print it
        for(T k : keys){
            ArrayList<T> list = G.get(k);
            st += k.toString() + ": " + list.toString() + "\n";
        }
        return st;
    }

}
