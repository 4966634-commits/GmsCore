package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.oplus.aiunit.vision.q6l;
import com.oplus.aiunit.vision.xa4;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class u94 {
    public static final FilenameFilter t = new FilenameFilter() { // from class: com.oplus.aiunit.vision.t94
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };
    public final Context a;
    public final cw4 b;
    public final x94 c;
    public final r7o d;
    public final s94 e;
    public final oz9 f;
    public final vn7 g;
    public final xg0 h;
    public final d1b i;
    public final y94 j;
    public final ba0 k;
    public final r94 l;
    public final l5i m;
    public xa4 n;
    public c8i o = null;
    public final nlm<Boolean> p = new nlm<>();
    public final nlm<Boolean> q = new nlm<>();
    public final nlm<Void> r = new nlm<>();
    public final AtomicBoolean s = new AtomicBoolean(false);

    public class a implements xa4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.xa4.a
        public void a(@NonNull c8i c8iVar, @NonNull Thread thread, @NonNull Throwable th) throws Throwable {
            u94.this.H(c8iVar, thread, th);
        }
    }

    public class b implements Callable<nkm<Void>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ Throwable j;
        public final /* synthetic */ Thread k;
        public final /* synthetic */ c8i l;
        public final /* synthetic */ boolean m;

        public class a implements ntl<w7i, Void> {
            public final /* synthetic */ Executor a;
            public final /* synthetic */ String b;

            public a(Executor executor, String str) {
                this.a = executor;
                this.b = str;
            }

            @Override // com.oplus.aiunit.vision.ntl
            @NonNull
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public nkm<Void> a(@Nullable w7i w7iVar) throws Exception {
                if (w7iVar != null) {
                    return mmm.h(u94.this.M(), u94.this.m.w(this.a, b.this.m ? this.b : null));
                }
                m2b.f().k("Received null app settings, cannot send reports at crash time.");
                return mmm.f(null);
            }
        }

        public b(long j, Throwable th, Thread thread, c8i c8iVar, boolean z) {
            this.i = j;
            this.j = th;
            this.k = thread;
            this.l = c8iVar;
            this.m = z;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public nkm<Void> call() throws Exception {
            long jF = u94.F(this.i);
            String strB = u94.this.B();
            if (strB == null) {
                m2b.f().d("Tried to write a fatal exception while no session was open.");
                return mmm.f(null);
            }
            u94.this.c.a();
            u94.this.m.s(this.j, this.k, strB, jF);
            u94.this.w(this.i);
            u94.this.t(this.l);
            u94.this.v(new a92(u94.this.f).toString(), Boolean.valueOf(this.m));
            if (!u94.this.b.d()) {
                return mmm.f(null);
            }
            Executor executorC = u94.this.e.c();
            return this.l.b().r(executorC, new a(executorC, strB));
        }
    }

    public class c implements ntl<Void, Boolean> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.ntl
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public nkm<Boolean> a(@Nullable Void r1) throws Exception {
            return mmm.f(Boolean.TRUE);
        }
    }

    public class d implements ntl<Boolean, Void> {
        public final /* synthetic */ nkm a;

        public class a implements Callable<nkm<Void>> {
            public final /* synthetic */ Boolean i;

            /* renamed from: com.oplus.aiunit.vision.u94$d$a$a, reason: collision with other inner class name */
            public class C0568a implements ntl<w7i, Void> {
                public final /* synthetic */ Executor a;

                public C0568a(Executor executor) {
                    this.a = executor;
                }

                @Override // com.oplus.aiunit.vision.ntl
                @NonNull
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public nkm<Void> a(@Nullable w7i w7iVar) throws Exception {
                    if (w7iVar == null) {
                        m2b.f().k("Received null app settings at app startup. Cannot send cached reports");
                        return mmm.f(null);
                    }
                    u94.this.M();
                    u94.this.m.v(this.a);
                    u94.this.r.e(null);
                    return mmm.f(null);
                }
            }

            public a(Boolean bool) {
                this.i = bool;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public nkm<Void> call() throws Exception {
                if (this.i.booleanValue()) {
                    m2b.f().b("Sending cached crash reports...");
                    u94.this.b.c(this.i.booleanValue());
                    Executor executorC = u94.this.e.c();
                    return d.this.a.r(executorC, new C0568a(executorC));
                }
                m2b.f().i("Deleting cached crash reports...");
                u94.r(u94.this.K());
                u94.this.m.u();
                u94.this.r.e(null);
                return mmm.f(null);
            }
        }

        public d(nkm nkmVar) {
            this.a = nkmVar;
        }

        @Override // com.oplus.aiunit.vision.ntl
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public nkm<Void> a(@Nullable Boolean bool) throws Exception {
            return u94.this.e.h(new a(bool));
        }
    }

    public class e implements Callable<Void> {
        public final /* synthetic */ long i;
        public final /* synthetic */ String j;

        public e(long j, String str) {
            this.i = j;
            this.j = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (u94.this.J()) {
                return null;
            }
            u94.this.i.g(this.i, this.j);
            return null;
        }
    }

    public class f implements Callable<Void> {
        public final /* synthetic */ String i;

        public f(String str) {
            this.i = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            u94.this.v(this.i, Boolean.FALSE);
            return null;
        }
    }

    public class g implements Callable<Void> {
        public final /* synthetic */ long i;

        public g(long j) {
            this.i = j;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.i);
            u94.this.k.a("_ae", bundle);
            return null;
        }
    }

    public u94(Context context, s94 s94Var, oz9 oz9Var, cw4 cw4Var, vn7 vn7Var, x94 x94Var, xg0 xg0Var, r7o r7oVar, d1b d1bVar, l5i l5iVar, y94 y94Var, ba0 ba0Var, r94 r94Var) {
        this.a = context;
        this.e = s94Var;
        this.f = oz9Var;
        this.b = cw4Var;
        this.g = vn7Var;
        this.c = x94Var;
        this.h = xg0Var;
        this.d = r7oVar;
        this.i = d1bVar;
        this.j = y94Var;
        this.k = ba0Var;
        this.l = r94Var;
        this.m = l5iVar;
    }

    public static boolean A() throws ClassNotFoundException {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static long C() {
        return F(System.currentTimeMillis());
    }

    @NonNull
    public static List<qpc> D(spc spcVar, String str, vn7 vn7Var, byte[] bArr) {
        File fileO = vn7Var.o(str, "user-data");
        File fileO2 = vn7Var.o(str, "keys");
        File fileO3 = vn7Var.o(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t52("logs_file", "logs", bArr));
        arrayList.add(new vl7("crash_meta_file", "metadata", spcVar.g()));
        arrayList.add(new vl7("session_meta_file", "session", spcVar.f()));
        arrayList.add(new vl7("app_meta_file", zzfjs.zzaA, spcVar.d()));
        arrayList.add(new vl7("device_meta_file", "device", spcVar.a()));
        arrayList.add(new vl7("os_meta_file", "os", spcVar.e()));
        arrayList.add(O(spcVar));
        arrayList.add(new vl7("user_meta_file", "user", fileO));
        arrayList.add(new vl7("keys_file", "keys", fileO2));
        arrayList.add(new vl7("rollouts_file", "rollouts", fileO3));
        return arrayList;
    }

    public static long F(long j) {
        return j / 1000;
    }

    public static boolean N(String str, File file, CrashlyticsReport.a aVar) {
        if (file == null || !file.exists()) {
            m2b.f().k("No minidump data found for session " + str);
        }
        if (aVar == null) {
            m2b.f().g("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && aVar == null;
    }

    public static qpc O(spc spcVar) {
        File fileC = spcVar.c();
        return (fileC == null || !fileC.exists()) ? new t52("minidump_file", "minidump", new byte[]{0}) : new vl7("minidump_file", "minidump", fileC);
    }

    public static byte[] Q(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static q6l.a o(oz9 oz9Var, xg0 xg0Var) {
        return q6l.a.b(oz9Var.f(), xg0Var.f, xg0Var.g, oz9Var.a().c(), DeliveryMechanism.determineFrom(xg0Var.d).getId(), xg0Var.h);
    }

    public static q6l.b p(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return q6l.b.c(CommonUtils.k(), Build.MODEL, Runtime.getRuntime().availableProcessors(), CommonUtils.b(context), statFs.getBlockCount() * statFs.getBlockSize(), CommonUtils.w(), CommonUtils.l(), Build.MANUFACTURER, Build.PRODUCT);
    }

    public static q6l.c q() {
        return q6l.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, CommonUtils.x());
    }

    public static void r(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    @Nullable
    public final String B() {
        SortedSet<String> sortedSetO = this.m.o();
        if (sortedSetO.isEmpty()) {
            return null;
        }
        return sortedSetO.first();
    }

    public final InputStream E(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            m2b.f().k("Couldn't get Class Loader");
            return null;
        }
        InputStream resourceAsStream = classLoader.getResourceAsStream(str);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        m2b.f().g("No version control information found");
        return null;
    }

    public String G() throws IOException {
        InputStream inputStreamE = E("META-INF/version-control-info.textproto");
        if (inputStreamE == null) {
            return null;
        }
        m2b.f().b("Read version control info");
        return Base64.encodeToString(Q(inputStreamE), 0);
    }

    public void H(@NonNull c8i c8iVar, @NonNull Thread thread, @NonNull Throwable th) throws Throwable {
        I(c8iVar, thread, th, false);
    }

    public synchronized void I(@NonNull c8i c8iVar, @NonNull Thread thread, @NonNull Throwable th, boolean z) throws Throwable {
        u94 u94Var;
        try {
            try {
                m2b.f().b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
                u94Var = this;
                try {
                    y9o.f(this.e.h(u94Var.new b(System.currentTimeMillis(), th, thread, c8iVar, z)));
                } catch (TimeoutException unused) {
                    m2b.f().d("Cannot send reports. Timed out while fetching settings.");
                } catch (Exception e2) {
                    m2b.f().e("Error handling uncaught exception", e2);
                }
            } catch (Throwable th2) {
                th = th2;
                u94Var = this;
                Throwable th3 = th;
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public boolean J() {
        xa4 xa4Var = this.n;
        return xa4Var != null && xa4Var.a();
    }

    public List<File> K() {
        return this.g.f(t);
    }

    public final nkm<Void> L(long j) {
        if (A()) {
            m2b.f().k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return mmm.f(null);
        }
        m2b.f().b("Logging app exception event to Firebase Analytics");
        return mmm.c(new ScheduledThreadPoolExecutor(1), new g(j));
    }

    public final nkm<Void> M() {
        ArrayList arrayList = new ArrayList();
        for (File file : K()) {
            try {
                arrayList.add(L(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                m2b.f().k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return mmm.g(arrayList);
    }

    public void P(String str) {
        this.e.g(new f(str));
    }

    public void R() {
        try {
            String strG = G();
            if (strG != null) {
                T("com.crashlytics.version-control-info", strG);
                m2b.f().g("Saved version control info");
            }
        } catch (IOException e2) {
            m2b.f().l("Unable to save version control info", e2);
        }
    }

    public void S(String str, String str2) {
        try {
            this.d.l(str, str2);
        } catch (IllegalArgumentException e2) {
            Context context = this.a;
            if (context != null && CommonUtils.u(context)) {
                throw e2;
            }
            m2b.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    public void T(String str, String str2) {
        try {
            this.d.m(str, str2);
        } catch (IllegalArgumentException e2) {
            Context context = this.a;
            if (context != null && CommonUtils.u(context)) {
                throw e2;
            }
            m2b.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    public void U(String str) {
        this.d.o(str);
    }

    @SuppressLint({"TaskMainThread"})
    public nkm<Void> V(nkm<w7i> nkmVar) {
        if (this.m.n()) {
            m2b.f().i("Crash reports are available to be sent.");
            return W().q(new d(nkmVar));
        }
        m2b.f().i("No crash reports are available to be sent.");
        this.p.e(Boolean.FALSE);
        return mmm.f(null);
    }

    public final nkm<Boolean> W() {
        if (this.b.d()) {
            m2b.f().b("Automatic data collection is enabled. Allowing upload.");
            this.p.e(Boolean.FALSE);
            return mmm.f(Boolean.TRUE);
        }
        m2b.f().b("Automatic data collection is disabled.");
        m2b.f().i("Notifying that unsent reports are available.");
        this.p.e(Boolean.TRUE);
        nkm<TContinuationResult> nkmVarQ = this.b.h().q(new c());
        m2b.f().b("Waiting for send/deleteUnsentReports to be called.");
        return y9o.i(nkmVarQ, this.q.a());
    }

    public final void X(String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            m2b.f().i("ANR feature enabled, but device is API " + i);
            return;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.m.t(str, historicalProcessExitReasons, new d1b(this.g, str), r7o.i(str, this.g, this.e));
        } else {
            m2b.f().i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    public void Y(long j, String str) {
        this.e.g(new e(j, str));
    }

    public boolean s() {
        if (!this.c.c()) {
            String strB = B();
            return strB != null && this.j.d(strB);
        }
        m2b.f().i("Found previous crash marker.");
        this.c.d();
        return true;
    }

    public void t(c8i c8iVar) throws IOException {
        u(false, c8iVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(boolean z, c8i c8iVar) throws IOException {
        String str;
        ArrayList arrayList = new ArrayList(this.m.o());
        if (arrayList.size() <= z) {
            m2b.f().i("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z ? 1 : 0);
        if (c8iVar.a().b.b) {
            X(str2);
        } else {
            m2b.f().i("ANR feature disabled.");
        }
        if (this.j.d(str2)) {
            y(str2);
        }
        if (z != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.l.e(null);
            str = null;
        }
        this.m.k(C(), str);
    }

    public final void v(String str, Boolean bool) {
        long jC = C();
        m2b.f().b("Opening a new session with ID " + str);
        this.j.a(str, String.format(Locale.US, "Crashlytics Android SDK/%s", w94.i()), jC, q6l.b(o(this.f, this.h), q(), p(this.a)));
        if (bool.booleanValue() && str != null) {
            this.d.n(str);
        }
        this.i.e(str);
        this.l.e(str);
        this.m.p(str, jC);
    }

    public final void w(long j) throws IOException {
        try {
            if (this.g.e(".ae" + j).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            m2b.f().l("Could not create app exception marker file.", e2);
        }
    }

    public void x(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, c8i c8iVar) {
        this.o = c8iVar;
        P(str);
        xa4 xa4Var = new xa4(new a(), c8iVar, uncaughtExceptionHandler, this.j);
        this.n = xa4Var;
        Thread.setDefaultUncaughtExceptionHandler(xa4Var);
    }

    public final void y(String str) throws IOException {
        m2b.f().i("Finalizing native report for session " + str);
        spc spcVarB = this.j.b(str);
        File fileC = spcVarB.c();
        CrashlyticsReport.a aVarB = spcVarB.b();
        if (N(str, fileC, aVarB)) {
            m2b.f().k("No native core present");
            return;
        }
        long jLastModified = fileC.lastModified();
        d1b d1bVar = new d1b(this.g, str);
        File fileI = this.g.i(str);
        if (!fileI.isDirectory()) {
            m2b.f().k("Couldn't create directory to store native session files, aborting.");
            return;
        }
        w(jLastModified);
        List<qpc> listD = D(spcVarB, str, this.g, d1bVar.b());
        rpc.b(fileI, listD);
        m2b.f().b("CrashlyticsController#finalizePreviousNativeSession");
        this.m.j(str, listD, aVarB);
        d1bVar.a();
    }

    public boolean z(c8i c8iVar) {
        this.e.b();
        if (J()) {
            m2b.f().k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        m2b.f().i("Finalizing previously open sessions.");
        try {
            u(true, c8iVar);
            m2b.f().i("Closed all previously open sessions.");
            return true;
        } catch (Exception e2) {
            m2b.f().e("Unable to finalize previously open sessions.", e2);
            return false;
        }
    }
}
