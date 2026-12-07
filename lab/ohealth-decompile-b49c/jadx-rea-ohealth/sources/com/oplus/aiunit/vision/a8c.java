package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public class a8c {
    public Context a;
    public String b;
    public Bundle c;
    public String d;
    public Parcelable e;
    public int f;

    public static class a {
        public Context a;
        public String b;
        public Bundle c;
        public String d;
        public Parcelable e;
        public int f;

        public a8c a() {
            return new a8c(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        public a b(String str) {
            this.b = str;
            return this;
        }

        public a c(Context context) {
            this.a = context;
            return this;
        }

        public a d(Bundle bundle) {
            this.c = bundle;
            return this;
        }

        public a e(int i) {
            this.f = i;
            return this;
        }

        public a f(String str) {
            this.d = str;
            return this;
        }

        public a g(Parcelable parcelable) {
            this.e = parcelable;
            return this;
        }
    }

    public a8c(Context context, String str, Bundle bundle, String str2, Parcelable parcelable, int i) {
        this.a = context;
        this.b = str;
        this.c = bundle;
        this.d = str2;
        this.e = parcelable;
        this.f = i;
    }

    public Context a() {
        return this.a;
    }

    public int b() {
        return this.f;
    }

    public String c() {
        return this.d;
    }

    public Parcelable d() {
        return this.e;
    }
}
