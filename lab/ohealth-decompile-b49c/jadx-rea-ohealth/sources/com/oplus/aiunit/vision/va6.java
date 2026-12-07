package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.os.StrictMode;
import com.heytap.sporthealth.blib.Consistents;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class va6 implements Closeable, AutoCloseable {
    public final File i;
    public final File j;
    public final File k;
    public final File l;
    public final int m;
    public long n;
    public final int o;
    public Writer q;
    public int s;
    public long p = 0;
    public final LinkedHashMap<String, d> r = new LinkedHashMap<>(0, 0.75f, true);
    public long t = 0;
    public final ThreadPoolExecutor u = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    public final Callable<Void> v = new a();

    public class a implements Callable<Void> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (va6.this) {
                try {
                    if (va6.this.q == null) {
                        return null;
                    }
                    va6.this.A0();
                    if (va6.this.s0()) {
                        va6.this.x0();
                        va6.this.s = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class b implements ThreadFactory {
        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public final class c {
        public final d a;
        public final boolean[] b;
        public boolean c;

        public /* synthetic */ c(va6 va6Var, d dVar, a aVar) {
            this(dVar);
        }

        public void a() throws IOException {
            va6.this.l0(this, false);
        }

        public void b() {
            if (this.c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() throws IOException {
            va6.this.l0(this, true);
            this.c = true;
        }

        public File f(int i) throws IOException {
            File fileK;
            synchronized (va6.this) {
                try {
                    if (this.a.f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.a.e) {
                        this.b[i] = true;
                    }
                    fileK = this.a.k(i);
                    va6.this.i.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileK;
        }

        public c(d dVar) {
            this.a = dVar;
            this.b = dVar.e ? null : new boolean[va6.this.o];
        }
    }

    public final class d {
        public final String a;
        public final long[] b;
        public File[] c;
        public File[] d;
        public boolean e;
        public c f;
        public long g;

        public /* synthetic */ d(va6 va6Var, String str, a aVar) {
            this(str);
        }

        public File j(int i) {
            return this.c[i];
        }

        public File k(int i) {
            return this.d[i];
        }

        public String l() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public final IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public final void n(String[] strArr) throws IOException {
            if (strArr.length != va6.this.o) {
                throw m(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public d(String str) {
            this.a = str;
            this.b = new long[va6.this.o];
            this.c = new File[va6.this.o];
            this.d = new File[va6.this.o];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < va6.this.o; i++) {
                sb.append(i);
                this.c[i] = new File(va6.this.i, sb.toString());
                sb.append(".tmp");
                this.d[i] = new File(va6.this.i, sb.toString());
                sb.setLength(length);
            }
        }
    }

    public final class e {
        public final String a;
        public final long b;
        public final long[] c;
        public final File[] d;

        public /* synthetic */ e(va6 va6Var, String str, long j, File[] fileArr, long[] jArr, a aVar) {
            this(str, j, fileArr, jArr);
        }

        public File a(int i) {
            return this.d[i];
        }

        public e(String str, long j, File[] fileArr, long[] jArr) {
            this.a = str;
            this.b = j;
            this.d = fileArr;
            this.c = jArr;
        }
    }

    public va6(File file, int i, int i2, long j) {
        this.i = file;
        this.m = i;
        this.j = new File(file, "journal");
        this.k = new File(file, "journal.tmp");
        this.l = new File(file, "journal.bkp");
        this.o = i2;
        this.n = j;
    }

    @TargetApi(26)
    public static void g0(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void n0(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    public static void q0(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static va6 t0(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                z0(file2, file3, false);
            }
        }
        va6 va6Var = new va6(file, i, i2, j);
        if (va6Var.j.exists()) {
            try {
                va6Var.v0();
                va6Var.u0();
                return va6Var;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                va6Var.m0();
            }
        }
        file.mkdirs();
        va6 va6Var2 = new va6(file, i, i2, j);
        va6Var2.x0();
        return va6Var2;
    }

    public static void z0(File file, File file2, boolean z) throws IOException {
        if (z) {
            n0(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public final void A0() throws IOException {
        while (this.p > this.n) {
            y0(this.r.entrySet().iterator().next().getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.q == null) {
                return;
            }
            Iterator it = new ArrayList(this.r.values()).iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar.f != null) {
                    dVar.f.a();
                }
            }
            A0();
            g0(this.q);
            this.q = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void f0() {
        if (this.q == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void l0(c cVar, boolean z) throws IOException {
        d dVar = cVar.a;
        if (dVar.f != cVar) {
            throw new IllegalStateException();
        }
        if (z && !dVar.e) {
            for (int i = 0; i < this.o; i++) {
                if (!cVar.b[i]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!dVar.k(i).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.o; i2++) {
            File fileK = dVar.k(i2);
            if (!z) {
                n0(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i2);
                fileK.renameTo(fileJ);
                long j = dVar.b[i2];
                long length = fileJ.length();
                dVar.b[i2] = length;
                this.p = (this.p - j) + length;
            }
        }
        this.s++;
        dVar.f = null;
        if (dVar.e || z) {
            dVar.e = true;
            this.q.append((CharSequence) "CLEAN");
            this.q.append(' ');
            this.q.append((CharSequence) dVar.a);
            this.q.append((CharSequence) dVar.l());
            this.q.append('\n');
            if (z) {
                long j2 = this.t;
                this.t = 1 + j2;
                dVar.g = j2;
            }
        } else {
            this.r.remove(dVar.a);
            this.q.append((CharSequence) "REMOVE");
            this.q.append(' ');
            this.q.append((CharSequence) dVar.a);
            this.q.append('\n');
        }
        q0(this.q);
        if (this.p > this.n || s0()) {
            this.u.submit(this.v);
        }
    }

    public void m0() throws IOException {
        close();
        m9o.b(this.i);
    }

    public c o0(String str) throws IOException {
        return p0(str, -1L);
    }

    public final synchronized c p0(String str, long j) throws IOException {
        f0();
        d dVar = this.r.get(str);
        a aVar = null;
        if (j != -1 && (dVar == null || dVar.g != j)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.r.put(str, dVar);
        } else if (dVar.f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f = cVar;
        this.q.append((CharSequence) "DIRTY");
        this.q.append(' ');
        this.q.append((CharSequence) str);
        this.q.append('\n');
        q0(this.q);
        return cVar;
    }

    public synchronized e r0(String str) throws IOException {
        va6 va6Var;
        Throwable th;
        try {
            try {
                f0();
                d dVar = this.r.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.e) {
                    return null;
                }
                for (File file : dVar.c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        va6Var = this;
                        throw th;
                    }
                }
                this.s++;
                this.q.append((CharSequence) "READ");
                this.q.append(' ');
                this.q.append((CharSequence) str);
                this.q.append('\n');
                if (s0()) {
                    this.u.submit(this.v);
                }
                return new e(this, str, dVar.g, dVar.c, dVar.b, null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            va6Var = this;
            th = th;
            throw th;
        }
    }

    public final boolean s0() {
        int i = this.s;
        return i >= 2000 && i >= this.r.size();
    }

    public final void u0() throws IOException {
        n0(this.k);
        Iterator<d> it = this.r.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i = 0;
            if (next.f == null) {
                while (i < this.o) {
                    this.p += next.b[i];
                    i++;
                }
            } else {
                next.f = null;
                while (i < this.o) {
                    n0(next.j(i));
                    n0(next.k(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void v0() throws IOException {
        cpl cplVar = new cpl(new FileInputStream(this.j), m9o.a);
        try {
            String strC = cplVar.C();
            String strC2 = cplVar.C();
            String strC3 = cplVar.C();
            String strC4 = cplVar.C();
            String strC5 = cplVar.C();
            if (!"libcore.io.DiskLruCache".equals(strC) || !"1".equals(strC2) || !Integer.toString(this.m).equals(strC3) || !Integer.toString(this.o).equals(strC4) || !"".equals(strC5)) {
                throw new IOException("unexpected journal header: [" + strC + Consistents.SPLIT_DOS + strC2 + Consistents.SPLIT_DOS + strC4 + Consistents.SPLIT_DOS + strC5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    w0(cplVar.C());
                    i++;
                } catch (EOFException unused) {
                    this.s = i - this.r.size();
                    if (cplVar.B()) {
                        x0();
                    } else {
                        this.q = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.j, true), m9o.a));
                    }
                    m9o.a(cplVar);
                    return;
                }
            }
        } catch (Throwable th) {
            m9o.a(cplVar);
            throw th;
        }
    }

    public final void w0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.r.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        d dVar = this.r.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.r.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.e = true;
            dVar.f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public final synchronized void x0() throws IOException {
        try {
            Writer writer = this.q;
            if (writer != null) {
                g0(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.k), m9o.a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.m));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.o));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.r.values()) {
                    if (dVar.f != null) {
                        bufferedWriter.write("DIRTY " + dVar.a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.a + dVar.l() + '\n');
                    }
                }
                g0(bufferedWriter);
                if (this.j.exists()) {
                    z0(this.j, this.l, true);
                }
                z0(this.k, this.j, false);
                this.l.delete();
                this.q = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.j, true), m9o.a));
            } catch (Throwable th) {
                g0(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean y0(String str) throws IOException {
        try {
            f0();
            d dVar = this.r.get(str);
            if (dVar != null && dVar.f == null) {
                for (int i = 0; i < this.o; i++) {
                    File fileJ = dVar.j(i);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.p -= dVar.b[i];
                    dVar.b[i] = 0;
                }
                this.s++;
                this.q.append((CharSequence) "REMOVE");
                this.q.append(' ');
                this.q.append((CharSequence) str);
                this.q.append('\n');
                this.r.remove(str);
                if (s0()) {
                    this.u.submit(this.v);
                }
                return true;
            }
            return false;
        } finally {
        }
    }
}
