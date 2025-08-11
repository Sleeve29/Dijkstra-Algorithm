/*
 * AUTHOR: Steve Lim
 * EMAIL: slim29@u.rochester.edu
 */
public class Edge {
    private String id;
    private double weight;
    private Node n1;
    private Node n2;
    private boolean highlight = false;

    public Edge (String id, Node n1, Node n2) {
        this.id = id;
        this.weight = calculateWeight(n1, n2); 
        this.n1 = n1;
        this.n2 = n2;
    }

    public String getID() {return this.id;}
    public double getWeight() {return this.weight;}
    public void setWeight(double weight) {this.weight = weight;}

    public Node getN1() {return this.n1;}
    public Node getN2() {return this.n2;}

    public boolean getHighlight() {return highlight;}
    public void setHighlight(boolean highlight) {this.highlight = highlight;}

    // taken from https://www.geeksforgeeks.org/haversine-formula-to-find-distance-between-two-points-on-a-sphere/
    public double calculateWeight(Node n1, Node n2) {
        double weight;
        double lat1 = n1.getLatit();
        double lat2 = n2.getLatit();
        double lon1 = n1.getLongit();
        double lon2 = n2.getLongit();

        // distance between latitudes and longitudes
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
 
        // convert to radians
        lat1 = Math.toRadians(lat1);
        lat2 = Math.toRadians(lat2);
 
        // apply formulae
        double a = Math.pow(Math.sin(dLat / 2), 2) + 
                   Math.pow(Math.sin(dLon / 2), 2) * 
                   Math.cos(lat1) * 
                   Math.cos(lat2);
        double rad = 6371;
        double c = 2 * Math.asin(Math.sqrt(a));

        weight = rad * c;
        return weight;
    }
}