
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CrearXML {
    public static void main(String[] args) {
        List <Alumno> alumnos = leerAlumnos("notas.txt");
        generarXML(alumnos,"alumnos.xml");
    }
    public static List<Alumno> leerAlumnos(String path){
        List<Alumno> alumnos=new ArrayList<Alumno>();
        try{
            BufferedReader br= new BufferedReader(new FileReader(path));
            String line="";
            while ((line=br.readLine())!=null){
                String[] alumno=line.split(" ");
                String nombre=alumno[0];
                double nota=Double.parseDouble(alumno[1]);
                alumnos.add(new Alumno(nombre,nota));
            }
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return alumnos;
    }

    public static void generarXML(List<Alumno> alumnos,String rutaSalida){
        try{
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db= dbf.newDocumentBuilder();
            Document doc=db.newDocument();

            Element root=doc.createElement("alumnos");
            doc.appendChild(root);

            for (Alumno alumno:alumnos){
                Element alumno_alumno=doc.createElement("alumno");

                Element nombre_alumno=doc.createElement("nombre");
                nombre_alumno.appendChild(doc.createTextNode(alumno.nombre));
                alumno_alumno.appendChild(nombre_alumno);

                Element nota_alumno=doc.createElement("nota");
                nota_alumno.appendChild(doc.createTextNode(String.valueOf(alumno.nota)));
                alumno_alumno.appendChild(nota_alumno);

                root.appendChild(alumno_alumno);
            }
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer=transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT,"yes");
            DOMSource source = new DOMSource(doc);
            StreamResult result=new StreamResult(new File(rutaSalida));
            transformer.transform(source,result);

            System.out.println("XML generado.");
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}

class Alumno{
    String nombre;
    double nota;

    Alumno(String nombre,double nota){
        this.nombre=nombre;
        this.nota=nota;
    }
}
