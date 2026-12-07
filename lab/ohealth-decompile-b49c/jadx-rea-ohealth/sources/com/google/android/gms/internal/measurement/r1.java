package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.a4s;
import com.oplus.aiunit.vision.jas;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class r1 {
    public static volatile r1 b;
    public static final r1 c = new r1(true);
    public final Map<a, u1.d<?, ?>> a;

    public static final class a {
        public final Object a;
        public final int b;

        public a(Object obj, int i) {
            this.a = obj;
            this.b = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.a) * 65535) + this.b;
        }
    }

    public r1() {
        this.a = new HashMap();
    }

    public static r1 a() {
        r1 r1Var = b;
        if (r1Var != null) {
            return r1Var;
        }
        synchronized (r1.class) {
            try {
                r1 r1Var2 = b;
                if (r1Var2 != null) {
                    return r1Var2;
                }
                r1 r1VarB = a4s.b(r1.class);
                b = r1VarB;
                return r1VarB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <ContainingType extends jas> u1.d<ContainingType, ?> b(ContainingType containingtype, int i) {
        return (u1.d) this.a.get(new a(containingtype, i));
    }

    public r1(boolean z) {
        this.a = Collections.EMPTY_MAP;
    }
}
