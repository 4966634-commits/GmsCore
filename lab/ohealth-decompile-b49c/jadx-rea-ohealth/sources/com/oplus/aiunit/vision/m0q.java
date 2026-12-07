package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* loaded from: classes9.dex */
public class m0q {
    public static final Object a = new Object();
    public static DocumentBuilderFactory b = a();

    public static DocumentBuilderFactory a() throws ParserConfigurationException {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        documentBuilderFactoryNewInstance.setIgnoringComments(true);
        try {
            documentBuilderFactoryNewInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://xerces.apache.org/xerces2-j/features.html#disallow-doctype-decl", false);
            documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://xerces.apache.org/xerces2-j/features.html#external-parameter-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            documentBuilderFactoryNewInstance.setXIncludeAware(false);
            documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
        } catch (Exception unused) {
        }
        return documentBuilderFactoryNewInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object[] b(Node node, boolean z, Object[] objArr) {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (7 == nodeItem.getNodeType()) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) nodeItem;
                if ("xpacket".equals(processingInstruction.getTarget())) {
                    if (objArr != null) {
                        objArr[2] = processingInstruction.getData();
                    }
                } else if (3 != nodeItem.getNodeType() && 7 != nodeItem.getNodeType()) {
                    String namespaceURI = nodeItem.getNamespaceURI();
                    String localName = nodeItem.getLocalName();
                    if (("xmpmeta".equals(localName) || "xapmeta".equals(localName)) && "adobe:ns:meta/".equals(namespaceURI)) {
                        return b(nodeItem, false, objArr);
                    }
                    if (!z && "RDF".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                        if (objArr != null) {
                            objArr[0] = nodeItem;
                            objArr[1] = a;
                        }
                        return objArr;
                    }
                    Object[] objArrB = b(nodeItem, z, objArr);
                    if (objArrB != null) {
                        return objArrB;
                    }
                }
            }
        }
        return null;
    }

    public static j0q c(Object obj, r8e r8eVar) throws XMPException {
        p7e.b(obj);
        if (r8eVar == null) {
            r8eVar = new r8e();
        }
        Object[] objArrB = b(e(obj, r8eVar), r8eVar.l(), new Object[3]);
        if (objArrB == null || objArrB[1] != a) {
            return new l0q();
        }
        l0q l0qVarI = s8e.i((Node) objArrB[0]);
        l0qVarI.d((String) objArrB[2]);
        return !r8eVar.k() ? p0q.h(l0qVarI, r8eVar) : l0qVarI;
    }

    public static Document d(InputSource inputSource) throws ParserConfigurationException, XMPException {
        try {
            DocumentBuilder documentBuilderNewDocumentBuilder = b.newDocumentBuilder();
            documentBuilderNewDocumentBuilder.setErrorHandler(null);
            return documentBuilderNewDocumentBuilder.parse(inputSource);
        } catch (IOException e) {
            throw new XMPException("Error reading the XML-file", 204, e);
        } catch (ParserConfigurationException e2) {
            throw new XMPException("XML Parser not correctly configured", 0, e2);
        } catch (SAXException e3) {
            throw new XMPException("XML parsing failure", 201, e3);
        }
    }

    public static Document e(Object obj, r8e r8eVar) throws XMPException {
        return obj instanceof InputStream ? g((InputStream) obj, r8eVar) : obj instanceof byte[] ? f(new f52((byte[]) obj), r8eVar) : h((String) obj, r8eVar);
    }

    public static Document f(f52 f52Var, r8e r8eVar) throws XMPException {
        InputSource inputSource = new InputSource(f52Var.f());
        try {
            if (r8eVar.i()) {
                try {
                    b.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                } catch (Throwable unused) {
                }
            }
            return d(inputSource);
        } catch (XMPException e) {
            if (e.getErrorCode() != 201 && e.getErrorCode() != 204) {
                throw e;
            }
            if (r8eVar.h()) {
                f52Var = hra.a(f52Var);
            }
            if (!r8eVar.j()) {
                return d(new InputSource(f52Var.f()));
            }
            try {
                return d(new InputSource(new pv7(new InputStreamReader(f52Var.f(), f52Var.g()))));
            } catch (UnsupportedEncodingException unused2) {
                throw new XMPException("Unsupported Encoding", 9, e);
            }
        }
    }

    public static Document g(InputStream inputStream, r8e r8eVar) throws XMPException {
        if (!r8eVar.h() && !r8eVar.j()) {
            return d(new InputSource(inputStream));
        }
        try {
            return f(new f52(inputStream), r8eVar);
        } catch (IOException e) {
            throw new XMPException("Error reading the XML-file", 204, e);
        }
    }

    public static Document h(String str, r8e r8eVar) throws XMPException {
        new InputSource(new StringReader(str));
        try {
            if (r8eVar.i()) {
                try {
                    b.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                } catch (Throwable unused) {
                }
            }
            return d(new InputSource(new StringReader(str)));
        } catch (XMPException e) {
            if (e.getErrorCode() == 201 && r8eVar.j()) {
                return d(new InputSource(new pv7(new StringReader(str))));
            }
            throw e;
        }
    }
}
