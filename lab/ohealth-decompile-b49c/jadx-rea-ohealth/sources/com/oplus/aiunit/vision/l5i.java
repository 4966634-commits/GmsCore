package com.oplus.aiunit.vision;

import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class l5i {
    public final fa4 a;
    public final ua4 b;
    public final w35 c;
    public final d1b d;
    public final r7o e;
    public final oz9 f;

    public l5i(fa4 fa4Var, ua4 ua4Var, w35 w35Var, d1b d1bVar, r7o r7oVar, oz9 oz9Var) {
        this.a = fa4Var;
        this.b = ua4Var;
        this.c = w35Var;
        this.d = d1bVar;
        this.e = r7oVar;
        this.f = oz9Var;
    }

    @RequiresApi(api = 30)
    public static CrashlyticsReport.a f(ApplicationExitInfo applicationExitInfo) throws IOException {
        String strG = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strG = g(traceInputStream);
            }
        } catch (IOException e) {
            m2b.f().k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e);
        }
        return CrashlyticsReport.a.a().c(applicationExitInfo.getImportance()).e(applicationExitInfo.getProcessName()).g(applicationExitInfo.getReason()).i(applicationExitInfo.getTimestamp()).d(applicationExitInfo.getPid()).f(applicationExitInfo.getPss()).h(applicationExitInfo.getRss()).j(strG).a();
    }

    @RequiresApi(api = 19)
    @VisibleForTesting
    public static String g(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static l5i h(Context context, oz9 oz9Var, vn7 vn7Var, xg0 xg0Var, d1b d1bVar, r7o r7oVar, g4l g4lVar, c8i c8iVar, pfd pfdVar, r94 r94Var) {
        return new l5i(new fa4(context, oz9Var, xg0Var, g4lVar, c8iVar), new ua4(vn7Var, c8iVar, r94Var), w35.b(context, c8iVar, pfdVar), d1bVar, r7oVar, oz9Var);
    }

    @NonNull
    public static List<CrashlyticsReport.c> m(@NonNull Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(CrashlyticsReport.c.a().b(entry.getKey()).c(entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.j5i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((CrashlyticsReport.c) obj).b().compareTo(((CrashlyticsReport.c) obj2).b());
            }
        });
        return Collections.unmodifiableList(arrayList);
    }

    public final CrashlyticsReport.e.d c(CrashlyticsReport.e.d dVar, d1b d1bVar, r7o r7oVar) {
        CrashlyticsReport.e.d.b bVarH = dVar.h();
        String strC = d1bVar.c();
        if (strC != null) {
            bVarH.d(CrashlyticsReport.e.d.AbstractC0243d.a().b(strC).a());
        } else {
            m2b.f().i("No log data to include with this event.");
        }
        List<CrashlyticsReport.c> listM = m(r7oVar.e());
        List<CrashlyticsReport.c> listM2 = m(r7oVar.f());
        if (!listM.isEmpty() || !listM2.isEmpty()) {
            bVarH.b(dVar.b().i().e(listM).g(listM2).a());
        }
        return bVarH.a();
    }

    public final CrashlyticsReport.e.d d(CrashlyticsReport.e.d dVar) {
        return e(c(dVar, this.d, this.e), this.e);
    }

    public final CrashlyticsReport.e.d e(CrashlyticsReport.e.d dVar, r7o r7oVar) {
        List<CrashlyticsReport.e.d.AbstractC0244e> listG = r7oVar.g();
        if (listG.isEmpty()) {
            return dVar;
        }
        CrashlyticsReport.e.d.b bVarH = dVar.h();
        bVarH.e(CrashlyticsReport.e.d.f.a().b(listG).a());
        return bVarH.a();
    }

    public final va4 i(va4 va4Var) {
        if (va4Var.b().h() != null && va4Var.b().g() != null) {
            return va4Var;
        }
        FirebaseInstallationId firebaseInstallationIdD = this.f.d(true);
        return va4.a(va4Var.b().t(firebaseInstallationIdD.getFid()).s(firebaseInstallationIdD.getAuthToken()), va4Var.d(), va4Var.c());
    }

    public void j(@NonNull String str, @NonNull List<qpc> list, CrashlyticsReport.a aVar) {
        m2b.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator<qpc> it = list.iterator();
        while (it.hasNext()) {
            CrashlyticsReport.d.b bVarB = it.next().b();
            if (bVarB != null) {
                arrayList.add(bVarB);
            }
        }
        this.b.l(str, CrashlyticsReport.d.a().b(Collections.unmodifiableList(arrayList)).a(), aVar);
    }

    public void k(long j, @Nullable String str) {
        this.b.k(str, j);
    }

    @Nullable
    @RequiresApi(api = 30)
    public final ApplicationExitInfo l(String str, List<ApplicationExitInfo> list) {
        long jQ = this.b.q(str);
        Iterator<ApplicationExitInfo> it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = g48.a(it.next());
            if (applicationExitInfoA.getTimestamp() < jQ) {
                return null;
            }
            if (applicationExitInfoA.getReason() == 6) {
                return applicationExitInfoA;
            }
        }
        return null;
    }

    public boolean n() {
        return this.b.r();
    }

    public SortedSet<String> o() {
        return this.b.p();
    }

    public void p(@NonNull String str, long j) {
        this.b.x(this.a.e(str, j));
    }

    public final boolean q(@NonNull nkm<va4> nkmVar) {
        if (!nkmVar.p()) {
            m2b.f().l("Crashlytics report could not be enqueued to DataTransport", nkmVar.k());
            return false;
        }
        va4 va4VarL = nkmVar.l();
        m2b.f().b("Crashlytics report successfully enqueued to DataTransport: " + va4VarL.d());
        File fileC = va4VarL.c();
        if (fileC.delete()) {
            m2b.f().b("Deleted report file: " + fileC.getPath());
            return true;
        }
        m2b.f().k("Crashlytics could not delete report file: " + fileC.getPath());
        return true;
    }

    public final void r(@NonNull Throwable th, @NonNull Thread thread, @NonNull String str, @NonNull String str2, long j, boolean z) {
        this.b.w(d(this.a.d(th, thread, str2, j, 4, 8, z)), str, str2.equals("crash"));
    }

    public void s(@NonNull Throwable th, @NonNull Thread thread, @NonNull String str, long j) {
        m2b.f().i("Persisting fatal event for session " + str);
        r(th, thread, str, "crash", j, true);
    }

    @RequiresApi(api = 30)
    public void t(String str, List<ApplicationExitInfo> list, d1b d1bVar, r7o r7oVar) {
        ApplicationExitInfo applicationExitInfoL = l(str, list);
        if (applicationExitInfoL == null) {
            m2b.f().i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        CrashlyticsReport.e.d dVarC = this.a.c(f(applicationExitInfoL));
        m2b.f().b("Persisting anr for session " + str);
        this.b.w(e(c(dVarC, d1bVar, r7oVar), r7oVar), str, true);
    }

    public void u() {
        this.b.i();
    }

    public nkm<Void> v(@NonNull Executor executor) {
        return w(executor, null);
    }

    public nkm<Void> w(@NonNull Executor executor, @Nullable String str) {
        List<va4> listU = this.b.u();
        ArrayList arrayList = new ArrayList();
        for (va4 va4Var : listU) {
            if (str == null || str.equals(va4Var.d())) {
                arrayList.add(this.c.c(i(va4Var), str != null).i(executor, new b74() { // from class: com.oplus.aiunit.vision.k5i
                    @Override // com.oplus.aiunit.vision.b74
                    public final Object a(nkm nkmVar) {
                        return Boolean.valueOf(this.a.q(nkmVar));
                    }
                }));
            }
        }
        return mmm.g(arrayList);
    }
}
