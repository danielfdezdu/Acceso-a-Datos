package handlers;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import pojos.Partida;

public class Handler extends DefaultHandler {

    private List<Partida> partidas;
    private int idPartida;
    private int ronda; 
    private String dniBlancas;
    private String dniNegras;
    private byte resultado; // 1 - ganan blancas, 2 - ganan negras, 0 - tablas.

    private StringBuilder contenido;

    public Handler() {
    	partidas = new ArrayList<Partida>();
        contenido = new StringBuilder();
    }

    public List<Partida> leerResultados(
            String nombreFichero)
            throws ParserConfigurationException, SAXException, IOException {

        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser parser = factory.newSAXParser();

        parser.parse(new File(nombreFichero), this);

        return partidas;
    }
    
    public void startElement(String qName, String attributes) throws SAXException {

    	if(qName.equals("partida")) {
    	Partida partidaNueva = new Partida();
    	partidaNueva.setIdPartida(attributes.getValue("id"));
    	}
    }
    
    public void characters()
    		throws SAXException{

    	contenido = new StringBuilder();
    	
    }
    
    public void endElement(String uri, String localName, 
    		String qName) throws SAXException {

    		if(qName.equals("id")) {
    			Partida.setIdPartida();
    		} else if(qName.equals("ronda")) {
    			Partida.setRonda();
    		} else if(qName.equals("blancas")) {
    			Partida.setDniBlancas();
    		} else if(qName.equals("blancas")) {
    			Partida.setDniBlancas();
        	} else if(qName.equals("blancas")) {
        		Partida.setDniNegras();
            } else if(qName.equals("resultado")) {
        		Partida.setResultado();
            } else if(qName.equals("partida")) {
            	partidas.add(s);
            }

    }

}
