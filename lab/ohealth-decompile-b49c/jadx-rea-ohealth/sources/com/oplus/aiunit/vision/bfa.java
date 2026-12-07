package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.oxa;
import io.grpc.Status;

/* loaded from: classes12.dex */
public abstract class bfa {
    public static final fr0.c<bfa> a = fr0.c.a("internal:io.grpc.config-selector");

    public static final class b {
        public final Status a;
        public final Object b;
        public g93 c;

        public static final class a {
            public Object a;
            public g93 b;

            public b a() {
                jse.z(this.a != null, "config is not set");
                return new b(Status.e, this.a, this.b);
            }

            public a b(Object obj) {
                this.a = jse.t(obj, DBTableConstants.BreathRateTable.CONFIG);
                return this;
            }

            public a() {
            }
        }

        public static a d() {
            return new a();
        }

        public Object a() {
            return this.b;
        }

        public g93 b() {
            return this.c;
        }

        public Status c() {
            return this.a;
        }

        public b(Status status, Object obj, g93 g93Var) {
            this.a = (Status) jse.t(status, "status");
            this.b = obj;
            this.c = g93Var;
        }
    }

    public abstract b a(oxa.h hVar);
}
