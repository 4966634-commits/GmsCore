package com.heytap.accessory.base.database;

import android.text.TextUtils;
import android.util.Pair;
import com.heytap.accessory.utils.HexUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class i {
    public f a;

    public static class b {
        public static final i a = new i();
    }

    public static i a() {
        return b.a;
    }

    public List<h> b(String str) {
        if (str == null) {
            return new ArrayList();
        }
        String strC = c(str);
        if (strC == null) {
            return new ArrayList();
        }
        List<h> listA = this.a.a(strC);
        if (listA == null) {
            return new ArrayList();
        }
        Iterator<h> it = listA.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return listA;
    }

    public long c(h hVar) {
        if (hVar == null) {
            return 0L;
        }
        b(hVar);
        return this.a.a(hVar);
    }

    public int d(h hVar) {
        if (hVar == null) {
            return 0;
        }
        b(hVar);
        return this.a.a(hVar);
    }

    public i() {
        this.a = AccessoryDatabase.d().c();
    }

    public List<h> a(String str, int i, int i2) {
        if (str == null) {
            return new ArrayList();
        }
        String strC = c(str);
        if (strC == null) {
            return new ArrayList();
        }
        List<h> listA = this.a.a(strC, i, i2);
        if (listA == null) {
            return new ArrayList();
        }
        Iterator<h> it = listA.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return listA;
    }

    public final String c(String str) {
        byte[] bArrB;
        if (TextUtils.isEmpty(str) || (bArrB = com.heytap.accessory.security.e.b(str.getBytes())) == null) {
            return null;
        }
        return HexUtils.byteArrayToHexStr(bArrB);
    }

    public final void b(h hVar) {
        if (TextUtils.isEmpty(hVar.g())) {
            return;
        }
        Pair<String, String> pairA = a(hVar.g());
        if (pairA != null) {
            hVar.d((String) pairA.first);
            hVar.b((String) pairA.second);
        }
        String strC = c(hVar.g());
        if (strC != null) {
            hVar.c(strC);
        }
    }

    public final void a(h hVar) {
        String strA;
        if (TextUtils.isEmpty(hVar.f()) || TextUtils.isEmpty(hVar.c()) || (strA = a(hVar.f(), hVar.c())) == null) {
            return;
        }
        hVar.e(strA);
    }

    public final String a(String str, String str2) {
        byte[] bArrA;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (bArrA = com.heytap.accessory.security.e.a(str, HexUtils.hexStrToByteArray(str2))) == null) {
            return null;
        }
        return new String(bArrA);
    }

    public final Pair<String, String> a(String str) {
        Pair<String, byte[]> pairA;
        if (TextUtils.isEmpty(str) || (pairA = com.heytap.accessory.security.e.a(str.getBytes())) == null) {
            return null;
        }
        return new Pair<>((String) pairA.first, HexUtils.byteArrayToHexStr((byte[]) pairA.second));
    }
}
