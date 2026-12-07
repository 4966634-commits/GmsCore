package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;

/* loaded from: classes12.dex */
public class b8c {
    public Context a;
    public String b;
    public Bundle c;
    public String d;
    public IBridgeTargetIdentify e;
    public int f;

    public static class a {
        public Context a;
        public String b;
        public Bundle c;
        public String d;
        public IBridgeTargetIdentify e;
        public int f;

        public b8c a() {
            return new b8c(this.a, this.b, this.c, this.d, this.e, this.f);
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

        public a g(IBridgeTargetIdentify iBridgeTargetIdentify) {
            this.e = iBridgeTargetIdentify;
            return this;
        }
    }

    public b8c(Context context, String str, Bundle bundle, String str2, IBridgeTargetIdentify iBridgeTargetIdentify, int i) {
        this.a = context;
        this.b = str;
        this.c = bundle;
        this.d = str2;
        this.e = iBridgeTargetIdentify;
        this.f = i;
    }

    public String a() {
        return this.b;
    }

    public Context b() {
        return this.a;
    }

    public int c() {
        return this.f;
    }

    public String d() {
        return this.d;
    }

    public IBridgeTargetIdentify e() {
        return this.e;
    }
}
