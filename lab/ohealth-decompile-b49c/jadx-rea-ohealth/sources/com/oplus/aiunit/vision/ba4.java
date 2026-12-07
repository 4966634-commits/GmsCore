package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.oplus.aiunit.vision.gi5;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class ba4 implements y94 {
    public static final spc c = new b();
    public final gi5<y94> a;
    public final AtomicReference<y94> b = new AtomicReference<>(null);

    public static final class b implements spc {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.spc
        public File a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.spc
        public CrashlyticsReport.a b() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.spc
        public File c() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.spc
        public File d() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.spc
        public File e() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.spc
        public File f() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.spc
        public File g() {
            return null;
        }
    }

    public ba4(gi5<y94> gi5Var) {
        this.a = gi5Var;
        gi5Var.a(new gi5.a() { // from class: com.oplus.aiunit.vision.z94
            @Override // com.oplus.aiunit.vision.gi5.a
            public final void a(w2f w2fVar) {
                ba4.f(this.a, w2fVar);
            }
        });
    }

    public static /* synthetic */ void f(ba4 ba4Var, w2f w2fVar) {
        ba4Var.getClass();
        m2b.f().b("Crashlytics native component now available.");
        ba4Var.b.set((y94) w2fVar.get());
    }

    @Override // com.oplus.aiunit.vision.y94
    public void a(@NonNull final String str, @NonNull final String str2, final long j, @NonNull final q6l q6lVar) {
        m2b.f().i("Deferring native open session: " + str);
        this.a.a(new gi5.a() { // from class: com.oplus.aiunit.vision.aa4
            @Override // com.oplus.aiunit.vision.gi5.a
            public final void a(w2f w2fVar) {
                ((y94) w2fVar.get()).a(str, str2, j, q6lVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y94
    @NonNull
    public spc b(@NonNull String str) {
        y94 y94Var = this.b.get();
        return y94Var == null ? c : y94Var.b(str);
    }

    @Override // com.oplus.aiunit.vision.y94
    public boolean c() {
        y94 y94Var = this.b.get();
        return y94Var != null && y94Var.c();
    }

    @Override // com.oplus.aiunit.vision.y94
    public boolean d(@NonNull String str) {
        y94 y94Var = this.b.get();
        return y94Var != null && y94Var.d(str);
    }
}
