package com.oplus.aiunit.vision;

import com.opos.process.bridge.provider.ProcessBridgeLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes12.dex */
public class jze {
    public static final jze g = new jze();
    public List<r2i> a = new CopyOnWriteArrayList();
    public List<r2i> b = new CopyOnWriteArrayList();
    public List<t2i> c = new CopyOnWriteArrayList();
    public final Map<String, List<n17>> d = new ConcurrentHashMap();
    public List<n17> e = Collections.synchronizedList(new ArrayList());
    public List<Object> f = Collections.synchronizedList(new ArrayList());

    public static jze a() {
        return g;
    }

    public List<r2i> b() {
        ProcessBridgeLog.d("ProcessBridgeServer", "getPreLinkInterceptors:");
        return this.a;
    }

    public List<r2i> c() {
        ProcessBridgeLog.d("ProcessBridgeServer", "getServerInterceptors:");
        return this.b;
    }

    public List<t2i> d() {
        ProcessBridgeLog.d("ProcessBridgeServer", "getServerMethodInterceptors:");
        return this.c;
    }

    public void e(String str, String str2, int i, String str3) {
        ProcessBridgeLog.d("ProcessBridgeServer", "handleException:" + str + "-" + str2 + "-" + i + "-" + str3);
        List<n17> list = this.d.get(str);
        if (list != null && list.size() > 0) {
            for (n17 n17Var : list) {
                ProcessBridgeLog.d("ProcessBridgeServer", "ExceptionHandler for moduleName:" + str + " --- " + n17Var.getClass().getName());
                n17Var.a(str2, i, str3);
            }
        }
        if (this.e.size() > 0) {
            for (n17 n17Var2 : this.e) {
                ProcessBridgeLog.d("ProcessBridgeServer", "Global ExceptionHandler:" + n17Var2.getClass().getName());
                n17Var2.a(str2, i, str3);
            }
        }
    }
}
