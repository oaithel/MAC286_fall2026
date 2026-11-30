package com.mac286.graphs;

public class GraphTester {
    static void main() {
        //create a graph
        OurGraph<String> myGraph = new OurGraph<>();
        myGraph.addEdge("A", "A");
        myGraph.addEdge("A", "B");
        myGraph.addEdge("B", "A");
        myGraph.addEdge("A", "F");
        myGraph.addEdge("F", "A");
        myGraph.addEdge("B", "C");
        myGraph.addEdge("C", "B");
        myGraph.addEdge("B", "D");
        myGraph.addEdge("D", "B");
        myGraph.addEdge("C", "F");
        myGraph.addEdge("F", "C");
        myGraph.addEdge("D", "E");
        myGraph.addEdge("E", "D");
        System.out.println("Graph: \n" + myGraph.toString());


    }
}
