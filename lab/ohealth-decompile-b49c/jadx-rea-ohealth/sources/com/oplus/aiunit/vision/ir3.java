package com.oplus.aiunit.vision;

import com.heytap.httpdns.webkit.extension.util.DnsEnv;
import com.heytap.httpdns.webkit.extension.util.DnsLogLevel;

/* loaded from: classes2.dex */
public class ir3 {
    public final String a;
    public final String b;
    public final String c;
    public final fs9 d;
    public final boolean e;
    public final DnsEnv f;
    public final DnsLogLevel g;
    public final or9 h;
    public Boolean i;

    public static class b {
        public String a;
        public String c;
        public fs9 d;
        public boolean e;
        public DnsEnv f;
        public DnsLogLevel g;
        public or9 h;
        public String b = "";
        public Boolean i = Boolean.FALSE;

        public static /* synthetic */ y4l d(b bVar) {
            bVar.getClass();
            return null;
        }

        public ir3 k() {
            return new ir3(this);
        }

        public b l(DnsEnv dnsEnv) {
            this.f = dnsEnv;
            return this;
        }

        public b m(or9 or9Var) {
            this.h = or9Var;
            return this;
        }

        public b n(DnsLogLevel dnsLogLevel) {
            this.g = dnsLogLevel;
            return this;
        }

        public b o(String str) {
            this.c = str;
            return this;
        }

        public b p(fs9 fs9Var) {
            this.d = fs9Var;
            return this;
        }
    }

    public ir3(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        b.d(bVar);
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.h = bVar.h;
        this.g = bVar.g;
        this.i = bVar.i;
    }
}
