package io.grpc;

import com.oplus.aiunit.vision.f43;
import com.oplus.aiunit.vision.g93;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.ro2;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import io.grpc.a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class c {
    public static final io.grpc.a<Object, Object> a = new a();

    public class a extends io.grpc.a<Object, Object> {
        @Override // io.grpc.a
        public void a(String str, Throwable th) {
        }

        @Override // io.grpc.a
        public void b() {
        }

        @Override // io.grpc.a
        public void c(int i) {
        }

        @Override // io.grpc.a
        public void d(Object obj) {
        }

        @Override // io.grpc.a
        public void e(a.AbstractC0608a<Object> abstractC0608a, g gVar) {
        }
    }

    public static class b extends f43 {
        public final f43 a;
        public final g93 b;

        public /* synthetic */ b(f43 f43Var, g93 g93Var, io.grpc.b bVar) {
            this(f43Var, g93Var);
        }

        @Override // com.oplus.aiunit.vision.f43
        public String a() {
            return this.a.a();
        }

        @Override // com.oplus.aiunit.vision.f43
        public <ReqT, RespT> io.grpc.a<ReqT, RespT> c(MethodDescriptor<ReqT, RespT> methodDescriptor, ro2 ro2Var) {
            return this.b.a(methodDescriptor, ro2Var, this.a);
        }

        public b(f43 f43Var, g93 g93Var) {
            this.a = f43Var;
            this.b = (g93) jse.t(g93Var, "interceptor");
        }
    }

    public static f43 a(f43 f43Var, List<? extends g93> list) {
        jse.t(f43Var, AppConfig.CHANNEL);
        Iterator<? extends g93> it = list.iterator();
        while (it.hasNext()) {
            f43Var = new b(f43Var, it.next(), null);
        }
        return f43Var;
    }

    public static f43 b(f43 f43Var, g93... g93VarArr) {
        return a(f43Var, Arrays.asList(g93VarArr));
    }
}
