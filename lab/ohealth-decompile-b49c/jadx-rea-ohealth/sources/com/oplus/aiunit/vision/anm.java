package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.a;

/* loaded from: classes3.dex */
public class anm implements a.d, a.d.InterfaceC0199d {

    @NonNull
    public static final anm j = a().a();

    @Nullable
    public final String i;

    public static class a {

        @Nullable
        public String a;

        public /* synthetic */ a(byte[] bArr) {
        }

        @NonNull
        public anm a() {
            return new anm(this.a, null);
        }

        @NonNull
        public a b(@Nullable String str) {
            this.a = str;
            return this;
        }
    }

    public /* synthetic */ anm(String str, byte[] bArr) {
        this.i = str;
    }

    @NonNull
    public static a a() {
        return new a(null);
    }

    @NonNull
    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.i;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof anm) {
            return icd.a(this.i, ((anm) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.i);
    }
}
