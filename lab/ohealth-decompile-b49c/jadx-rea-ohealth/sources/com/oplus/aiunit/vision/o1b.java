package com.oplus.aiunit.vision;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class o1b {
    public static final o1b c = new a().a();
    public final String a;
    public final List<LogEventDropped> b;

    public static final class a {
        public String a = "";
        public List<LogEventDropped> b = new ArrayList();

        public o1b a() {
            return new o1b(this.a, Collections.unmodifiableList(this.b));
        }

        public a b(List<LogEventDropped> list) {
            this.b = list;
            return this;
        }

        public a c(String str) {
            this.a = str;
            return this;
        }
    }

    public o1b(String str, List<LogEventDropped> list) {
        this.a = str;
        this.b = list;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 2)
    public List<LogEventDropped> a() {
        return this.b;
    }

    @Protobuf(tag = 1)
    public String b() {
        return this.a;
    }
}
