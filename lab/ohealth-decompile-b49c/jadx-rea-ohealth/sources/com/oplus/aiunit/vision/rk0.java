package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* loaded from: classes8.dex */
public final class rk0 {

    public static final class a {

        @NonNull
        public final String a;

        @NonNull
        public final String b;

        @NonNull
        public final String c;

        public a(@NonNull String str, @NonNull String str2, @NonNull String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }
    }

    @NonNull
    public static a a() {
        String strA = bra.a();
        String strA2 = nl0.a(jf8.a());
        if (TextUtils.isEmpty(strA2)) {
            strA2 = "";
        }
        if (TextUtils.isEmpty(strA)) {
            strA = "";
        }
        return new a(strA, strA2, strA + ";" + strA2);
    }
}
