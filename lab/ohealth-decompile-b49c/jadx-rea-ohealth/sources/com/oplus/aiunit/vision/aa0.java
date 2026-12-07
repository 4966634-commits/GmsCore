package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.gi5;
import com.oplus.aiunit.vision.v90;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class aa0 {
    public final gi5<v90> a;
    public volatile ba0 b;
    public volatile wz1 c;

    @GuardedBy("this")
    public final List<vz1> d;

    public aa0(gi5<v90> gi5Var) {
        this(gi5Var, new ga6(), new azn());
    }

    public static /* synthetic */ void a(aa0 aa0Var, w2f w2fVar) {
        aa0Var.getClass();
        m2b.f().b("AnalyticsConnector now available.");
        v90 v90Var = (v90) w2fVar.get();
        ca4 ca4Var = new ca4(v90Var);
        n94 n94Var = new n94();
        if (g(v90Var, n94Var) == null) {
            m2b.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        m2b.f().b("Registered Firebase Analytics listener.");
        uz1 uz1Var = new uz1();
        wo1 wo1Var = new wo1(ca4Var, 500, TimeUnit.MILLISECONDS);
        synchronized (aa0Var) {
            try {
                Iterator<vz1> it = aa0Var.d.iterator();
                while (it.hasNext()) {
                    uz1Var.a(it.next());
                }
                n94Var.d(uz1Var);
                n94Var.e(wo1Var);
                aa0Var.c = uz1Var;
                aa0Var.b = wo1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void c(aa0 aa0Var, vz1 vz1Var) {
        synchronized (aa0Var) {
            try {
                if (aa0Var.c instanceof ga6) {
                    aa0Var.d.add(vz1Var);
                }
                aa0Var.c.a(vz1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static v90.a g(@NonNull v90 v90Var, @NonNull n94 n94Var) {
        v90.a aVarC = v90Var.c("clx", n94Var);
        if (aVarC != null) {
            return aVarC;
        }
        m2b.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        v90.a aVarC2 = v90Var.c("crash", n94Var);
        if (aVarC2 != null) {
            m2b.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return aVarC2;
    }

    public ba0 d() {
        return new ba0() { // from class: com.oplus.aiunit.vision.y90
            @Override // com.oplus.aiunit.vision.ba0
            public final void a(String str, Bundle bundle) {
                this.a.b.a(str, bundle);
            }
        };
    }

    public wz1 e() {
        return new wz1() { // from class: com.oplus.aiunit.vision.x90
            @Override // com.oplus.aiunit.vision.wz1
            public final void a(vz1 vz1Var) {
                aa0.c(this.a, vz1Var);
            }
        };
    }

    public final void f() {
        this.a.a(new gi5.a() { // from class: com.oplus.aiunit.vision.z90
            @Override // com.oplus.aiunit.vision.gi5.a
            public final void a(w2f w2fVar) {
                aa0.a(this.a, w2fVar);
            }
        });
    }

    public aa0(gi5<v90> gi5Var, @NonNull wz1 wz1Var, @NonNull ba0 ba0Var) {
        this.a = gi5Var;
        this.c = wz1Var;
        this.d = new ArrayList();
        this.b = ba0Var;
        f();
    }
}
