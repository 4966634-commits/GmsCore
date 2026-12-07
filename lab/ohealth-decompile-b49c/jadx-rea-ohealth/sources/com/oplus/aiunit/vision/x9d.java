package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Base64;
import com.heytap.wearable.oaf.proto.OafRecorder$DeviceRecode;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class x9d {
    public final Context a;

    public x9d(Context context) {
        this.a = context.getApplicationContext();
    }

    public Map<String, w9d> a(u9d u9dVar, tlf tlfVar) {
        Map<String, ?> all = this.a.getSharedPreferences("bounded_oaf", 0).getAll();
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null && (value instanceof String)) {
                String strA = v.a(key);
                if (strA == null || !strA.startsWith("OAF_")) {
                    r6p.a("OafDeviceStorage", "readBoundPeerAccessoryFromSp: error key");
                } else {
                    String strA2 = v.a((String) value);
                    if (strA2 == null) {
                        r6p.a("OafDeviceStorage", "readBoundPeerAccessoryFromSp: error value");
                    } else {
                        byte[] bArrDecode = Base64.decode(strA2, 0);
                        if (bArrDecode == null) {
                            r6p.a("OafDeviceStorage", "readBoundPeerAccessoryFromSp: decode value error");
                        } else {
                            try {
                                String strReplace = strA.replace("OAF_", "");
                                map.put(strReplace, new w9d(strReplace, OafRecorder$DeviceRecode.parseFrom(bArrDecode).getNodeRecode().toBuilder(), tlfVar));
                                r6p.a("OafDeviceStorage", "readBoundPeerAccessoryFromSp: read " + d7b.a(strReplace));
                            } catch (Exception e) {
                                r6p.b("OafDeviceStorage", "readBoundPeerAccessoryFromSp: ex " + e);
                            }
                        }
                    }
                }
            }
        }
        r6p.a("OafDeviceStorage", "readBoundPeerAccessoryFromSp: " + map.size());
        return map;
    }

    public void b(String str) {
        r6p.d("OafDeviceStorage", "removeBoundedPeerAccessory: " + d7b.a(str));
        this.a.getSharedPreferences("bounded_oaf", 0).edit().remove(v.b("OAF_" + str)).apply();
    }

    public void c(w9d w9dVar) {
        d(w9dVar, false);
    }

    public void d(w9d w9dVar, boolean z) {
        if (w9dVar != null) {
            String strC = w9dVar.C();
            if (z || !w9dVar.Q()) {
                r6p.d("OafDeviceStorage", "updateAccessoryInfo: save accessory " + d7b.a(strC) + " force=" + z);
                String strEncodeToString = Base64.encodeToString(bcd.d(w9dVar.G()).toByteArray(), 0);
                StringBuilder sb = new StringBuilder();
                sb.append("OAF_");
                sb.append(strC);
                this.a.getSharedPreferences("bounded_oaf", 0).edit().putString(v.b(sb.toString()), v.b(strEncodeToString)).apply();
                w9dVar.T(true);
            }
        }
    }
}
