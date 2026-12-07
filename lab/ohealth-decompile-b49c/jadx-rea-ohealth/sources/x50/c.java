package x50;

import android.content.Context;
import com.oplus.aiunit.vision.abq;
import com.oplus.aiunit.vision.dbq;
import com.oplus.aiunit.vision.gbq;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes12.dex */
public class c {
    public static c b;
    public HashMap<String, gbq> a;

    public c() {
        this.a = null;
        this.a = new HashMap<>();
    }

    public static c a() {
        if (b == null) {
            synchronized (c.class) {
                try {
                    if (b == null) {
                        b = new c();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String b(Context context, String str) {
        String strC;
        gbq gbqVar;
        char c;
        try {
            strC = abq.c(context, str, this.a);
            if (strC.equals("") || strC == "") {
                dbq dbqVar = dbq.b.a;
                String strC2 = dbqVar.c(context, str);
                long jCurrentTimeMillis = System.currentTimeMillis() + abq.k(str);
                if (strC2.equals("") || strC2 == "") {
                    gbqVar = null;
                } else if (this.a.containsKey(str)) {
                    gbqVar = this.a.get(str);
                    gbqVar.a = strC2;
                    gbqVar.b = jCurrentTimeMillis;
                } else {
                    gbqVar = new gbq(strC2, jCurrentTimeMillis);
                    this.a.put(str, gbqVar);
                }
                switch (str.hashCode()) {
                    case 2015626:
                        if (!str.equals("APID")) {
                            c = 65535;
                            break;
                        } else {
                            c = 5;
                            break;
                        }
                    case 2020431:
                        if (str.equals("AUID")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 2109804:
                        if (str.equals("DUID")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 2199177:
                        if (str.equals("GUID")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 2437505:
                        if (str.equals("OUID")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 572132464:
                        if (str.equals("OUID_STATUS")) {
                            c = 1;
                            break;
                        }
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c == 0) {
                    abq.e(context, gbqVar, "GUID");
                    c(context, "APID");
                    c(context, "OUID");
                    c(context, "AUID");
                    c(context, "OUID_STATUS");
                } else if (c == 1) {
                    c(context, "GUID");
                    c(context, "APID");
                    c(context, "OUID");
                    c(context, "AUID");
                } else if (c == 2) {
                    c(context, "GUID");
                    c(context, "APID");
                    c(context, "OUID_STATUS");
                    c(context, "AUID");
                } else if (c == 3) {
                    abq.e(context, gbqVar, "DUID");
                    c(context, "GUID");
                    c(context, "APID");
                    c(context, "OUID");
                    c(context, "OUID_STATUS");
                    c(context, "AUID");
                } else if (c == 4) {
                    abq.e(context, gbqVar, "AUID");
                    c(context, "GUID");
                    c(context, "APID");
                    c(context, "OUID");
                    c(context, "OUID_STATUS");
                } else if (c == 5) {
                    abq.e(context, gbqVar, "APID");
                    c(context, "GUID");
                    c(context, "AUID");
                    c(context, "OUID");
                    c(context, "OUID_STATUS");
                }
                dbqVar.b(context);
                strC = strC2;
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
            String strC = dbq.b.a.c(context, str);
            long jCurrentTimeMillis = System.currentTimeMillis() + abq.k(str);
            if (strC.equals("") || strC == "") {
                return;
            }
            gbqVar.a = strC;
            gbqVar.b = jCurrentTimeMillis;
            abq.e(context, gbqVar, str);
            return;
        }
        if (str.equals("OUID") || str.equals("OUID_STATUS") || str == "OUID" || str == "OUID_STATUS") {
            String strC2 = dbq.b.a.c(context, str);
            long jCurrentTimeMillis2 = System.currentTimeMillis() + SDKConfig.ACCOUNT_INTERVAL_TIME;
            if (strC2.equals("") || strC2 == "") {
                return;
            }
            this.a.put(str, new gbq(strC2, jCurrentTimeMillis2));
        }
    }
}
