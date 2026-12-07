package com.oplus.aiunit.vision;

import com.heytap.accessory.utils.ResourceParserException;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.watch.oafagent.R$xml;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class y6h {
    public static final y6h c = new y6h();
    public final dn0<ut9, tt9> a;
    public final dn0<dd7, cd7> b;

    public y6h() {
        dn0<ut9, tt9> dn0Var = new dn0<>();
        this.a = dn0Var;
        dn0<dd7, cd7> dn0Var2 = new dn0<>();
        this.b = dn0Var2;
        aad.b(dn0Var, dn0Var2);
    }

    public static y6h d() {
        return c;
    }

    public void a(PrintWriter printWriter, String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            printWriter.println("OLink -> Oaf:");
            for (Map.Entry<ut9, ArrayList<tt9>> entry : this.a.b().entrySet()) {
                printWriter.println("  " + entry.getKey() + " --> " + entry.getValue());
            }
            printWriter.println("FOLink -> FOaf:");
            for (Map.Entry<dd7, ArrayList<cd7>> entry2 : this.b.b().entrySet()) {
                printWriter.println("  " + entry2.getKey() + " --> " + entry2.getValue());
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            aad.c(map, map2);
            printWriter.println("IOaf -> IOlink:");
            for (Map.Entry entry3 : map.entrySet()) {
                printWriter.println("  " + entry3.getKey() + " --> " + entry3.getValue());
            }
            printWriter.println("FOaf -> FOlink:");
            for (Map.Entry entry4 : map2.entrySet()) {
                printWriter.println("  " + entry4.getKey() + " --> " + entry4.getValue());
            }
            List<zv> listA = aad.a();
            printWriter.println("allAgentInfo:");
            Iterator<zv> it = listA.iterator();
            while (it.hasNext()) {
                printWriter.println("  " + it.next());
            }
        }
    }

    public byte[] b() throws ResourceParserException {
        return i(R$xml.accessoryservices);
    }

    public byte[] c() throws ResourceParserException {
        return i(R$xml.accessoryservicesslave);
    }

    public List<cd7> e(int i, String str) {
        ArrayList<cd7> arrayListA = this.b.a(dd7.a(i, null));
        if (arrayListA == null) {
            return null;
        }
        return new ArrayList(arrayListA);
    }

    public List<cd7> f(int i, String str) {
        ArrayList<cd7> arrayListA = this.b.a(dd7.a(i, str));
        if (arrayListA == null) {
            return null;
        }
        return new ArrayList(arrayListA);
    }

    public List<tt9> g(int i, int i2) {
        ArrayList<tt9> arrayListA = this.a.a(ut9.a(i, "?", 0));
        if (arrayListA == null) {
            return null;
        }
        return new ArrayList(arrayListA);
    }

    public List<tt9> h(int i, int i2) {
        ArrayList<tt9> arrayListA = this.a.a(ut9.a(i, String.valueOf(i2), 0));
        if (arrayListA == null) {
            return null;
        }
        return new ArrayList(arrayListA);
    }

    public final byte[] i(int i) throws ResourceParserException {
        return XmlReader.preProcessXml(jf8.a().getResources().getXml(i));
    }
}
