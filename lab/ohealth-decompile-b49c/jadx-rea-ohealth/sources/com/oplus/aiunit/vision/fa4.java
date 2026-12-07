package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes4.dex */
public class fa4 {
    public static final Map<String, Integer> g;
    public static final String h;
    public final Context a;
    public final oz9 b;
    public final xg0 c;
    public final g4l d;
    public final c8i e;
    public final tze f = tze.a;

    static {
        HashMap map = new HashMap();
        g = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        h = String.format(Locale.US, "Crashlytics Android SDK/%s", "19.0.1");
    }

    public fa4(Context context, oz9 oz9Var, xg0 xg0Var, g4l g4lVar, c8i c8iVar) {
        this.a = context;
        this.b = oz9Var;
        this.c = xg0Var;
        this.d = g4lVar;
        this.e = c8iVar;
    }

    public static long f(long j) {
        if (j > 0) {
            return j;
        }
        return 0L;
    }

    public static int g() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = g.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    public final CrashlyticsReport.e.d.a.c A(CrashlyticsReport.a aVar) {
        return this.f.a(aVar.e(), aVar.d(), aVar.c());
    }

    public final CrashlyticsReport.a a(CrashlyticsReport.a aVar) {
        List<CrashlyticsReport.a.AbstractC0228a> listUnmodifiableList;
        if (!this.e.a().b.c || this.c.c.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (v32 v32Var : this.c.c) {
                arrayList.add(CrashlyticsReport.a.AbstractC0228a.a().d(v32Var.c()).b(v32Var.a()).c(v32Var.b()).a());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return CrashlyticsReport.a.a().c(aVar.c()).e(aVar.e()).g(aVar.g()).i(aVar.i()).d(aVar.d()).f(aVar.f()).h(aVar.h()).j(aVar.j()).b(listUnmodifiableList).a();
    }

    public final CrashlyticsReport.b b() {
        return CrashlyticsReport.b().l("19.0.1").h(this.c.a).i(this.b.a().c()).g(this.b.a().e()).f(this.b.a().d()).d(this.c.f).e(this.c.g).k(4);
    }

    public CrashlyticsReport.e.d c(CrashlyticsReport.a aVar) {
        int i = this.a.getResources().getConfiguration().orientation;
        return CrashlyticsReport.e.d.a().g("anr").f(aVar.i()).b(j(i, a(aVar))).c(l(i)).a();
    }

    public CrashlyticsReport.e.d d(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.a.getResources().getConfiguration().orientation;
        return CrashlyticsReport.e.d.a().g(str).f(j).b(k(i3, cwn.a(th, this.d), thread, i, i2, z)).c(l(i3)).a();
    }

    public CrashlyticsReport e(String str, long j) {
        return b().m(t(str, j)).a();
    }

    public final CrashlyticsReport.e.d.a.b.AbstractC0232a h() {
        return CrashlyticsReport.e.d.a.b.AbstractC0232a.a().b(0L).d(0L).c(this.c.e).e(this.c.b).a();
    }

    public final List<CrashlyticsReport.e.d.a.b.AbstractC0232a> i() {
        return Collections.singletonList(h());
    }

    public final CrashlyticsReport.e.d.a j(int i, CrashlyticsReport.a aVar) {
        return CrashlyticsReport.e.d.a.a().c(Boolean.valueOf(aVar.c() != 100)).d(A(aVar)).h(i).f(o(aVar)).a();
    }

    public final CrashlyticsReport.e.d.a k(int i, cwn cwnVar, Thread thread, int i2, int i3, boolean z) {
        Boolean boolValueOf;
        CrashlyticsReport.e.d.a.c cVarE = this.f.e(this.a);
        if (cVarE.b() > 0) {
            boolValueOf = Boolean.valueOf(cVarE.b() != 100);
        } else {
            boolValueOf = null;
        }
        return CrashlyticsReport.e.d.a.a().c(boolValueOf).d(cVarE).b(this.f.d(this.a)).h(i).f(p(cwnVar, thread, i2, i3, z)).a();
    }

    public final CrashlyticsReport.e.d.c l(int i) {
        nj1 nj1VarA = nj1.a(this.a);
        Float fB = nj1VarA.b();
        Double dValueOf = fB != null ? Double.valueOf(fB.doubleValue()) : null;
        int iC = nj1VarA.c();
        boolean zN = CommonUtils.n(this.a);
        return CrashlyticsReport.e.d.c.a().b(dValueOf).c(iC).f(zN).e(i).g(f(CommonUtils.b(this.a) - CommonUtils.a(this.a))).d(CommonUtils.c(Environment.getDataDirectory().getPath())).a();
    }

    public final CrashlyticsReport.e.d.a.b.c m(cwn cwnVar, int i, int i2) {
        return n(cwnVar, i, i2, 0);
    }

    public final CrashlyticsReport.e.d.a.b.c n(cwn cwnVar, int i, int i2, int i3) {
        String str = cwnVar.b;
        String str2 = cwnVar.a;
        StackTraceElement[] stackTraceElementArr = cwnVar.c;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        cwn cwnVar2 = cwnVar.d;
        if (i3 >= i2) {
            cwn cwnVar3 = cwnVar2;
            while (cwnVar3 != null) {
                cwnVar3 = cwnVar3.d;
                i4++;
            }
        }
        CrashlyticsReport.e.d.a.b.c.AbstractC0235a abstractC0235aD = CrashlyticsReport.e.d.a.b.c.a().f(str).e(str2).c(r(stackTraceElementArr, i)).d(i4);
        if (cwnVar2 != null && i4 == 0) {
            abstractC0235aD.b(n(cwnVar2, i, i2, i3 + 1));
        }
        return abstractC0235aD.a();
    }

    public final CrashlyticsReport.e.d.a.b o(CrashlyticsReport.a aVar) {
        return CrashlyticsReport.e.d.a.b.a().b(aVar).e(w()).c(i()).a();
    }

    public final CrashlyticsReport.e.d.a.b p(cwn cwnVar, Thread thread, int i, int i2, boolean z) {
        return CrashlyticsReport.e.d.a.b.a().f(z(cwnVar, thread, i, z)).d(m(cwnVar, i, i2)).e(w()).c(i()).a();
    }

    public final CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b q(StackTraceElement stackTraceElement, CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a abstractC0241a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC0241a.e(jMax).f(str).b(fileName).d(lineNumber).a();
    }

    public final List<CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b> r(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(q(stackTraceElement, CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.a().c(i)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final CrashlyticsReport.e.a s() {
        return CrashlyticsReport.e.a.a().e(this.b.f()).g(this.c.f).d(this.c.g).f(this.b.a().c()).b(this.c.h.d()).c(this.c.h.e()).a();
    }

    public final CrashlyticsReport.e t(String str, long j) {
        return CrashlyticsReport.e.a().m(j).j(str).h(h).b(s()).l(v()).e(u()).i(3).a();
    }

    public final CrashlyticsReport.e.c u() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iG = g();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jB = CommonUtils.b(this.a);
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        boolean zW = CommonUtils.w();
        int iL = CommonUtils.l();
        return CrashlyticsReport.e.c.a().b(iG).f(Build.MODEL).c(iAvailableProcessors).h(jB).d(blockCount).i(zW).j(iL).e(Build.MANUFACTURER).g(Build.PRODUCT).a();
    }

    public final CrashlyticsReport.e.AbstractC0245e v() {
        return CrashlyticsReport.e.AbstractC0245e.a().d(3).e(Build.VERSION.RELEASE).b(Build.VERSION.CODENAME).c(CommonUtils.x()).a();
    }

    public final CrashlyticsReport.e.d.a.b.AbstractC0236d w() {
        return CrashlyticsReport.e.d.a.b.AbstractC0236d.a().d("0").c("0").b(0L).a();
    }

    public final CrashlyticsReport.e.d.a.b.AbstractC0238e x(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return y(thread, stackTraceElementArr, 0);
    }

    public final CrashlyticsReport.e.d.a.b.AbstractC0238e y(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        return CrashlyticsReport.e.d.a.b.AbstractC0238e.a().d(thread.getName()).c(i).b(r(stackTraceElementArr, i)).a();
    }

    public final List<CrashlyticsReport.e.d.a.b.AbstractC0238e> z(cwn cwnVar, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(y(thread, cwnVar.c, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(x(key, this.d.a(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
