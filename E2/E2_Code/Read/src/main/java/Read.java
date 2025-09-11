import org.apache.jena.rdf.model.*;
import org.apache.jena.riot.RDFDataMgr;
import org.apache.jena.riot.Lang;
import java.io.*;

public class Read {
    public static void main(String[] args) {
        // Create an empty Jena model
        Model model = ModelFactory.createDefaultModel();

        // Read the Turtle (.ttl) file
        try (InputStream in = new FileInputStream("ontology.ttl")) {
            // Use RDFDataMgr to read Turtle into the model
            RDFDataMgr.read(model, in, Lang.TURTLE);

            // Optionally print out the model in RDF/XML or other formats
            model.write(System.out, "RDF/XML");
            // model.write(System.out, "TURTLE");
            // model.write(System.out, "N-TRIPLE");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
