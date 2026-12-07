package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* loaded from: classes9.dex */
public class s8e {
    public static n0q a(l0q l0qVar, n0q n0qVar, Node node, String str, boolean z) throws XMPException {
        v0q v0qVarA = k0q.a();
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null) {
            throw new XMPException("XML namespace required for all elements and attributes", 202);
        }
        if ("http://purl.org/dc/1.1/".equals(namespaceURI)) {
            namespaceURI = "http://purl.org/dc/elements/1.1/";
        }
        String strA = v0qVarA.a(namespaceURI);
        if (strA == null) {
            strA = v0qVarA.b(namespaceURI, node.getPrefix() != null ? node.getPrefix() : "_dflt");
        }
        String str2 = strA + node.getLocalName();
        m1f m1fVar = new m1f();
        boolean z2 = false;
        if (z) {
            n0qVar = o0q.i(l0qVar.c(), namespaceURI, "_dflt", true);
            n0qVar.e0(false);
            if (v0qVarA.d(str2) != null) {
                l0qVar.c().c0(true);
                n0qVar.c0(true);
                z2 = true;
            }
        }
        boolean zEquals = "rdf:li".equals(str2);
        boolean zEquals2 = "rdf:value".equals(str2);
        n0q n0qVar2 = new n0q(str2, str, m1fVar);
        n0qVar2.b0(z2);
        if (zEquals2) {
            n0qVar.a(1, n0qVar2);
        } else {
            n0qVar.c(n0qVar2);
        }
        if (zEquals2) {
            if (z || !n0qVar.C().q()) {
                throw new XMPException("Misplaced rdf:value element", 202);
            }
            n0qVar.d0(true);
        }
        if (!zEquals) {
            return n0qVar2;
        }
        if (!n0qVar.C().i()) {
            throw new XMPException("Misplaced rdf:li element", 202);
        }
        n0qVar2.f0(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        return n0qVar2;
    }

    public static n0q b(n0q n0qVar, String str, String str2) throws XMPException {
        if ("xml:lang".equals(str)) {
            str2 = gao.h(str2);
        }
        n0q n0qVar2 = new n0q(str, str2, null);
        n0qVar.f(n0qVar2);
        return n0qVar2;
    }

    public static void c(n0q n0qVar) throws XMPException {
        n0q n0qVarO = n0qVar.o(1);
        if (n0qVarO.C().h()) {
            if (n0qVar.C().h()) {
                throw new XMPException("Redundant xml:lang for rdf:value element", 203);
            }
            n0q n0qVarI = n0qVarO.I(1);
            n0qVarO.Y(n0qVarI);
            n0qVar.f(n0qVarI);
        }
        for (int i = 1; i <= n0qVarO.K(); i++) {
            n0qVar.f(n0qVarO.I(i));
        }
        for (int i2 = 2; i2 <= n0qVar.q(); i2++) {
            n0qVar.f(n0qVar.o(i2));
        }
        n0qVar.d0(false);
        n0qVar.C().B(false);
        n0qVar.C().r(n0qVarO.C());
        n0qVar.i0(n0qVarO.M());
        n0qVar.X();
        Iterator itT = n0qVarO.T();
        while (itT.hasNext()) {
            n0qVar.c((n0q) itT.next());
        }
    }

    public static int d(Node node) {
        String localName = node.getLocalName();
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null && (("about".equals(localName) || "ID".equals(localName)) && (node instanceof Attr) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(((Attr) node).getOwnerElement().getNamespaceURI()))) {
            namespaceURI = "http://www.w3.org/1999/02/22-rdf-syntax-ns#";
        }
        if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
            return 0;
        }
        if ("li".equals(localName)) {
            return 9;
        }
        if ("parseType".equals(localName)) {
            return 4;
        }
        if ("Description".equals(localName)) {
            return 8;
        }
        if ("about".equals(localName)) {
            return 3;
        }
        if ("resource".equals(localName)) {
            return 5;
        }
        if ("RDF".equals(localName)) {
            return 1;
        }
        if ("ID".equals(localName)) {
            return 2;
        }
        if ("nodeID".equals(localName)) {
            return 6;
        }
        if ("datatype".equals(localName)) {
            return 7;
        }
        if ("aboutEach".equals(localName)) {
            return 10;
        }
        if ("aboutEachPrefix".equals(localName)) {
            return 11;
        }
        return "bagID".equals(localName) ? 12 : 0;
    }

    public static boolean e(int i) {
        return 1 <= i && i <= 7;
    }

    public static boolean f(int i) {
        return 10 <= i && i <= 12;
    }

    public static boolean g(int i) {
        if (i == 8 || f(i)) {
            return false;
        }
        return !e(i);
    }

    public static boolean h(Node node) throws DOMException {
        if (node.getNodeType() != 3) {
            return false;
        }
        String nodeValue = node.getNodeValue();
        for (int i = 0; i < nodeValue.length(); i++) {
            if (!Character.isWhitespace(nodeValue.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static l0q i(Node node) throws XMPException {
        l0q l0qVar = new l0q();
        u(l0qVar, node);
        return l0qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(l0q l0qVar, n0q n0qVar, Node node, boolean z) throws XMPException {
        boolean z2;
        int i;
        String nodeName;
        if (node.hasChildNodes()) {
            throw new XMPException("Nested content not allowed with rdf:resource or property attributes", 202);
        }
        Node node2 = null;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (int i2 = 0; i2 < node.getAttributes().getLength(); i2++) {
            Node nodeItem = node.getAttributes().item(i2);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                int iD = d(nodeItem);
                if (iD != 0) {
                    if (iD == 2) {
                        continue;
                    } else if (iD != 5) {
                        if (iD != 6) {
                            throw new XMPException("Unrecognized attribute of empty property element", 202);
                        }
                        if (z4) {
                            throw new XMPException("Empty property element can't have both rdf:resource and rdf:nodeID", 202);
                        }
                        z6 = true;
                    } else {
                        if (z6) {
                            throw new XMPException("Empty property element can't have both rdf:resource and rdf:nodeID", 202);
                        }
                        if (z3) {
                            throw new XMPException("Empty property element can't have both rdf:value and rdf:resource", 203);
                        }
                        if (!z3) {
                            node2 = nodeItem;
                        }
                        z4 = true;
                    }
                } else if ("value".equals(nodeItem.getLocalName()) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(nodeItem.getNamespaceURI())) {
                    if (z4) {
                        throw new XMPException("Empty property element can't have both rdf:value and rdf:resource", 203);
                    }
                    node2 = nodeItem;
                    z3 = true;
                } else if (!"xml:lang".equals(nodeItem.getNodeName())) {
                    z5 = true;
                }
            }
        }
        n0q n0qVarA = a(l0qVar, n0qVar, node, "", z);
        if (!z3 && !z4) {
            if (z5) {
                n0qVarA.C().B(true);
                z2 = true;
            }
            for (i = 0; i < node.getAttributes().getLength(); i++) {
                Node nodeItem2 = node.getAttributes().item(i);
                if (nodeItem2 != node2 && !"xmlns".equals(nodeItem2.getPrefix()) && (nodeItem2.getPrefix() != null || !"xmlns".equals(nodeItem2.getNodeName()))) {
                    int iD2 = d(nodeItem2);
                    if (iD2 == 0) {
                        nodeName = nodeItem2.getNodeName();
                        if (!z2) {
                            b(n0qVarA, nodeName, nodeItem2.getNodeValue());
                        } else if ("xml:lang".equals(nodeName)) {
                            b(n0qVarA, "xml:lang", nodeItem2.getNodeValue());
                        } else {
                            a(l0qVar, n0qVarA, nodeItem2, nodeItem2.getNodeValue(), false);
                        }
                    } else if (iD2 != 2) {
                        if (iD2 == 5) {
                            nodeName = "rdf:resource";
                            b(n0qVarA, nodeName, nodeItem2.getNodeValue());
                        } else if (iD2 != 6) {
                            throw new XMPException("Unrecognized attribute of empty property element", 202);
                        }
                    }
                }
            }
        }
        n0qVarA.i0(node2 != null ? node2.getNodeValue() : "");
        if (!z3) {
            n0qVarA.C().C(true);
        }
        z2 = false;
        while (i < node.getAttributes().getLength()) {
        }
    }

    public static void k(l0q l0qVar, n0q n0qVar, Node node, boolean z) throws XMPException {
        n0q n0qVarA = a(l0qVar, n0qVar, node, null, z);
        for (int i = 0; i < node.getAttributes().getLength(); i++) {
            Node nodeItem = node.getAttributes().item(i);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                String namespaceURI = nodeItem.getNamespaceURI();
                String localName = nodeItem.getLocalName();
                if ("xml:lang".equals(nodeItem.getNodeName())) {
                    b(n0qVarA, "xml:lang", nodeItem.getNodeValue());
                } else if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI) || (!"ID".equals(localName) && !"datatype".equals(localName))) {
                    throw new XMPException("Invalid attribute for literal property element", 202);
                }
            }
        }
        String str = "";
        for (int i2 = 0; i2 < node.getChildNodes().getLength(); i2++) {
            Node nodeItem2 = node.getChildNodes().item(i2);
            if (nodeItem2.getNodeType() != 3) {
                throw new XMPException("Invalid child of literal property element", 202);
            }
            str = str + nodeItem2.getNodeValue();
        }
        n0qVarA.i0(str);
    }

    public static void l(l0q l0qVar, n0q n0qVar, Node node, boolean z) throws XMPException, DOMException {
        int iD = d(node);
        if (iD != 8 && iD != 0) {
            throw new XMPException("Node element must be rdf:Description or typed node", 202);
        }
        if (z && iD == 0) {
            throw new XMPException("Top level typed node not allowed", 203);
        }
        m(l0qVar, n0qVar, node, z);
        t(l0qVar, n0qVar, node, z);
    }

    public static void m(l0q l0qVar, n0q n0qVar, Node node, boolean z) throws XMPException {
        int i = 0;
        for (int i2 = 0; i2 < node.getAttributes().getLength(); i2++) {
            Node nodeItem = node.getAttributes().item(i2);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                int iD = d(nodeItem);
                if (iD == 0) {
                    a(l0qVar, n0qVar, nodeItem, nodeItem.getNodeValue(), z);
                } else {
                    if (iD != 6 && iD != 2 && iD != 3) {
                        throw new XMPException("Invalid nodeElement attribute", 202);
                    }
                    if (i > 0) {
                        throw new XMPException("Mutally exclusive about, ID, nodeID attributes", 202);
                    }
                    i++;
                    if (z && iD == 3) {
                        if (n0qVar.B() == null || n0qVar.B().length() <= 0) {
                            n0qVar.f0(nodeItem.getNodeValue());
                        } else if (!n0qVar.B().equals(nodeItem.getNodeValue())) {
                            throw new XMPException("Mismatched top level rdf:about values", 203);
                        }
                    }
                }
            }
        }
    }

    public static void n(l0q l0qVar, n0q n0qVar, Node node) throws XMPException, DOMException {
        for (int i = 0; i < node.getChildNodes().getLength(); i++) {
            Node nodeItem = node.getChildNodes().item(i);
            if (!h(nodeItem)) {
                l(l0qVar, n0qVar, nodeItem, true);
            }
        }
    }

    public static void o() throws XMPException {
        throw new XMPException("ParseTypeCollection property element not allowed", 203);
    }

    public static void p() throws XMPException {
        throw new XMPException("ParseTypeLiteral property element not allowed", 203);
    }

    public static void q() throws XMPException {
        throw new XMPException("ParseTypeOther property element not allowed", 203);
    }

    public static void r(l0q l0qVar, n0q n0qVar, Node node, boolean z) throws XMPException {
        n0q n0qVarA = a(l0qVar, n0qVar, node, "", z);
        n0qVarA.C().B(true);
        for (int i = 0; i < node.getAttributes().getLength(); i++) {
            Node nodeItem = node.getAttributes().item(i);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                String localName = nodeItem.getLocalName();
                String namespaceURI = nodeItem.getNamespaceURI();
                if ("xml:lang".equals(nodeItem.getNodeName())) {
                    b(n0qVarA, "xml:lang", nodeItem.getNodeValue());
                } else if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI) || (!"ID".equals(localName) && !"parseType".equals(localName))) {
                    throw new XMPException("Invalid attribute for ParseTypeResource property element", 202);
                }
            }
        }
        t(l0qVar, n0qVarA, node, false);
        if (n0qVarA.u()) {
            c(n0qVarA);
        }
    }

    public static void s(l0q l0qVar, n0q n0qVar, Node node, boolean z) throws DOMException, XMPException {
        if (!g(d(node))) {
            throw new XMPException("Invalid property element name", 202);
        }
        NamedNodeMap attributes = node.getAttributes();
        ArrayList arrayList = null;
        for (int i = 0; i < attributes.getLength(); i++) {
            Node nodeItem = attributes.item(i);
            if ("xmlns".equals(nodeItem.getPrefix()) || (nodeItem.getPrefix() == null && "xmlns".equals(nodeItem.getNodeName()))) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(nodeItem.getNodeName());
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                attributes.removeNamedItem((String) it.next());
            }
        }
        if (attributes.getLength() > 3) {
            j(l0qVar, n0qVar, node, z);
            return;
        }
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            Node nodeItem2 = attributes.item(i2);
            String localName = nodeItem2.getLocalName();
            String namespaceURI = nodeItem2.getNamespaceURI();
            String nodeValue = nodeItem2.getNodeValue();
            if (!"xml:lang".equals(nodeItem2.getNodeName()) || ("ID".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI))) {
                if ("datatype".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                    k(l0qVar, n0qVar, node, z);
                    return;
                }
                if (!"parseType".equals(localName) || !"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                    j(l0qVar, n0qVar, node, z);
                    return;
                }
                if ("Literal".equals(nodeValue)) {
                    p();
                    return;
                }
                if ("Resource".equals(nodeValue)) {
                    r(l0qVar, n0qVar, node, z);
                    return;
                } else if ("Collection".equals(nodeValue)) {
                    o();
                    return;
                } else {
                    q();
                    return;
                }
            }
        }
        if (!node.hasChildNodes()) {
            j(l0qVar, n0qVar, node, z);
            return;
        }
        for (int i3 = 0; i3 < node.getChildNodes().getLength(); i3++) {
            if (node.getChildNodes().item(i3).getNodeType() != 3) {
                v(l0qVar, n0qVar, node, z);
                return;
            }
        }
        k(l0qVar, n0qVar, node, z);
    }

    public static void t(l0q l0qVar, n0q n0qVar, Node node, boolean z) throws XMPException, DOMException {
        for (int i = 0; i < node.getChildNodes().getLength(); i++) {
            Node nodeItem = node.getChildNodes().item(i);
            if (!h(nodeItem)) {
                if (nodeItem.getNodeType() != 1) {
                    throw new XMPException("Expected property element node not found", 202);
                }
                s(l0qVar, n0qVar, nodeItem, z);
            }
        }
    }

    public static void u(l0q l0qVar, Node node) throws XMPException, DOMException {
        if (!node.hasAttributes()) {
            throw new XMPException("Invalid attributes of rdf:RDF element", 202);
        }
        n(l0qVar, l0qVar.c(), node);
    }

    public static void v(l0q l0qVar, n0q n0qVar, Node node, boolean z) throws XMPException {
        if (z && "iX:changes".equals(node.getNodeName())) {
            return;
        }
        n0q n0qVarA = a(l0qVar, n0qVar, node, "", z);
        for (int i = 0; i < node.getAttributes().getLength(); i++) {
            Node nodeItem = node.getAttributes().item(i);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                String localName = nodeItem.getLocalName();
                String namespaceURI = nodeItem.getNamespaceURI();
                if ("xml:lang".equals(nodeItem.getNodeName())) {
                    b(n0qVarA, "xml:lang", nodeItem.getNodeValue());
                } else if (!"ID".equals(localName) || !"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                    throw new XMPException("Invalid attribute for resource property element", 202);
                }
            }
        }
        boolean z2 = false;
        for (int i2 = 0; i2 < node.getChildNodes().getLength(); i2++) {
            Node nodeItem2 = node.getChildNodes().item(i2);
            if (!h(nodeItem2)) {
                if (nodeItem2.getNodeType() != 1 || z2) {
                    if (!z2) {
                        throw new XMPException("Children of resource property element must be XML elements", 202);
                    }
                    throw new XMPException("Invalid child of resource property element", 202);
                }
                boolean zEquals = "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(nodeItem2.getNamespaceURI());
                String localName2 = nodeItem2.getLocalName();
                if (zEquals && "Bag".equals(localName2)) {
                    n0qVarA.C().s(true);
                } else if (zEquals && "Seq".equals(localName2)) {
                    n0qVarA.C().s(true).v(true);
                } else if (zEquals && "Alt".equals(localName2)) {
                    n0qVarA.C().s(true).v(true).u(true);
                } else {
                    n0qVarA.C().B(true);
                    if (!zEquals && !"Description".equals(localName2)) {
                        String namespaceURI2 = nodeItem2.getNamespaceURI();
                        if (namespaceURI2 == null) {
                            throw new XMPException("All XML elements must be in a namespace", 203);
                        }
                        b(n0qVarA, "rdf:type", namespaceURI2 + AbstractJsonLexerKt.COLON + localName2);
                    }
                }
                l(l0qVar, n0qVarA, nodeItem2, false);
                if (n0qVarA.u()) {
                    c(n0qVarA);
                } else if (n0qVarA.C().k()) {
                    o0q.d(n0qVarA);
                }
                z2 = true;
            }
        }
        if (!z2) {
            throw new XMPException("Missing child of resource property element", 202);
        }
    }
}
