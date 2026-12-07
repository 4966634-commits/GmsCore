package com.google.firebase.iid;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.oplus.aiunit.vision.cm3;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.e5o;
import com.oplus.aiunit.vision.kta;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.mrg;
import com.oplus.aiunit.vision.ms7;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.nrg;
import com.oplus.aiunit.vision.org;
import com.oplus.aiunit.vision.tl3;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Keep
/* loaded from: classes4.dex */
public final class Registrar implements ComponentRegistrar {

    public static class a implements ms7 {
        public final FirebaseInstanceId a;

        public a(FirebaseInstanceId firebaseInstanceId) {
            this.a = firebaseInstanceId;
        }

        @Override // com.oplus.aiunit.vision.ms7
        public String a() {
            return this.a.p();
        }

        @Override // com.oplus.aiunit.vision.ms7
        public void b(@NonNull String str, @NonNull String str2) throws IOException {
            this.a.g(str, str2);
        }

        @Override // com.oplus.aiunit.vision.ms7
        public void c(ms7.a aVar) {
            this.a.a(aVar);
        }

        @Override // com.oplus.aiunit.vision.ms7
        public nkm<String> d() {
            String strP = this.a.p();
            return strP != null ? mmm.f(strP) : this.a.l().h(org.a);
        }
    }

    public static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(cm3 cm3Var) {
        return new FirebaseInstanceId((nr7) cm3Var.a(nr7.class), cm3Var.e(e5o.class), cm3Var.e(HeartBeatInfo.class), (ds7) cm3Var.a(ds7.class));
    }

    public static final /* synthetic */ ms7 lambda$getComponents$1$Registrar(cm3 cm3Var) {
        return new a((FirebaseInstanceId) cm3Var.a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<tl3<?>> getComponents() {
        return Arrays.asList(tl3.e(FirebaseInstanceId.class).b(nj5.l(nr7.class)).b(nj5.j(e5o.class)).b(nj5.j(HeartBeatInfo.class)).b(nj5.l(ds7.class)).f(mrg.a).c().d(), tl3.e(ms7.class).b(nj5.l(FirebaseInstanceId.class)).f(nrg.a).d(), kta.b("fire-iid", "21.1.0"));
    }
}
