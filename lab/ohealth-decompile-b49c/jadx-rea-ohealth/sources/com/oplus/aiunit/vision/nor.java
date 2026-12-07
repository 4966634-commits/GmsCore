package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.collection.SimpleArrayMap;

/* loaded from: classes3.dex */
public final class nor implements kqr {
    public final SimpleArrayMap<String, SimpleArrayMap<String, String>> a;

    public nor(SimpleArrayMap<String, SimpleArrayMap<String, String>> simpleArrayMap) {
        this.a = simpleArrayMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000e  */
    @Override // com.oplus.aiunit.vision.kqr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(Uri uri, String str, String str2, String str3) {
        SimpleArrayMap<String, String> simpleArrayMap;
        if (uri == null) {
            if (str == null) {
                simpleArrayMap = null;
            }
            if (simpleArrayMap != null) {
                return null;
            }
            if (str2 != null) {
                str3 = str2 + str3;
            }
            return simpleArrayMap.get(str3);
        }
        str = uri.toString();
        SimpleArrayMap<String, SimpleArrayMap<String, String>> simpleArrayMap2 = this.a;
        if (simpleArrayMap2 != null) {
            simpleArrayMap = simpleArrayMap2.get(str);
        }
        if (simpleArrayMap != null) {
        }
    }
}
