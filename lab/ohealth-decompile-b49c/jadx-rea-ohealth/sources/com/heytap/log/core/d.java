package com.heytap.log.core;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.core.LoganModel;
import com.oplus.aiunit.vision.dyn;
import com.oplus.aiunit.vision.lji;
import com.oplus.aiunit.vision.tzp;
import com.oplus.aiunit.vision.wn7;
import com.oplus.aiunit.vision.xfd;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes2.dex */
public class d extends Thread {
    public String A;
    public xfd C;
    public final lji D;
    public final String E;
    public String F;
    public String G;
    public long H;
    public com.heytap.log.a I;
    public boolean L;
    public final wn7 j;
    public final wn7 k;
    public File m;
    public File n;
    public long o;
    public long p;
    public c q;
    public c r;
    public LinkedBlockingQueue<LoganModel> s;
    public String t;
    public String u;
    public String v;
    public long w;
    public long x;
    public long y;
    public String z;
    public final Object i = new Object();
    public volatile boolean l = true;
    public ConcurrentLinkedQueue<LoganModel> B = new ConcurrentLinkedQueue<>();

    public class a implements xfd {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.xfd
        public void a(String str, int i) {
            if (d.this.C != null) {
                d.this.C.a(str, i);
            }
        }
    }

    public class b implements xfd {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.xfd
        public void a(String str, int i) {
            if (d.this.C != null) {
                d.this.C.a(str, i);
            }
        }
    }

    public d(com.heytap.log.a aVar, LinkedBlockingQueue<LoganModel> linkedBlockingQueue, String str, String str2, long j, long j2, long j3, String str3, String str4, String str5, long j4) {
        String str6 = File.separator + "kws";
        this.E = str6;
        this.L = false;
        this.I = aVar;
        this.s = linkedBlockingQueue;
        this.t = str;
        this.u = str2;
        this.v = str5;
        this.w = j;
        this.x = j2;
        this.y = j3;
        this.z = str3;
        this.A = str4;
        this.j = new wn7();
        this.D = new lji();
        this.k = new wn7();
        this.F = str + str6;
        this.G = str2 + str6;
        this.H = j4;
    }

    public final void b(LoganModel loganModel) throws IOException {
        if (loganModel == null || !loganModel.a()) {
            return;
        }
        if (this.q == null) {
            c cVar = new c();
            this.q = cVar;
            cVar.setOnLoganProtocolStatus(new a());
            this.q.logan_init(dyn.a(this.t), dyn.a(this.u), (int) this.x, this.z, this.A, this.I.p().n());
            this.q.logan_debug(this.I.h);
        }
        LoganModel.Action action = loganModel.a;
        if (action == LoganModel.Action.WRITE) {
            k(loganModel.c);
        } else {
            if (action == LoganModel.Action.SEND) {
                throw null;
            }
            if (action == LoganModel.Action.FLUSH) {
                i();
                LoganModel.a aVar = loganModel.b;
                if (aVar != null) {
                    aVar.onComplete();
                }
            }
        }
        c(loganModel);
    }

    public final void c(LoganModel loganModel) throws IOException {
        if (loganModel == null || !loganModel.a()) {
            return;
        }
        if (this.r == null) {
            c cVar = new c();
            this.r = cVar;
            cVar.setOnLoganProtocolStatus(new b());
            this.r.logan_init(dyn.a(this.F), dyn.a(this.G), (int) this.x, this.z, this.A, this.I.p().n());
            this.r.logan_debug(this.I.h);
        }
        LoganModel.Action action = loganModel.a;
        LoganModel.Action action2 = LoganModel.Action.WRITE;
        if (action != action2 || loganModel.c.h) {
            if (action == action2) {
                l(loganModel.c, this.r);
            } else if (action == LoganModel.Action.FLUSH) {
                j(this.r);
            }
        }
    }

    public final boolean d(long j) {
        File[] fileArrListFiles;
        File file = new File(this.u);
        if (!file.isDirectory()) {
            return true;
        }
        try {
            fileArrListFiles = file.listFiles();
        } catch (Exception unused) {
            this.I.j("HLog", "delete Expired File failure !");
            fileArrListFiles = null;
        }
        File[] fileArr = fileArrListFiles;
        if (fileArr == null) {
            return true;
        }
        long length = 0;
        for (File file2 : fileArr) {
            if (file2 != null) {
                try {
                    if (file2.getName().split("\\.")[0].split("_").length >= 5) {
                        length += file2.length();
                    }
                } catch (Exception e) {
                    this.I.j("HLog_LoganThread", "allDog3sFilsSizeValid : " + e.toString());
                }
            }
        }
        if (this.I.C()) {
            this.I.h("HLog", "allDog3sFilsSizeValid maxLimitFile : " + j);
            this.I.h("HLog", "allDog3sFilsSizeValid dogsSize : " + length);
        }
        return j - length > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void e() {
        c cVar;
        c cVar2 = this.q;
        if (cVar2 != null) {
            try {
                try {
                    cVar2.logan_clean();
                } catch (Exception e) {
                    Log.e("HLog_LoganThread", "Error cleaning main logan protocol: " + e.getMessage());
                }
                cVar = this.r;
                if (cVar != null) {
                    try {
                        try {
                            cVar.logan_clean();
                        } catch (Exception e2) {
                            Log.e("HLog_LoganThread", "Error cleaning key logan protocol: " + e2.getMessage());
                        }
                    } finally {
                        this.r = null;
                    }
                }
            } finally {
                this.q = null;
            }
        } else {
            cVar = this.r;
            if (cVar != null) {
            }
        }
    }

    public final void f(long j) {
        File[] fileArrListFiles;
        File file = new File(this.u);
        if (file.isDirectory()) {
            try {
                fileArrListFiles = file.listFiles();
            } catch (Exception unused) {
                this.I.j("HLog", "delete Expired File failure !");
                fileArrListFiles = null;
            }
            File[] fileArr = fileArrListFiles;
            if (fileArr != null) {
                for (File file2 : fileArr) {
                    if (file2 != null) {
                        try {
                            String[] strArrSplit = file2.getName().split("\\.")[0].split("_");
                            if (strArrSplit.length >= 5) {
                                long time = new SimpleDateFormat("yyyy-MM-dd-HH").parse(strArrSplit[strArrSplit.length - 4] + "-" + strArrSplit[strArrSplit.length - 3] + "-" + strArrSplit[strArrSplit.length - 2] + "-" + strArrSplit[strArrSplit.length - 1]).getTime();
                                if (time <= j) {
                                    this.I.h("HLog_LoganThread", file2.getName() + "被删除");
                                    file2.delete();
                                } else if (time <= System.currentTimeMillis() - 3600000) {
                                    double length = (file2.length() / 1024) / 1024;
                                    long j2 = this.x;
                                    if (length > j2 + (j2 * 0.5d)) {
                                        this.I.h("HLog_LoganThread", file2.getName() + "被删除");
                                        file2.delete();
                                    }
                                }
                            }
                        } catch (Exception e) {
                            this.I.j("HLog_LoganThread", "deleteExpiredFile : " + e.toString());
                        }
                    }
                }
            }
        }
    }

    public final void g(long j, String str) {
        File[] fileArrListFiles;
        File file = new File(str);
        if (file.isDirectory()) {
            try {
                fileArrListFiles = file.listFiles();
            } catch (Exception unused) {
                this.I.j("HLog", "delete Expired File failure !");
                fileArrListFiles = null;
            }
            File[] fileArr = fileArrListFiles;
            if (fileArr != null) {
                for (File file2 : fileArr) {
                    if (file2 != null) {
                        try {
                            String[] strArrSplit = file2.getName().split("\\.")[0].split("_");
                            if (strArrSplit.length >= 5) {
                                long time = new SimpleDateFormat("yyyy-MM-dd-HH").parse(strArrSplit[strArrSplit.length - 4] + "-" + strArrSplit[strArrSplit.length - 3] + "-" + strArrSplit[strArrSplit.length - 2] + "-" + strArrSplit[strArrSplit.length - 1]).getTime();
                                if (time <= j) {
                                    this.I.h("HLog_LoganThread", file2.getName() + "被删除");
                                    file2.delete();
                                } else if (time <= System.currentTimeMillis() - 3600000) {
                                    double length = (file2.length() / 1024) / 1024;
                                    long j2 = this.x;
                                    if (length > j2 + (j2 * 0.5d)) {
                                        this.I.h("HLog_LoganThread", file2.getName() + "被删除");
                                        file2.delete();
                                    }
                                }
                            }
                        } catch (Exception e) {
                            this.I.j("HLog_LoganThread", "deleteExpiredFile : " + e.toString());
                        }
                    }
                }
            }
        }
    }

    public final boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        List<File> listN = n(new File(str));
        if (listN.size() == 1) {
            return false;
        }
        File file = null;
        long j = Long.MAX_VALUE;
        for (File file2 : listN) {
            long jLastModified = file2.lastModified();
            if (jLastModified < j) {
                file = file2;
                j = jLastModified;
            }
        }
        return file != null && file.exists() && file.delete();
    }

    public synchronized void i() {
        try {
            c cVar = this.q;
            if (cVar != null) {
                cVar.logan_flush();
            }
            c cVar2 = this.r;
            if (cVar2 != null) {
                cVar2.logan_flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void j(c cVar) {
        if (cVar != null) {
            cVar.logan_flush();
        }
    }

    public final void k(tzp tzpVar) throws IOException {
        if (this.m == null) {
            this.m = new File(this.u);
        }
        if (this.j.f()) {
            this.q.logan_flush();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.w;
            f(j);
            g(j, this.G);
            this.q.logan_open(this.j.b(this.v, jCurrentTimeMillis));
            this.L = false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (jCurrentTimeMillis2 - this.o > 300000) {
            this.o = System.currentTimeMillis();
            o();
        }
        if (jCurrentTimeMillis2 - this.p > 60000) {
            this.p = System.currentTimeMillis();
            String strB = this.j.b(this.v, jCurrentTimeMillis2);
            if (!TextUtils.isEmpty(this.u) && !TextUtils.isEmpty(strB)) {
                File file = new File(this.u + File.separator + strB);
                if (file.isFile() && file.length() > this.x * 1048576) {
                    this.L = true;
                }
            }
        }
        if (this.L) {
            return;
        }
        String strA = this.D.a(tzpVar.a, tzpVar.c, tzpVar.b, null);
        c cVar = this.q;
        if (cVar == null) {
            return;
        }
        cVar.logan_write(tzpVar.g, strA, tzpVar.f, tzpVar.e, tzpVar.d);
    }

    public final void l(tzp tzpVar, c cVar) throws IOException {
        if (this.n == null) {
            this.n = new File(this.G);
        }
        if (this.k.f()) {
            cVar.logan_flush();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.w;
            f(j);
            g(j, this.G);
            cVar.logan_open(this.k.b(this.v, jCurrentTimeMillis));
            this.L = false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (jCurrentTimeMillis2 - this.o > 300000) {
            this.o = System.currentTimeMillis();
            o();
        }
        if (jCurrentTimeMillis2 - this.p > 60000) {
            this.p = System.currentTimeMillis();
            String strB = this.j.b(this.v, jCurrentTimeMillis2);
            if (!TextUtils.isEmpty(this.u) && !TextUtils.isEmpty(strB)) {
                File file = new File(this.u + File.separator + strB);
                if (file.isFile() && file.length() > this.x * 1048576) {
                    this.L = true;
                }
            }
        }
        if (this.L) {
            return;
        }
        String strA = tzpVar.c;
        lji ljiVar = this.D;
        if (ljiVar != null) {
            strA = ljiVar.a(tzpVar.a, strA, tzpVar.b, null);
        }
        cVar.logan_write(tzpVar.g, strA, tzpVar.f, tzpVar.e, tzpVar.d);
    }

    public final boolean m() {
        try {
            StatFs statFs = new StatFs(this.u);
            long availableBlocks = statFs.getAvailableBlocks() * statFs.getBlockSize();
            if (this.I.C()) {
                this.I.h("HLog_LoganThread", "current sdkcard size : " + availableBlocks + " config min size : " + this.y);
            }
            return availableBlocks > this.y;
        } catch (IllegalArgumentException e) {
            this.I.j("HLog_LoganThread", "isCanWriteSDCard : " + e.toString());
            return false;
        }
    }

    public final List<File> n(File file) {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList.add(file2);
                } else if (file2.isDirectory()) {
                    arrayList.addAll(n(file2));
                }
            }
        }
        return arrayList;
    }

    public final void o() {
        while (!d(this.H) && h(this.u)) {
        }
        while (!m() && h(this.u)) {
        }
    }

    public void p(xfd xfdVar) {
        this.C = xfdVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException, IOException {
        super.run();
        while (this.l) {
            try {
                LoganModel loganModelTake = this.s.take();
                this.I.i();
                if (loganModelTake != null) {
                    b(loganModelTake);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        e();
        Log.e("HLog_LoganThread", "***********************************************");
        Log.e("HLog_LoganThread", "*******************LoganThread线程退出*****************");
        Log.e("HLog_LoganThread", "***********************************************");
    }
}
