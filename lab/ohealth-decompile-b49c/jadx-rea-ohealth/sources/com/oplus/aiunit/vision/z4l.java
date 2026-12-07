package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes2.dex */
public class z4l {
    public final String a;
    public final Context b;
    public final String c;
    public final String d;

    public static final class a {
        public String a;
        public Context b;
        public String c;
        public String d;

        public a a(Context context) {
            this.b = context;
            return this;
        }

        public z4l f() {
            z4l z4lVar = new z4l(this);
            if (z4lVar.a() != null) {
                return z4lVar;
            }
            throw new IllegalStateException("hlog: AppContext is not initialization");
        }

        public a g(String str) {
            this.d = str;
            return this;
        }

        public a h(String str) {
            this.a = str;
            return this;
        }
    }

    public z4l(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
    }

    public Context a() {
        return this.b;
    }
}
