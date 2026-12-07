package com.oplus.aiunit.vision;

import com.heytap.health.base.track.NxTrackHelper;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class qqc {
    public static volatile boolean a = false;
    public static List<Map<String, Object>> b = new ArrayList();
    public static String c = c0f.a();

    @NotNull
    public static a d;

    public interface a {
        void a();

        void b(String str);

        void c(String str, String str2, Map<String, Object> map);

        void d();

        void init();
    }

    public static class b {
        public HashMap<String, Object> a = new HashMap<>();
        public Object b;

        public b(Object obj) {
            this.b = obj;
        }

        public b a(String str, Object obj) {
            this.a.put(str, obj);
            return this;
        }

        public void b() {
            qqc.l(this.b, this.a);
        }

        public void c(String str, Object obj) {
            this.a.put(str, obj);
            b();
        }
    }

    public static void a(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (map.get("pageid") == null) {
            map.put("pageid", NxTrackHelper.h());
        }
        if (map.get("referer") == null) {
            map.put("referer", NxTrackHelper.p());
        }
    }

    public static void b() {
        if (d == null) {
            f2b.o("NearxTrackUtil", "NearxTrackUtil.init fail no sITrackApi");
            return;
        }
        f2b.o("NearxTrackUtil", "init " + a);
        if (a) {
            return;
        }
        d.init();
        a = true;
        j().c("process", c0f.a());
    }

    public static void c(@NotNull a aVar) {
        d = aVar;
    }

    public static void d(String str) {
        f2b.c("NearxTrackUtil", str);
    }

    public static String e(Map<String, Object> map) {
        if (map == null) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("map = { ");
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry != null) {
                stringBuffer.append(entry.getKey());
                stringBuffer.append(" : ");
                stringBuffer.append(entry.getValue());
                stringBuffer.append("  ");
            }
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public static b f() {
        return new b(2002);
    }

    public static b g() {
        return new b(2001);
    }

    public static b h() {
        return new b(2000);
    }

    public static b i() {
        return new b(2004);
    }

    public static b j() {
        return new b("1005");
    }

    public static synchronized void k(String str, String str2, Map<String, Object> map) {
        a aVar;
        f2b.c("NearxTrackUtil", c + " eventGroup = " + str + ",eventId = " + str2 + Consistents.CONTACT_DOS + e(map));
        if (!a) {
            map.put("CACHE_GROUP", str);
            map.put("CACHE_EVID", str2);
            b.add(map);
            f2b.o("NearxTrackUtil", "NearxTrackHelper not init keep " + b.size());
            return;
        }
        if (!b.isEmpty()) {
            f2b.o("NearxTrackUtil", "NearxTrackHelper commit task before init " + b.size());
            for (Map<String, Object> map2 : b) {
                d.c(Objects.toString(map2.remove("CACHE_GROUP")), Objects.toString(map2.remove("CACHE_EVID")), map2);
            }
            b.clear();
        }
        if (a && (aVar = d) != null) {
            aVar.c(str, str2, map);
        }
    }

    public static void l(Object obj, Map<String, Object> map) {
        m("20267", Objects.toString(obj), map);
    }

    public static void m(String str, String str2, Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        a(map);
        k(str, str2, map);
    }

    public static void n(String str) {
        a aVar;
        if (!a || (aVar = d) == null) {
            return;
        }
        aVar.b(str);
    }

    public static void o() {
        a aVar;
        if (!a || (aVar = d) == null) {
            return;
        }
        aVar.a();
    }

    public static void p() {
        a aVar;
        if (!a || (aVar = d) == null) {
            return;
        }
        aVar.d();
    }
}
