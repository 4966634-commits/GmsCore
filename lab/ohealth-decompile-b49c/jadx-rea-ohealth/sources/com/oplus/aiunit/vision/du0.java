package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.a;

/* loaded from: classes3.dex */
public final class du0 {
    public static final a.g<cus> a;
    public static final a.g<ngr> b;
    public static final a.AbstractC0197a<cus, a> c;
    public static final a.AbstractC0197a<ngr, GoogleSignInOptions> d;

    @Deprecated
    public static final com.google.android.gms.common.api.a<lu0> e;
    public static final com.google.android.gms.common.api.a<a> f;
    public static final com.google.android.gms.common.api.a<GoogleSignInOptions> g;

    @Deprecated
    public static final t3f h;
    public static final hc4 i;
    public static final gi8 j;

    @Deprecated
    public static class a implements a.d, a.d.InterfaceC0199d {
        public static final a l = new C0519a().b();
        public final String i;
        public final boolean j;

        @Nullable
        public final String k;

        public a(C0519a c0519a) {
            this.i = c0519a.a;
            this.j = c0519a.b.booleanValue();
            this.k = c0519a.c;
        }

        public final Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putString("consumer_package", this.i);
            bundle.putBoolean("force_save_dialog", this.j);
            bundle.putString("log_session_id", this.k);
            return bundle;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return icd.a(this.i, aVar.i) && this.j == aVar.j && icd.a(this.k, aVar.k);
        }

        public int hashCode() {
            return icd.b(this.i, Boolean.valueOf(this.j), this.k);
        }

        @Deprecated
        /* renamed from: com.oplus.aiunit.vision.du0$a$a, reason: collision with other inner class name */
        public static class C0519a {
            public String a;
            public Boolean b;

            @Nullable
            public String c;

            public C0519a() {
                this.b = Boolean.FALSE;
            }

            public C0519a a(String str) {
                this.c = str;
                return this;
            }

            public a b() {
                return new a(this);
            }

            public C0519a(a aVar) {
                this.b = Boolean.FALSE;
                this.a = aVar.i;
                this.b = Boolean.valueOf(aVar.j);
                this.c = aVar.k;
            }
        }
    }

    static {
        a.g<cus> gVar = new a.g<>();
        a = gVar;
        a.g<ngr> gVar2 = new a.g<>();
        b = gVar2;
        uyq uyqVar = new uyq();
        c = uyqVar;
        r4r r4rVar = new r4r();
        d = r4rVar;
        e = ku0.c;
        f = new com.google.android.gms.common.api.a<>("Auth.CREDENTIALS_API", uyqVar, gVar);
        g = new com.google.android.gms.common.api.a<>("Auth.GOOGLE_SIGN_IN_API", r4rVar, gVar2);
        h = ku0.d;
        i = new e2s();
        j = new amr();
    }
}
