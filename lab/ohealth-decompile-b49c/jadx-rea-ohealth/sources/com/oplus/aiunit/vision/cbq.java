package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.oplus.aiunit.vision.ebq;
import com.oplus.aiunit.vision.ibq;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes6.dex */
public class cbq {
    public static cbq c;
    public HashMap<String, gbq> a;
    public boolean b = false;

    public cbq() {
        this.a = null;
        this.a = new HashMap<>();
    }

    public static cbq a() {
        if (c == null) {
            synchronized (cbq.class) {
                try {
                    if (c == null) {
                        c = new cbq();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String b(Context context, String str) {
        String strC;
        gbq gbqVar;
        char c2;
        try {
            strC = abq.c(context, str, this.a);
            if (strC.equals("") || strC == "") {
                strC = this.b ? ebq.b.a.a(context, str) : ibq.b.a.a(context, str);
                long jCurrentTimeMillis = System.currentTimeMillis() + abq.k(str);
                if (strC.equals("") || strC == "") {
                    gbqVar = null;
                } else if (this.a.containsKey(str)) {
                    gbqVar = this.a.get(str);
                    gbqVar.a = strC;
                    gbqVar.b = jCurrentTimeMillis;
                } else {
                    gbqVar = new gbq(strC, jCurrentTimeMillis);
                    this.a.put(str, gbqVar);
                }
                switch (str.hashCode()) {
                    case 2015626:
                        if (!str.equals("APID")) {
                            c2 = 65535;
                            break;
                        } else {
                            c2 = 5;
                            break;
                        }
                    case 2020431:
                        if (str.equals("AUID")) {
                            c2 = 4;
                            break;
                        }
                        break;
                    case 2109804:
                        if (str.equals("DUID")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 2199177:
                        if (str.equals("GUID")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case 2437505:
                        if (str.equals("OUID")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 572132464:
                        if (str.equals("OUID_STATUS")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                if (c2 == 0) {
                    abq.e(context, gbqVar, "GUID");
                    c(context, "APID");
                    c(context, "OUID");
                    c(context, "AUID");
                    c(context, "OUID_STATUS");
                } else if (c2 == 1) {
                    c(context, "GUID");
                    c(context, "APID");
                    c(context, "OUID");
                    c(context, "AUID");
                } else if (c2 == 2) {
                    c(context, "GUID");
                    c(context, "APID");
                    c(context, "OUID_STATUS");
                    c(context, "AUID");
                } else if (c2 == 3) {
                    abq.e(context, gbqVar, "DUID");
                    c(context, "GUID");
                    c(context, "APID");
                    c(context, "OUID");
                    c(context, "OUID_STATUS");
                    c(context, "AUID");
                } else if (c2 == 4) {
                    abq.e(context, gbqVar, "AUID");
                    c(context, "GUID");
                    c(context, "APID");
                    c(context, "OUID");
                    c(context, "OUID_STATUS");
                } else if (c2 == 5) {
                    abq.e(context, gbqVar, "APID");
                    c(context, "GUID");
                    c(context, "AUID");
                    c(context, "OUID");
                    c(context, "OUID_STATUS");
                }
                if (this.b) {
                    ebq.b.a.b(context);
                } else {
                    ibq ibqVar = ibq.b.a;
                    synchronized (ibqVar) {
                        try {
                            if (ibqVar.a != null) {
                                hbq.a("2019");
                                context.unbindService(ibqVar.e);
                                ibqVar.a = null;
                            }
                        } catch (Exception unused) {
                            Log.e("IDHelper", "1010");
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return strC;
    }

    public void c(Context context, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        if (this.a.containsKey(str)) {
            gbq gbqVar = this.a.get(str);
            if (gbqVar.a(str)) {
                return;
            }
            String strA = this.b ? ebq.b.a.a(context, str) : ibq.b.a.a(context, str);
            long jCurrentTimeMillis = System.currentTimeMillis() + abq.k(str);
            if (strA.equals("") || strA == "") {
                return;
            }
            gbqVar.a = strA;
            gbqVar.b = jCurrentTimeMillis;
            abq.e(context, gbqVar, str);
            return;
        }
        if (str.equals("OUID") || str.equals("OUID_STATUS") || str == "OUID" || str == "OUID_STATUS") {
            String strA2 = this.b ? ebq.b.a.a(context, str) : ibq.b.a.a(context, str);
            long jCurrentTimeMillis2 = System.currentTimeMillis() + SDKConfig.ACCOUNT_INTERVAL_TIME;
            if (strA2.equals("") || strA2 == "") {
                return;
            }
            this.a.put(str, new gbq(strA2, jCurrentTimeMillis2));
        }
    }
}
