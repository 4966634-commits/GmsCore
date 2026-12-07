package com.oplus.aiunit.vision;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.threeten.bp.zone.ZoneRules;
import org.threeten.bp.zone.ZoneRulesException;

/* loaded from: classes6.dex */
public abstract class a2q {
    public static final CopyOnWriteArrayList<a2q> a = new CopyOnWriteArrayList<>();
    public static final ConcurrentMap<String, a2q> b = new ConcurrentHashMap(512, 0.75f, 2);

    static {
        z1q.a();
    }

    public static Set<String> a() {
        return Collections.unmodifiableSet(b.keySet());
    }

    public static a2q b(String str) {
        ConcurrentMap<String, a2q> concurrentMap = b;
        a2q a2qVar = concurrentMap.get(str);
        if (a2qVar != null) {
            return a2qVar;
        }
        if (concurrentMap.isEmpty()) {
            throw new ZoneRulesException("No time-zone data files registered");
        }
        throw new ZoneRulesException("Unknown time-zone ID: " + str);
    }

    public static ZoneRules c(String str, boolean z) {
        oha.i(str, "zoneId");
        return b(str).d(str, z);
    }

    public static void f(a2q a2qVar) {
        oha.i(a2qVar, "provider");
        g(a2qVar);
        a.add(a2qVar);
    }

    public static void g(a2q a2qVar) {
        for (String str : a2qVar.e()) {
            oha.i(str, "zoneId");
            if (b.putIfAbsent(str, a2qVar) != null) {
                throw new ZoneRulesException("Unable to register zone as one already registered with that ID: " + str + ", currently loading from provider: " + a2qVar);
            }
        }
    }

    public abstract ZoneRules d(String str, boolean z);

    public abstract Set<String> e();
}
