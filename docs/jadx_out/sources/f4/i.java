package f4;

import androidx.exifinterface.media.ExifInterface;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.function.Consumer;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SimpleDateFormat f8179b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SimpleDateFormat f8180c = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f8181a;

    public i(String str) {
        File file = new File(str);
        this.f8181a = file;
        if (file.isDirectory()) {
            throw new RuntimeException("The given file is a directory.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Document document, Element element, g4.b bVar) {
        Element elementCreateElement = document.createElement("wpt");
        Locale locale = Locale.ROOT;
        elementCreateElement.setAttribute("lat", String.format(locale, "%.7f", Double.valueOf(bVar.j())));
        elementCreateElement.setAttribute("lon", String.format(locale, "%.7f", Double.valueOf(bVar.l())));
        Element elementCreateElement2 = document.createElement(a.f8145e);
        elementCreateElement2.setTextContent("" + bVar.k());
        elementCreateElement.appendChild(elementCreateElement2);
        Element elementCreateElement3 = document.createElement(a.f8146f);
        elementCreateElement3.setTextContent("" + bVar.e());
        elementCreateElement.appendChild(elementCreateElement3);
        Element elementCreateElement4 = document.createElement(a.f8147g);
        elementCreateElement4.setTextContent("" + bVar.u());
        elementCreateElement.appendChild(elementCreateElement4);
        Element elementCreateElement5 = document.createElement(a.f8148h);
        elementCreateElement5.setTextContent("" + bVar.y());
        elementCreateElement.appendChild(elementCreateElement5);
        Element elementCreateElement6 = document.createElement(a.f8149i);
        elementCreateElement6.setTextContent("" + bVar.d());
        elementCreateElement.appendChild(elementCreateElement6);
        Element elementCreateElement7 = document.createElement(a.f8150j);
        elementCreateElement7.setTextContent("" + bVar.h());
        elementCreateElement.appendChild(elementCreateElement7);
        Element elementCreateElement8 = document.createElement(a.f8151k);
        elementCreateElement8.setTextContent("" + bVar.g());
        elementCreateElement.appendChild(elementCreateElement8);
        Element elementCreateElement9 = document.createElement(a.f8152l);
        elementCreateElement9.setTextContent("" + bVar.q());
        elementCreateElement.appendChild(elementCreateElement9);
        Element elementCreateElement10 = document.createElement(a.f8153m);
        elementCreateElement10.setTextContent("" + bVar.c());
        elementCreateElement.appendChild(elementCreateElement10);
        Element elementCreateElement11 = document.createElement(a.f8154n);
        elementCreateElement11.setTextContent("" + bVar.f());
        elementCreateElement.appendChild(elementCreateElement11);
        Element elementCreateElement12 = document.createElement(a.f8155o);
        elementCreateElement12.setTextContent("" + bVar.t());
        elementCreateElement.appendChild(elementCreateElement12);
        Element elementCreateElement13 = document.createElement(a.f8156p);
        elementCreateElement13.setTextContent("" + bVar.s());
        elementCreateElement.appendChild(elementCreateElement13);
        Element elementCreateElement14 = document.createElement(a.f8157q);
        elementCreateElement14.setTextContent("" + bVar.z());
        elementCreateElement.appendChild(elementCreateElement14);
        Element elementCreateElement15 = document.createElement(a.f8158r);
        elementCreateElement15.setTextContent("" + bVar.r());
        elementCreateElement.appendChild(elementCreateElement15);
        Element elementCreateElement16 = document.createElement(a.f8159s);
        elementCreateElement16.setTextContent("" + bVar.b());
        elementCreateElement.appendChild(elementCreateElement16);
        Element elementCreateElement17 = document.createElement(a.f8160t);
        elementCreateElement17.setTextContent("" + bVar.a());
        elementCreateElement.appendChild(elementCreateElement17);
        Element elementCreateElement18 = document.createElement(a.f8161u);
        elementCreateElement18.setTextContent("" + bVar.i());
        elementCreateElement.appendChild(elementCreateElement18);
        Element elementCreateElement19 = document.createElement(a.f8162v);
        elementCreateElement19.setTextContent("" + bVar.o());
        elementCreateElement.appendChild(elementCreateElement19);
        Element elementCreateElement20 = document.createElement(a.f8163w);
        elementCreateElement20.setTextContent("" + bVar.p());
        elementCreateElement.appendChild(elementCreateElement20);
        Element elementCreateElement21 = document.createElement(a.f8164x);
        elementCreateElement21.setTextContent("" + bVar.m());
        elementCreateElement.appendChild(elementCreateElement21);
        Element elementCreateElement22 = document.createElement(a.f8165y);
        elementCreateElement22.setTextContent("" + bVar.n());
        elementCreateElement.appendChild(elementCreateElement22);
        Element elementCreateElement23 = document.createElement(a.f8166z);
        elementCreateElement23.setTextContent("" + bVar.v());
        elementCreateElement.appendChild(elementCreateElement23);
        Element elementCreateElement24 = document.createElement(a.A);
        elementCreateElement24.setTextContent(bVar.w() + "");
        elementCreateElement.appendChild(elementCreateElement24);
        if (bVar.x() != null) {
            Element elementCreateElement25 = document.createElement("time");
            elementCreateElement25.setTextContent(f8179b.format(bVar.x()));
            elementCreateElement.appendChild(elementCreateElement25);
        }
        element.appendChild(elementCreateElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(final Element element, final Document document, g4.c cVar) {
        element.setAttribute(a.f8141a, cVar.b());
        element.setAttribute(a.f8142b, cVar.f());
        element.setAttribute(a.f8143c, cVar.c());
        element.setAttribute(a.f8144d, cVar.d());
        cVar.e().forEach(new Consumer() { // from class: f4.h
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                i.c(document, element, (g4.b) obj);
            }
        });
    }

    public void e(g4.a aVar) {
        try {
            final Document documentNewDocument = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
            final Element elementCreateElement = documentNewDocument.createElement("gpx");
            documentNewDocument.appendChild(elementCreateElement);
            aVar.c().forEach(new Consumer() { // from class: f4.g
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    i.d(elementCreateElement, documentNewDocument, (g4.c) obj);
                }
            });
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty("indent", "yes");
            transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", ExifInterface.GPS_MEASUREMENT_2D);
            DOMSource dOMSource = new DOMSource(documentNewDocument);
            StreamResult streamResult = new StreamResult(System.out);
            StreamResult streamResult2 = new StreamResult(this.f8181a);
            transformerNewTransformer.transform(dOMSource, streamResult);
            transformerNewTransformer.transform(dOMSource, streamResult2);
        } catch (ParserConfigurationException | TransformerException e8) {
            e8.printStackTrace();
        }
    }
}
