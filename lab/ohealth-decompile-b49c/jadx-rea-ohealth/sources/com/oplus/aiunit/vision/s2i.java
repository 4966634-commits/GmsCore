package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;

/* loaded from: classes12.dex */
public class s2i {
    public Context a;
    public String b;
    public Bundle c;
    public Map<String, Object> d;

    public static class a {
        public Context a = null;
        public String b = "";
        public String c = "";
        public Bundle d = null;
        public Map<String, Object> e = null;

        public s2i a() {
            return new s2i(this.a, this.b, this.d, this.e);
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
            this.d = bundle;
            return this;
        }

        public a e(Map<String, Object> map) {
            this.e = map;
            return this;
        }

        public a f(String str) {
            this.c = str;
            return this;
        }
    }

    public s2i(Context context, String str, Bundle bundle, Map<String, Object> map) {
        this.a = context;
        this.b = str;
        this.c = bundle;
        this.d = map;
    }
}
