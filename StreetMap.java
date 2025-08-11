/*
 * AUTHOR: Steve Lim
 * EMAIL: slim29@u.rochester.edu
 */

import java.awt.*;
import javax.swing.*;
import java.util.Scanner;
import java.util.Comparator;
import java.util.Iterator;
import java.io.FileReader;
import java.io.FileNotFoundException;

public class StreetMap extends JPanel {
    private static Graph graph;

    // to convert latitude and longitude to x and y
    private static double minLongitude = Double.MAX_VALUE;
    private static double maxLongitude = Double.MIN_VALUE;
    private static double minLatitude = Double.MAX_VALUE;
    private static double maxLatitude = Double.MIN_VALUE;
    private static double scaleX;
    private static double scaleY;

    private static int xBuffer = 20; // to center map on window
    private static int yBuffer = -20; // to center map on window

    Node previousNode = null;
    int previousX;
    int previousY;

    private static boolean show = false;
    private static boolean getDirections = false;

    private static boolean NYS = false;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); 
        g.setColor(Color.BLACK);

        UR_Hashtable_Implemented<String, Edge> edges = graph.getEdges();
        UR_Hashtable_Implemented<String, Node> nodes = graph.getNodes();

        Iterator<String> eIterator = edges.keys();
        Iterator<String> nIterator = nodes.keys();

        scaleX = (getWidth()) / (maxLongitude - minLongitude);
        scaleY = (getHeight()) / (maxLatitude - minLatitude);
        int counter = 0;
        while (eIterator.hasNext() && show) { // draw edges
            String key = eIterator.next();
            //System.out.println("edge: " + key + " " + counter++);

            //System.out.println("iterating on this key: " + key);
            //Edge e = edges.get(key);
            
            Node n1 = (Node) ((Edge) edges.get(key) ).getN1(); 
            Node n2 = (Node) ((Edge) edges.get(key) ).getN2();
            //System.out.println("n1: " + n1.getID() + " n2: " + n2.getID());
            
            //int x1 = (int) ((n1.getLongit() - minLongitude) * scaleX);
            int x1 = (int) ( Math.abs(n1.getLongit() - maxLongitude) / (maxLongitude - minLongitude) * (getWidth() - 50) ) + 50;
            if (!NYS) x1 = ((x1 - (getWidth()/2)) * -1) + (getWidth()/2) ;
            //int y1 = (int) ((n1.getLatit() - minLatitude) * scaleY);
            int y1 = (int) ( Math.abs(n1.getLatit() - maxLatitude) / (maxLatitude - minLatitude) * (getHeight() - 50) ) + 25;
            //y1 =  ((y1 - (getHeight()/2)) * -1) + (getHeight()/2) ;

            //int x2 = (n2.getLongit() - minLongitude) / (maxLongitude - minLongitude) * getWidth();
            int x2 = (int) ( Math.abs(n2.getLongit() - maxLongitude) / (maxLongitude - minLongitude) * (getWidth() - 50) ) + 50;
            if (!NYS) x2 = ((x2 - (getWidth()/2)) * -1) + (getWidth()/2) ;

            int y2 = (int) ( Math.abs(n2.getLatit() - maxLatitude) / (maxLatitude - minLatitude) * (getHeight() - 50) ) + 25;
            //int y2 = (int) ((n2.getLatit() - minLatitude) * scaleY);
            //y2 = ((y2 - (getHeight()/2)) * -1) + (getHeight()/2);

            //System.out.println("drawing this line: " + (x1 + xBuffer) + " " + (y1 + yBuffer) + " " + (x2 + xBuffer) + " " + (y2 + yBuffer));
            if (((Edge) edges.get(key)).getHighlight() && show){
                g.setColor(Color.RED);
                Graphics2D g2d = (Graphics2D) g;
                Stroke oldStroke = g2d.getStroke();
                g2d.setStroke(new BasicStroke(2.5f));
            } 
            else{
                Graphics2D g2d = (Graphics2D) g;
                Stroke oldStroke = g2d.getStroke();
                g2d.setStroke(new BasicStroke(1.0f));
                g.setColor(Color.BLACK);
            } 
            g.drawLine(x1 + xBuffer, y1 + yBuffer, x2 + xBuffer, y2 + yBuffer);
        }
    }

    public static void main(String[] args) {

        // window
        Window window = new Window();

        // read map data and create graph
        graph = new Graph();
        window.add(new StreetMap());
        window.setTitle(args[0]);
        if (args[0].equals("nys.txt")) NYS = true;

        try (Scanner mapData = new Scanner(new FileReader(args[0]))) {
            String line = mapData.nextLine();
            while (mapData.hasNextLine()) {
                Scanner lineReader = new Scanner(line);
                //System.out.println("reading this: " + line);
                
                // read whether it is an intersection (i) or road (r)
                char c = lineReader.next().charAt(0);

                if (c == 'i') { // intersection
                    String intersectionID = lineReader.next();

                    double latit = Double.parseDouble(lineReader.next() );

                    // find min and max latitude
                    if (latit < minLatitude) {
                        minLatitude = latit;
                        //System.out.println("minLatitude: " + minLatitude);
                    }
                    else if (Math.abs(latit) > maxLatitude){
                        maxLatitude = latit;
                        //System.out.println("maxLatitude: " + maxLatitude);
                    } 

                    double longit = Double.parseDouble(lineReader.next() );

                    // find min and max longitude
                    if (longit < minLongitude){
                        minLongitude = longit;
                        //System.out.println("minLongitude: " + minLongitude);
                    }
                    else if (Math.abs(longit) > maxLongitude) {
                        maxLongitude = longit;
                        //System.out.println("maxLongitude: " + maxLongitude);
                    }

                    //System.out.println("creating intersection with ID: " + intersectionID + " latitude: " + latit + " and longitute: " + longit);
                    graph.addNode(intersectionID, latit, longit); 
                    //window.repaint();
                }
                else { // road
                    String roadID = lineReader.next();
                    String node1ID = lineReader.next();
                    String node2ID = lineReader.next();
                    //System.out.println("creating road with ID: " + roadID + " node 1: " + node1ID + " and node 2: " + node2ID);
                    Node n1 = graph.getNode(node1ID);
                    Node n2 = graph.getNode(node2ID);
                    //System.out.println("node 1: " + n1 + " node 2: " + n2);
                    Edge newEdge = new Edge(roadID, n1, n2);
                    graph.addEdge(roadID, newEdge); 
                    
                    // add edge to adjacent edges in n1 and n2
                    //n1.addEdge(roadID, graph.getEdge(roadID));
                    //n2.addEdge(roadID, graph.getEdge(roadID));

                    // add adjacent node to nodes
                    n1.getAdjacents().put(n2.getID(), new Object[]{n2, newEdge});
                    //System.out.println(n1.getID() + " is adjacent to " + n2.getID());
                    n2.getAdjacents().put(n1.getID(), new Object[]{n1, newEdge});
                    //System.out.println(n2.getID() + " is adjacent to " + n1.getID());


                    //window.repaint();
                }
                line = mapData.nextLine();

            }
            window.repaint();
        }

        catch (FileNotFoundException e) {
            System.out.println("Error: File not found");
        }
        // perform dijkstra's algorithm
        String from = "";
        String to = "";
        for (int i = 1; i < args.length; i++) {
            if (args[i].charAt(0) == '-') {
                if (args[i].equals("--show")) {
                    //System.out.println("setting show to true");
                    show = true;
                }
                else {
                    //System.out.println("setting directions to true");
                    getDirections = true;
                }
            }
            else {
                //System.out.println("processing " + args[i] + " and " + args[i + 1]);
                from = args[i];
                to = args[i + 1];
                break;
            }
        }     
        if (show) window.setVisible(true);
   
        //System.out.println("From: " + from + " to: " + to);

        URLinkedList<Node> directions = dijkstra(graph, from, to);
        //System.out.println(directions.getTailNode().getClass());
        double totalDistance = directions.peekLast().getDistance();

        Iterator<Node> dIterator = directions.iterator();
        Node p = null;
        while (dIterator.hasNext()) {
            Node next = dIterator.next();
            next.setHighlight(true);
            //System.out.println("highlighting this node: " + next.getID());

            if (getDirections) System.out.println(next.getID());

            if (p == null) p = next;
            else {
                
                ((Edge) p.getAdjacents().get(next.getID())[1]).setHighlight(true);
                p = next;
                
            }
        }
        window.repaint();

        System.out.println("total distance: " + (Math.round(totalDistance * 100.0) / 100.0));
    }
    public static URLinkedList dijkstra(Graph graph, String from, String to) {
        URLinkedList<Node> directions = new URLinkedList<>(); // route from "start" to "to"
        UR_Hashtable_Implemented<String, Node> nodeTable = graph.getNodes(); // nodes
        nodeTable.get(from).setDistance(0); // distance from the starting point to itself is 0
        //int totalNodes = graph.getNodes().getTotalKeys();

        Iterator<Node> nIterator = graph.getNodes().keys();

        UR_Hashtable_Implemented<String, Object[]> adjNodes;

        UR_Heap_Implemented<Node> heap = new UR_Heap_Implemented<>(new Comparator<Node>() {
				@Override
				public int compare(Node n1, Node n2) {
					if (n1.getDistance() * 10000 > n2.getDistance() * 10000 ) {
                        //System.out.println("checking " + n1.getDistance() + " > " + n2.getDistance() + " : " + (n1.getDistance() > n2.getDistance()) );
                        return 1;
                    } 
					else if (n1.getDistance() * 10000 == n2.getDistance() * 10000) {
                        //System.out.println("checking " + n1.getDistance() + " = " + n2.getDistance() + " : " + (n1.getDistance() == n2.getDistance()) );
                        return 0;
                    }

					else{
                        //System.out.println("checking " + n1.getDistance() + " < " + n2.getDistance() + " : " + (n1.getDistance() < n2.getDistance()) );
                        return -1;
                    } 
				}
			});


        // add from node to heap
        heap.insert(nodeTable.get(from));

        // begin algorithm
        while (!heap.isEmpty()) {
            Node currentNode = heap.deleteMin();
            if (currentNode.getVisited()) {
                //System.out.println("already visited\n");
                //System.out.println("skipping this node: " + currentNode.getID() + " its distance is: " + currentNode.getDistance());
                continue; // skip nodes already visited
            }
            //System.out.println("visiting this node: " + currentNode.getID() + " its distance is: " + currentNode.getDistance());

            adjNodes = currentNode.getAdjacents();
            Iterator<String> adjIterator = adjNodes.keys();
            //System.out.println("about to search adjacent nodes: " + adjIterator.hasNext());
            //System.out.println("\n\nadj nodes to " + currentNode.getID() + " are ");
            while (adjIterator.hasNext()) {
                String key = adjIterator.next();
                //System.out.println(key);
                //if (nodeTable.get(key).getVisited()) continue;
                
                //System.out.println("checking this adjacent node: " + key);
                Node curAdjNode = (Node) adjNodes.get(key)[0]; // 0th element is the node 
                Edge curAdjEdge = (Edge) adjNodes.get(key)[1]; // 1st element is the edge connecting

                double distance = currentNode.getDistance() + curAdjEdge.getWeight();

                //System.out.println("distance: " + distance + " comparing to " + curAdjNode.getDistance() + " is " + (distance < curAdjNode.getDistance()));
                if (distance < curAdjNode.getDistance()) {
                    curAdjNode.setDistance(distance);
                    //System.out.println("inserting this node to the heap to visit: " + curAdjNode.getID());
                    //System.out.println("inserting: " + curAdjNode.getID() + " to the heap, its distance is: " + curAdjNode.getDistance());
                    heap.insert(curAdjNode);
                    //System.out.println("setting " + curAdjNode.getID() + " previous is now " + currentNode.getID());
                    curAdjNode.setPrevious(currentNode);
                }
            }
            currentNode.setVisited(true);
        }

        // create directions
        Node currentNode = nodeTable.get(to);
        //System.out.println("starting at: " + to +" leading to " + currentNode.getPrevious().getID());
        while (! currentNode .equals (nodeTable.get(from))) {
            //System.out.println("curNode: " + currentNode.getID() + " previous: " + currentNode.getPrevious().getID());
            directions.addFirst(currentNode);
            currentNode = currentNode.getPrevious();
        }
        directions.addFirst(currentNode);
        return directions;
    }
}