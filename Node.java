/*
 * AUTHOR: Steve Lim
 * EMAIL: slim29@u.rochester.edu
 */
public class Node {
    private String id;
    private double latit;
    private double longit;
    private UR_Hashtable_Implemented<String, Edge> edges = new UR_Hashtable_Implemented<>(); // connected edges
    private UR_Hashtable_Implemented<String, Node> nodes = new UR_Hashtable_Implemented<>(); // adjacent nodes
    private boolean highlight = false;
    
    // for dijkstra
    private double distance = Double.MAX_VALUE;
    private Node previous;
    private UR_Hashtable_Implemented<String, Object[]> adjacents = new UR_Hashtable_Implemented<>();
    private boolean visited = false;

    public Node (String id, double latit, double longit) {
        this.id = id;
        this.latit = latit;
        this.longit = longit;
    }

    public void addEdge(String id, Edge edge) {
        edges.put(id, edge);
    }

    public UR_Hashtable_Implemented<String, Edge> getEdges() {
        return edges;
    }
    public String getID() {return this.id;}
    public double getLatit() {return this.latit;}
    public double getLongit() {return this.longit;}

    public double getDistance() {return this.distance;}
    public void setDistance(double distance) {this.distance = distance;}

    public Node getPrevious() {return this.previous;}
    public void setPrevious(Node previous) {this.previous = previous;}

    public UR_Hashtable_Implemented<String, Node> getNodes() {return this.nodes;}
    public void addNode(String ID, Node node) {nodes.put(ID, node);}

    public UR_Hashtable_Implemented<String, Object[]> getAdjacents() {return this.adjacents;}

    public boolean getVisited() {return this.visited;}
    public void setVisited(boolean visited) {this.visited = visited;}

    public boolean getHighlight() {return this.highlight;}
    public void setHighlight(boolean highlight) {this.highlight = highlight;}
}