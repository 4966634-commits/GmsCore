package io.grpc.internal;

import androidx.core.app.NotificationCompat;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.common.base.VerifyException;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.obo;
import com.oplus.aiunit.vision.pxa;
import com.oplus.aiunit.vision.qxa;
import com.oplus.aiunit.vision.via;
import io.grpc.Status;
import io.grpc.internal.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class a0 {

    public static final class a {
        public final String a;
        public final Map<String, ?> b;

        public a(String str, Map<String, ?> map) {
            this.a = (String) jse.t(str, "policyName");
            this.b = (Map) jse.t(map, "rawConfigValue");
        }

        public String a() {
            return this.a;
        }

        public Map<String, ?> b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b.equals(aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return jcd.b(this.a, this.b);
        }

        public String toString() {
            return com.google.common.base.a.c(this).d("policyName", this.a).d("rawConfigValue", this.b).toString();
        }
    }

    public static final class b {
        public final pxa a;
        public final Object b;

        public b(pxa pxaVar, Object obj) {
            this.a = (pxa) jse.t(pxaVar, "provider");
            this.b = obj;
        }

        public Object a() {
            return this.b;
        }

        public pxa b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (jcd.a(this.a, bVar.a) && jcd.a(this.b, bVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return jcd.b(this.a, this.b);
        }

        public String toString() {
            return com.google.common.base.a.c(this).d("provider", this.a).d(DBTableConstants.BreathRateTable.CONFIG, this.b).toString();
        }
    }

    public static List<a> A(List<Map<String, ?>> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map<String, ?>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(z(it.next()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static Double a(Map<String, ?> map) {
        return via.h(map, "backoffMultiplier");
    }

    public static Map<String, ?> b(Map<String, ?> map) {
        if (map == null) {
            return null;
        }
        return via.j(map, "healthCheckConfig");
    }

    public static Long c(Map<String, ?> map) {
        return via.l(map, "hedgingDelay");
    }

    public static Map<String, ?> d(Map<String, ?> map) {
        return via.j(map, "hedgingPolicy");
    }

    public static Long e(Map<String, ?> map) {
        return via.l(map, "initialBackoff");
    }

    public static Set<Status.Code> f(Map<String, ?> map, String str) {
        List<?> listE = via.e(map, str);
        if (listE == null) {
            return null;
        }
        return u(listE);
    }

    public static List<Map<String, ?>> g(Map<String, ?> map) {
        String strK;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            arrayList.addAll(via.f(map, "loadBalancingConfig"));
        }
        if (arrayList.isEmpty() && (strK = via.k(map, "loadBalancingPolicy")) != null) {
            arrayList.add(Collections.singletonMap(strK.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static Integer h(Map<String, ?> map) {
        return via.i(map, "maxAttempts");
    }

    public static Integer i(Map<String, ?> map) {
        return via.i(map, "maxAttempts");
    }

    public static Long j(Map<String, ?> map) {
        return via.l(map, "maxBackoff");
    }

    public static Integer k(Map<String, ?> map) {
        return via.i(map, "maxRequestMessageBytes");
    }

    public static Integer l(Map<String, ?> map) {
        return via.i(map, "maxResponseMessageBytes");
    }

    public static List<Map<String, ?>> m(Map<String, ?> map) {
        return via.f(map, "methodConfig");
    }

    public static String n(Map<String, ?> map) {
        return via.k(map, HttpHeaders.METHOD);
    }

    public static List<Map<String, ?>> o(Map<String, ?> map) {
        return via.f(map, "name");
    }

    public static Set<Status.Code> p(Map<String, ?> map) {
        Set<Status.Code> setF = f(map, "nonFatalStatusCodes");
        if (setF == null) {
            return Collections.unmodifiableSet(EnumSet.noneOf(Status.Code.class));
        }
        obo.a(!setF.contains(Status.Code.OK), "%s must not contain OK", "nonFatalStatusCodes");
        return setF;
    }

    public static Long q(Map<String, ?> map) {
        return via.l(map, "perAttemptRecvTimeout");
    }

    public static Map<String, ?> r(Map<String, ?> map) {
        return via.j(map, "retryPolicy");
    }

    public static Set<Status.Code> s(Map<String, ?> map) {
        Set<Status.Code> setF = f(map, "retryableStatusCodes");
        obo.a(setF != null, "%s is required in retry policy", "retryableStatusCodes");
        obo.a(true ^ setF.contains(Status.Code.OK), "%s must not contain OK", "retryableStatusCodes");
        return setF;
    }

    public static String t(Map<String, ?> map) {
        return via.k(map, NotificationCompat.CATEGORY_SERVICE);
    }

    public static Set<Status.Code> u(List<?> list) {
        Status.Code codeValueOf;
        EnumSet enumSetNoneOf = EnumSet.noneOf(Status.Code.class);
        for (Object obj : list) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int iIntValue = d.intValue();
                obo.a(((double) iIntValue) == d.doubleValue(), "Status code %s is not integral", obj);
                codeValueOf = Status.i(iIntValue).n();
                obo.a(codeValueOf.value() == d.intValue(), "Status code %s is not valid", obj);
            } else {
                if (!(obj instanceof String)) {
                    throw new VerifyException("Can not convert status code " + obj + " to Status.Code, because its type is " + obj.getClass());
                }
                try {
                    codeValueOf = Status.Code.valueOf((String) obj);
                } catch (IllegalArgumentException e) {
                    throw new VerifyException("Status code " + obj + " is not valid", e);
                }
            }
            enumSetNoneOf.add(codeValueOf);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    public static y.d0 v(Map<String, ?> map) {
        Map<String, ?> mapJ;
        if (map == null || (mapJ = via.j(map, "retryThrottling")) == null) {
            return null;
        }
        float fFloatValue = via.h(mapJ, "maxTokens").floatValue();
        float fFloatValue2 = via.h(mapJ, "tokenRatio").floatValue();
        jse.z(fFloatValue > 0.0f, "maxToken should be greater than zero");
        jse.z(fFloatValue2 > 0.0f, "tokenRatio should be greater than zero");
        return new y.d0(fFloatValue, fFloatValue2);
    }

    public static Long w(Map<String, ?> map) {
        return via.l(map, "timeout");
    }

    public static Boolean x(Map<String, ?> map) {
        return via.d(map, "waitForReady");
    }

    public static kpc.c y(List<a> list, qxa qxaVar) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : list) {
            String strA = aVar.a();
            pxa pxaVarD = qxaVar.d(strA);
            if (pxaVarD != null) {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(a0.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                kpc.c cVarE = pxaVarD.e(aVar.b());
                return cVarE.d() != null ? cVarE : kpc.c.a(new b(pxaVarD, cVarE.c()));
            }
            arrayList.add(strA);
        }
        return kpc.c.b(Status.g.r("None of " + arrayList + " specified by Service Config are available."));
    }

    public static a z(Map<String, ?> map) {
        if (map.size() == 1) {
            String key = map.entrySet().iterator().next().getKey();
            return new a(key, via.j(map, key));
        }
        throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
    }
}
