package com.heytap.accessory.misc.utils;

import android.content.SharedPreferences;
import com.heytap.accessory.sdp.endpoint.d;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class e {
    public static final String a = "e";
    public static Map<String, d.a> b = new ConcurrentHashMap();

    public static void a(com.heytap.accessory.base.bean.b bVar, d.a aVar) throws NumberFormatException {
        if (aVar == null) {
            com.heytap.accessory.base.logging.a.e(a, "NULL peerParams received! ");
        } else {
            if (aVar.a() == null) {
                com.heytap.accessory.base.logging.a.e(a, "Invalid peerId received! ");
                return;
            }
            String strA = a(bVar.d(), bVar.h(), bVar.F());
            a(strA, aVar);
            b.put(strA, aVar);
        }
    }

    public static void b() {
        b = a();
    }

    public static d.a b(String str, int i, int i2) {
        return b.get(a(str, i, i2));
    }

    public static void a(String str, d.a aVar) throws NumberFormatException {
        String strA;
        SharedPreferences sharedPreferences;
        int i;
        int i2;
        if (PlatformUtils.getContext() != null && aVar != null) {
            int i3 = 0;
            SharedPreferences sharedPreferences2 = PlatformUtils.getSharedPreferences(PlatformUtils.ACCESSORY_PREFS, 0);
            String string = sharedPreferences2.getString("PeerIdStringMap", null);
            HashMap map = new HashMap();
            if (string != null) {
                String[] strArrSplit = string.split("/");
                int length = strArrSplit.length;
                int i4 = 0;
                while (i4 < length) {
                    String[] strArrSplit2 = strArrSplit[i4].split(";");
                    if (strArrSplit2.length == 3) {
                        String[] strArrSplit3 = strArrSplit2[i3].split("_");
                        if (strArrSplit3.length <= 0) {
                            com.heytap.accessory.base.logging.a.e(a, "cachePeerParams invalid!");
                            return;
                        }
                        String str2 = strArrSplit3[i3];
                        String str3 = a;
                        i = i3;
                        StringBuilder sb = new StringBuilder();
                        sharedPreferences = sharedPreferences2;
                        sb.append("cache PeerParams <address: ");
                        sb.append(PlatformUtils.getAddrforLog(str2));
                        sb.append(", PeerVersion: ");
                        sb.append(strArrSplit2[2]);
                        sb.append(">");
                        com.heytap.accessory.base.logging.a.c(str3, sb.toString());
                        try {
                            i2 = Integer.parseInt(strArrSplit2[2]);
                        } catch (NumberFormatException unused) {
                            com.heytap.accessory.base.logging.a.e(a, "params error:" + strArrSplit2[2]);
                            i2 = i;
                        }
                        map.put(strArrSplit2[i], new d.a(strArrSplit2[1], i2));
                    } else {
                        sharedPreferences = sharedPreferences2;
                        i = i3;
                    }
                    i4++;
                    i3 = i;
                    sharedPreferences2 = sharedPreferences;
                }
            }
            SharedPreferences sharedPreferences3 = sharedPreferences2;
            int i5 = i3;
            String strA2 = aVar.a();
            String strValueOf = String.valueOf(aVar.b());
            d.a aVar2 = (d.a) map.get(str);
            if (aVar2 == null || (strA = aVar2.a()) == null || !strA.equalsIgnoreCase(strA2)) {
                map.put(str, aVar);
            }
            SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
            StringBuilder sbA = com.heytap.accessory.base.objectpool.a.a();
            for (Map.Entry entry : map.entrySet()) {
                sbA.append((String) entry.getKey());
                sbA.append(";");
                sbA.append(((d.a) entry.getValue()).a());
                sbA.append(";");
                sbA.append(((d.a) entry.getValue()).b());
                sbA.append("/");
            }
            editorEdit.putString("PeerIdStringMap", sbA.toString());
            String[] strArrSplit4 = str.split("_");
            if (strArrSplit4.length <= 0) {
                return;
            }
            String str4 = strArrSplit4[i5];
            if (editorEdit.commit()) {
                com.heytap.accessory.base.logging.a.c(a, "PeerId cached successfully: <" + PlatformUtils.getAddrforLog(str4) + "; " + strValueOf + ">");
            } else {
                com.heytap.accessory.base.logging.a.e(a, "Failed to cache the peerId <" + PlatformUtils.getAddrforLog(str4) + "; " + strValueOf + "> !!!");
            }
            com.heytap.accessory.base.logging.a.c(a, "Num of Cached PeerId: " + map.size());
            com.heytap.accessory.base.objectpool.a.a(sbA);
            return;
        }
        com.heytap.accessory.base.logging.a.e(a, "Failed to cache the peer parameters! Context/PeerParams not assigned!");
    }

    public static HashMap<String, d.a> a() throws NumberFormatException {
        int i;
        if (PlatformUtils.getContext() == null) {
            com.heytap.accessory.base.logging.a.e(a, "Failed to get cached peer ids! Context not assigned!");
            return null;
        }
        String string = PlatformUtils.getSharedPreferences(PlatformUtils.ACCESSORY_PREFS, 0).getString("PeerIdStringMap", null);
        HashMap<String, d.a> map = new HashMap<>();
        if (string == null) {
            com.heytap.accessory.base.logging.a.e(a, "No cached Peer Ids found!");
        } else {
            for (String str : string.split("/")) {
                String[] strArrSplit = str.split(";");
                if (strArrSplit.length == 3) {
                    String[] strArrSplit2 = strArrSplit[0].split("_");
                    if (strArrSplit2.length <= 0) {
                        com.heytap.accessory.base.logging.a.e(a, "peerParams error");
                        return map;
                    }
                    com.heytap.accessory.base.logging.a.c(a, "Loaded PeerParams <address: " + PlatformUtils.getAddrforLog(strArrSplit2[0]) + ", PeerVersion: " + strArrSplit[2] + ">");
                    try {
                        i = Integer.parseInt(strArrSplit[2]);
                    } catch (NumberFormatException unused) {
                        com.heytap.accessory.base.logging.a.e(a, "params error:" + strArrSplit[2]);
                        i = 0;
                    }
                    map.put(strArrSplit[0], new d.a(strArrSplit[1], i));
                }
            }
            com.heytap.accessory.base.logging.a.c(a, "Num of Cached PeerId: " + map.size());
        }
        return map;
    }

    public static String a(String str, int i, int i2) {
        return g.c(str) + "_" + i + "_" + i2;
    }
}
