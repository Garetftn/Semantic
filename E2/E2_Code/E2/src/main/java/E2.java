import org.apache.jena.rdf.model.*;
import org.apache.jena.riot.RDFDataMgr;
import org.apache.jena.riot.Lang;
import java.io.*;

public class E2 {
    public static void main(String[] args) {
        // Create an empty Jena model

        // Read the Turtle (.ttl) file

            // Use RDFDataMgr to read Turtle into the model
        Model model = ModelFactory.createDefaultModel() ;
        model.read("E2.ttl") ;
        model.write(System.out, "RDF/XML");


        }
    }

