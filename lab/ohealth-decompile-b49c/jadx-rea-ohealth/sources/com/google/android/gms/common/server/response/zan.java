package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.wfq;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new wfq();
    final int zaa;
    private final HashMap zab;
    private final String zac;

    public zan(int i, ArrayList arrayList, String str) {
        this.zaa = i;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zal zalVar = (zal) arrayList.get(i2);
            String str2 = zalVar.zab;
            HashMap map2 = new HashMap();
            int size2 = ((ArrayList) ise.l(zalVar.zac)).size();
            for (int i3 = 0; i3 < size2; i3++) {
                zam zamVar = (zam) zalVar.zac.get(i3);
                map2.put(zamVar.zab, zamVar.zac);
            }
            map.put(str2, map2);
        }
        this.zab = map;
        this.zac = (String) ise.l(str);
        zaa();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        HashMap map = this.zab;
        for (String str : map.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map2 = (Map) map.get(str);
            for (String str2 : map2.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map2.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zaa);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.zab;
        for (String str : map.keySet()) {
            arrayList.add(new zal(str, (Map) map.get(str)));
        }
        xoh.L(parcel, 2, arrayList, false);
        xoh.H(parcel, 3, this.zac, false);
        xoh.b(parcel, iA);
    }

    public final void zaa() {
        HashMap map = this.zab;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            Map map2 = (Map) map.get((String) it.next());
            Iterator it2 = map2.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map2.get((String) it2.next())).zad(this);
            }
        }
    }

    public final void zab() {
        HashMap map = this.zab;
        for (String str : map.keySet()) {
            Map map2 = (Map) map.get(str);
            HashMap map3 = new HashMap();
            for (String str2 : map2.keySet()) {
                map3.put(str2, ((FastJsonResponse.Field) map2.get(str2)).zaa());
            }
            map.put(str, map3);
        }
    }

    public final void zac(Class cls, Map map) {
        this.zab.put((String) ise.l(cls.getCanonicalName()), map);
    }

    @Nullable
    public final Map zad(String str) {
        return (Map) this.zab.get(str);
    }

    public final boolean zae(Class cls) {
        return this.zab.containsKey(ise.l(cls.getCanonicalName()));
    }

    public final String zaf() {
        return this.zac;
    }

    public zan(Class cls) {
        this.zaa = 1;
        this.zab = new HashMap();
        this.zac = (String) ise.l(cls.getCanonicalName());
    }
}
