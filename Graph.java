/*
 * AUTHOR: Steve Lim
 * EMAIL: slim29@u.rochester.edu
 */
public class Graph {
    UR_Hashtable_Implemented<String, Node> nodeTable = new UR_Hashtable_Implemented<>();
    UR_Hashtable_Implemented<String, Edge> edgeTable = new UR_Hashtable_Implemented<>();
    //UR_Hashtable_Implemented<String, Object> table = new UR_Hashtable_Implemented<>();

    public void addNode(String id, double latit, double longit) {
        //table.put(id, new Node(id, latit, longit));
        nodeTable.put(id, new Node(id, latit, longit));
    }

    public void addEdge(String id, Node n1, Node n2) {
        
        Edge newEdge = new Edge(id, n1, n2);
        //table.get(n1.getID()).addEdge(id, newEdge);
        //table.get(n2.getID()).addEdge(id, newEdge); 
    
        edgeTable.put(id, newEdge);
        //nodeTable.get(n1.getID()).addEdge(id, newEdge);
        //nodeTable.get(n2.getID()).addEdge(id, newEdge); 
    }

    public void addEdge(String id, Edge edge) {
        edgeTable.put(id, edge);
        //nodeTable.get(n1.getID()).addEdge(id, edge);
        //nodeTable.get(n2.getID()).addEdge(id, edge); 
    }

    public Node getNode(String id) {
        return nodeTable.get(id);
    }

    public Edge getEdge(String id) {
        return edgeTable.get(id);
    }

    public UR_Hashtable_Implemented getEdges() {return edgeTable;}
    public UR_Hashtable_Implemented getNodes() {return nodeTable;}


}