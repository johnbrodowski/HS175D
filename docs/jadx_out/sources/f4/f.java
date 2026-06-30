package f4;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SimpleDateFormat f8171b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SimpleDateFormat f8172c = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SimpleDateFormat f8173d = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f8174a;

    public f(String str) {
        File file = new File(str);
        this.f8174a = file;
        if (file.exists()) {
            if (file.isDirectory()) {
                throw new RuntimeException("The given file is a directory.");
            }
        } else {
            throw new RuntimeException("File " + str + "does not exist.");
        }
    }

    private double e(List list, final String str) {
        Optional optionalFindFirst = list.stream().filter(new Predicate() { // from class: f4.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return f.i(str, (Node) obj);
            }
        }).findFirst();
        if (optionalFindFirst.isPresent()) {
            return Double.parseDouble(((Node) optionalFindFirst.get()).getTextContent());
        }
        return 0.0d;
    }

    private float f(List list, final String str) {
        Optional optionalFindFirst = list.stream().filter(new Predicate() { // from class: f4.c
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return f.j(str, (Node) obj);
            }
        }).findFirst();
        if (optionalFindFirst.isPresent()) {
            return Float.parseFloat(((Node) optionalFindFirst.get()).getTextContent());
        }
        return 0.0f;
    }

    private int g(List list, final String str) {
        Optional optionalFindFirst = list.stream().filter(new Predicate() { // from class: f4.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return f.k(str, (Node) obj);
            }
        }).findFirst();
        if (optionalFindFirst.isPresent()) {
            return Integer.parseInt(((Node) optionalFindFirst.get()).getTextContent());
        }
        return 0;
    }

    private String h(List list, final String str) {
        Optional optionalFindFirst = list.stream().filter(new Predicate() { // from class: f4.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return f.l(str, (Node) obj);
            }
        }).findFirst();
        return optionalFindFirst.isPresent() ? ((Node) optionalFindFirst.get()).getTextContent() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean i(String str, Node node) {
        return node.getNodeName().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean j(String str, Node node) {
        return node.getNodeName().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean k(String str, Node node) {
        return node.getNodeName().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean l(String str, Node node) {
        return node.getNodeName().equals(str);
    }

    private Date m(String str) {
        try {
            return f8171b.parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }

    private static List o(NodeList nodeList) {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < nodeList.getLength(); i7++) {
            arrayList.add(nodeList.item(i7));
        }
        return arrayList;
    }

    public g4.a n() {
        g4.a aVar;
        g4.c cVar;
        g4.a aVar2;
        NodeList nodeList;
        g4.c cVar2;
        NodeList nodeList2;
        f fVar = this;
        g4.a aVar3 = new g4.a();
        try {
            NodeList elementsByTagName = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(fVar.f8174a).getElementsByTagName("gpx");
            cVar = new g4.c();
            int i7 = 0;
            while (i7 < elementsByTagName.getLength()) {
                try {
                    Element element = (Element) elementsByTagName.item(i7);
                    String attribute = element.getAttribute(a.f8141a);
                    String attribute2 = element.getAttribute(a.f8142b);
                    String attribute3 = element.getAttribute(a.f8143c);
                    String attribute4 = element.getAttribute(a.f8144d);
                    cVar.g(attribute);
                    cVar.h(attribute3);
                    cVar.j(attribute2);
                    cVar.i(attribute4);
                    NodeList childNodes = element.getChildNodes();
                    int i8 = 0;
                    while (i8 < childNodes.getLength()) {
                        Node nodeItem = childNodes.item(i8);
                        if (nodeItem.getNodeName().equals("wpt")) {
                            Element element2 = (Element) nodeItem;
                            double d8 = Double.parseDouble(element2.getAttribute("lat"));
                            double d9 = Double.parseDouble(element2.getAttribute("lon"));
                            List listO = o(element2.getChildNodes());
                            String strH = fVar.h(listO, a.B);
                            float f7 = fVar.f(listO, a.f8145e);
                            float f8 = fVar.f(listO, a.f8146f);
                            float f9 = fVar.f(listO, a.f8147g);
                            nodeList = elementsByTagName;
                            float f10 = fVar.f(listO, a.f8148h);
                            nodeList2 = childNodes;
                            float f11 = fVar.f(listO, a.f8149i);
                            int iG = fVar.g(listO, a.f8150j);
                            int iG2 = fVar.g(listO, a.f8151k);
                            int iG3 = fVar.g(listO, a.f8152l);
                            int iG4 = fVar.g(listO, a.f8153m);
                            int iG5 = fVar.g(listO, a.f8154n);
                            float f12 = fVar.f(listO, a.f8155o);
                            float f13 = fVar.f(listO, a.f8156p);
                            float f14 = fVar.f(listO, a.f8157q);
                            int iG6 = fVar.g(listO, a.f8158r);
                            aVar2 = aVar3;
                            g4.c cVar3 = cVar;
                            try {
                                double dE = fVar.e(listO, a.f8159s);
                                double dE2 = fVar.e(listO, a.f8160t);
                                int iG7 = fVar.g(listO, a.f8161u);
                                int iG8 = fVar.g(listO, a.f8162v);
                                int iG9 = fVar.g(listO, a.f8163w);
                                int iG10 = fVar.g(listO, a.f8164x);
                                int iG11 = fVar.g(listO, a.f8165y);
                                int iG12 = fVar.g(listO, a.f8166z);
                                int iG13 = fVar.g(listO, a.A);
                                g4.b bVar = new g4.b(d8, d9, null, fVar.m(strH));
                                bVar.J(f7);
                                bVar.E(f8);
                                bVar.S(f9);
                                bVar.V(f10);
                                bVar.D(f11);
                                bVar.H(iG);
                                bVar.G(iG2);
                                bVar.O(iG3);
                                bVar.C(iG4);
                                bVar.F(iG5);
                                bVar.R(f12);
                                bVar.Q(f13);
                                bVar.W(f14);
                                bVar.P(iG6);
                                bVar.B(dE);
                                bVar.A(dE2);
                                bVar.I(iG7);
                                bVar.M(iG8);
                                bVar.N(iG9);
                                bVar.K(iG10);
                                bVar.L(iG11);
                                bVar.T(iG12);
                                bVar.U(iG13);
                                cVar2 = cVar3;
                                cVar2.a(bVar);
                            } catch (IOException e8) {
                                e = e8;
                                aVar = aVar2;
                                e.printStackTrace();
                                return aVar;
                            } catch (ParserConfigurationException e9) {
                                e = e9;
                                aVar = aVar2;
                                e.printStackTrace();
                                return aVar;
                            } catch (SAXException e10) {
                                e = e10;
                                aVar = aVar2;
                                e.printStackTrace();
                                return aVar;
                            }
                        } else {
                            nodeList = elementsByTagName;
                            aVar2 = aVar3;
                            cVar2 = cVar;
                            nodeList2 = childNodes;
                        }
                        i8++;
                        fVar = this;
                        cVar = cVar2;
                        elementsByTagName = nodeList;
                        childNodes = nodeList2;
                        aVar3 = aVar2;
                    }
                    i7++;
                    fVar = this;
                    elementsByTagName = elementsByTagName;
                } catch (IOException | ParserConfigurationException | SAXException e11) {
                    e = e11;
                    aVar2 = aVar3;
                }
            }
            aVar = aVar3;
        } catch (IOException | ParserConfigurationException | SAXException e12) {
            e = e12;
            aVar = aVar3;
        }
        try {
            aVar.b(cVar);
        } catch (IOException e13) {
            e = e13;
            e.printStackTrace();
        } catch (ParserConfigurationException e14) {
            e = e14;
            e.printStackTrace();
        } catch (SAXException e15) {
            e = e15;
            e.printStackTrace();
        }
        return aVar;
    }
}
