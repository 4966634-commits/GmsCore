package com.oplus.aiunit.vision;

import com.oplus.epona.provider.ProviderInfo;
import com.oplus.epona.provider.ProviderMethodInfo;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class n3f implements xwg {
    public final ConcurrentHashMap<String, ym6> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, ProviderInfo> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> c = new ConcurrentHashMap<>();

    @Override // com.oplus.aiunit.vision.xwg
    public ym6 a(String str) {
        return this.a.get(str);
    }

    @Override // com.oplus.aiunit.vision.xwg
    public ProviderInfo b(String str) {
        return this.b.get(str);
    }

    @Override // com.oplus.aiunit.vision.xwg
    public void c(PrintWriter printWriter) throws NoSuchFieldException, SecurityException {
        printWriter.println("---------start dump epona register info---------");
        e(printWriter);
        f(printWriter);
        printWriter.println("-------------------- end -----------------------");
    }

    public final Map<String, ProviderMethodInfo> d(ProviderInfo providerInfo) throws NoSuchFieldException, SecurityException {
        if (providerInfo == null) {
            return null;
        }
        try {
            Field declaredField = providerInfo.getClass().getDeclaredField("mMethods");
            declaredField.setAccessible(true);
            return (Map) declaredField.get(providerInfo);
        } catch (Exception e) {
            s2b.d("Epona->ProviderRepo", e.toString(), new Object[0]);
            return null;
        }
    }

    public final void e(PrintWriter printWriter) {
        if (this.a.isEmpty()) {
            printWriter.println("Dynamic register provider is empty\n");
            return;
        }
        printWriter.println("dynamic:");
        for (Map.Entry<String, ym6> entry : this.a.entrySet()) {
            if (entry.getValue().getName() != null) {
                printWriter.println(entry.getValue().getName());
            }
        }
        printWriter.println("");
    }

    public final void f(PrintWriter printWriter) throws NoSuchFieldException, SecurityException {
        if (this.b.isEmpty()) {
            printWriter.println("Auto register provider is empty\n");
            return;
        }
        printWriter.println("static:");
        Iterator<Map.Entry<String, ProviderInfo>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            ProviderInfo value = it.next().getValue();
            String name = value.getName();
            if (name != null) {
                printWriter.println(name + " : ");
            }
            Map<String, ProviderMethodInfo> mapD = d(value);
            if (mapD != null) {
                for (Map.Entry<String, ProviderMethodInfo> entry : mapD.entrySet()) {
                    if (entry != null) {
                        printWriter.println("    -> " + entry.getValue().getMethodName());
                    }
                }
            }
            printWriter.println("");
        }
    }
}
