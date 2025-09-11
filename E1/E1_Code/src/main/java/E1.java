import org.apache.jena.rdf.model.*;
import org.apache.jena.vocabulary.RDF;

public class E1 { public static void main(String[] args) {

    // Define a custom namespace for RDF resources and properties
    String ns = "http://example.org/";
    // Define the URI for the university professorship webpage
    String url = "https://www.uni-trier.de/universitaet/fachbereiche-faecher/fachbereich-iv/faecher/informatikwissenschaften/professuren/wirtschaftsinformatik-2/professur";
    // Create a new empty RDF model
    Model model = ModelFactory.createDefaultModel();
    // Define custom properties
    Property creator = model.createProperty(ns, "creator");
    Property name = model.createProperty(ns, "Name");
    Property email = model.createProperty(ns, "Email");
    // Create a blank node representing "someone"
    Resource someone = model.createResource();

    // Create a resource representing the professorship URL, start putting all the triple together
    Resource r = model.createResource(url);
    //Link the resource to its creator and provide details about the creator
    r.addProperty(creator, someone);
    someone.addProperty(name, "Ralph Bergmann");
    someone.addProperty(email, "bergmann@uni-trier.de");

    //Extend RDF Model with further Statements

    //Define additional resources and properties for the course and student
    Resource SemanticTechnologies = model.createResource(ns+"SemanticTechnologies");
    Resource Alexander = model.createResource(ns+"Alexander.Schultheis@uni-trier.de");
    Resource ProjectSeminar = model.createResource(ns+"ProjectSeminar");
    // giving lecture and seminar has the same property now
    Property gives = model.createProperty(ns+"gives");
    Property has = model.createProperty(ns+"has");

    //Add statements to the model,start with blank node
    someone.addProperty(gives, SemanticTechnologies);
    SemanticTechnologies.addProperty(has, ProjectSeminar);
    Alexander.addProperty(gives, ProjectSeminar);
    ProjectSeminar.addProperty(has, "3 Assignments");
    //Serialize the model to RDF/XML format and print it to the console
    model.write(System.out, "RDF/XML");

}
}
