package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.net.Uri;
import androidx.annotation.RequiresApi;

/* loaded from: classes8.dex */
public class srb {
    public Uri a;
    public ContentValues b;
    public int c;
    public int d;
    public String e;
    public String f;
    public int g;
    public int h;
    public int i;
    public String j;
    public int k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public int q;

    @SuppressLint({"ObsoleteSdkInt"})
    public static abstract class a<T extends a<T, K>, K extends srb> {
        public Uri a;
        public int b;
        public int c;
        public String d;
        public String e;
        public int f;
        public int g;
        public int h;
        public String i;
        public int j;
        public String k;
        public String l;
        public String m;
        public String n;
        public String o;
        public int p;
        public ContentValues q = new ContentValues();

        public a(Uri uri) {
            this.a = uri;
        }

        public T q(String str) {
            this.q.put("_display_name", str);
            this.d = str;
            return this;
        }

        public T r(String str) {
            this.q.put("mime_type", str);
            this.i = str;
            return this;
        }

        @RequiresApi(api = 29)
        public T s(String str) {
            this.q.put("relative_path", str);
            this.m = str;
            return this;
        }
    }

    public srb(a aVar) {
        this.e = aVar.d;
        this.n = aVar.m;
        this.j = aVar.i;
        this.i = aVar.h;
        this.q = aVar.p;
        this.a = aVar.a;
        this.p = aVar.o;
        this.o = aVar.n;
        this.m = aVar.l;
        this.l = aVar.k;
        this.k = aVar.j;
        this.h = aVar.g;
        this.g = aVar.f;
        this.f = aVar.e;
        this.d = aVar.c;
        this.c = aVar.b;
        this.b = aVar.q;
    }

    public Uri a() {
        return this.a;
    }

    public ContentValues b() {
        return this.b;
    }
}
