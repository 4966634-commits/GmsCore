package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class ua4 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final int f = 15;
    public static final pa4 g = new pa4();
    public static final Comparator<? super File> h = new Comparator() { // from class: com.oplus.aiunit.vision.qa4
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };
    public static final FilenameFilter i = new FilenameFilter() { // from class: com.oplus.aiunit.vision.ra4
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(NotificationCompat.CATEGORY_EVENT);
        }
    };
    public final AtomicInteger a = new AtomicInteger(0);
    public final vn7 b;
    public final c8i c;
    public final r94 d;

    public ua4(vn7 vn7Var, c8i c8iVar, r94 r94Var) {
        this.b = vn7Var;
        this.c = c8iVar;
        this.d = r94Var;
    }

    public static void D(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void E(File file, String str, long j) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(h(j));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static int f(List<File> list, int i2) {
        int size = list.size();
        for (File file : list) {
            if (size <= i2) {
                break;
            }
            vn7.s(file);
            size--;
        }
        return size;
    }

    public static long h(long j) {
        return j * 1000;
    }

    @NonNull
    public static String m(int i2, boolean z) {
        return NotificationCompat.CATEGORY_EVENT + String.format(Locale.US, "%010d", Integer.valueOf(i2)) + (z ? "_" : "");
    }

    @NonNull
    public static String o(@NonNull String str) {
        return str.substring(0, f);
    }

    public static boolean s(@NonNull String str) {
        return str.startsWith(NotificationCompat.CATEGORY_EVENT) && str.endsWith("_");
    }

    public static boolean t(@NonNull File file, @NonNull String str) {
        return str.startsWith(NotificationCompat.CATEGORY_EVENT) && !str.endsWith("_");
    }

    public static int v(@NonNull File file, @NonNull File file2) {
        return o(file.getName()).compareTo(o(file2.getName()));
    }

    @NonNull
    public static String y(@NonNull File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public final void A(String str, long j) {
        boolean z;
        List<File> listP = this.b.p(str, i);
        if (listP.isEmpty()) {
            m2b.f().i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listP);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z = false;
            for (File file : listP) {
                try {
                    arrayList.add(g.j(y(file)));
                } catch (IOException e2) {
                    m2b.f().l("Could not add event to report for " + file, e2);
                }
                if (z || s(file.getName())) {
                    z = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            B(this.b.o(str, "report"), arrayList, j, z, r7o.j(str, this.b), this.d.d(str));
        } else {
            m2b.f().k("Could not parse event files for session " + str);
        }
    }

    public final void B(@NonNull File file, @NonNull List<CrashlyticsReport.e.d> list, long j, boolean z, @Nullable String str, @Nullable String str2) {
        try {
            pa4 pa4Var = g;
            CrashlyticsReport crashlyticsReportR = pa4Var.L(y(file)).v(j, z, str).p(str2).r(list);
            CrashlyticsReport.e eVarN = crashlyticsReportR.n();
            if (eVarN == null) {
                return;
            }
            m2b.f().b("appQualitySessionId: " + str2);
            D(z ? this.b.j(eVarN.i()) : this.b.l(eVarN.i()), pa4Var.M(crashlyticsReportR));
        } catch (IOException e2) {
            m2b.f().l("Could not synthesize final report file for " + file, e2);
        }
    }

    public final int C(String str, int i2) {
        List<File> listP = this.b.p(str, new FilenameFilter() { // from class: com.oplus.aiunit.vision.sa4
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return ua4.t(file, str2);
            }
        });
        Collections.sort(listP, new Comparator() { // from class: com.oplus.aiunit.vision.ta4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ua4.v((File) obj, (File) obj2);
            }
        });
        return f(listP, i2);
    }

    public final SortedSet<String> e(@Nullable String str) {
        this.b.b();
        SortedSet<String> sortedSetP = p();
        if (str != null) {
            sortedSetP.remove(str);
        }
        if (sortedSetP.size() > 8) {
            while (sortedSetP.size() > 8) {
                String strLast = sortedSetP.last();
                m2b.f().b("Removing session over cap: " + strLast);
                this.b.c(strLast);
                sortedSetP.remove(strLast);
            }
        }
        return sortedSetP;
    }

    public final void g() {
        int i2 = this.c.a().a.b;
        List<File> listN = n();
        int size = listN.size();
        if (size <= i2) {
            return;
        }
        Iterator<File> it = listN.subList(i2, size).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    public void i() {
        j(this.b.m());
        j(this.b.k());
        j(this.b.h());
    }

    public final void j(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    public void k(@Nullable String str, long j) {
        for (String str2 : e(str)) {
            m2b.f().i("Finalizing report for session " + str2);
            A(str2, j);
            this.b.c(str2);
        }
        g();
    }

    public void l(String str, CrashlyticsReport.d dVar, CrashlyticsReport.a aVar) {
        File fileO = this.b.o(str, "report");
        m2b.f().b("Writing native session report for " + str + " to file: " + fileO);
        z(fileO, dVar, str, aVar);
    }

    public final List<File> n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b.k());
        arrayList.addAll(this.b.h());
        Comparator<? super File> comparator = h;
        Collections.sort(arrayList, comparator);
        List<File> listM = this.b.m();
        Collections.sort(listM, comparator);
        arrayList.addAll(listM);
        return arrayList;
    }

    public SortedSet<String> p() {
        return new TreeSet(this.b.d()).descendingSet();
    }

    public long q(String str) {
        return this.b.o(str, "start-time").lastModified();
    }

    public boolean r() {
        return (this.b.m().isEmpty() && this.b.k().isEmpty() && this.b.h().isEmpty()) ? false : true;
    }

    @NonNull
    public List<va4> u() {
        List<File> listN = n();
        ArrayList arrayList = new ArrayList();
        for (File file : listN) {
            try {
                arrayList.add(va4.a(g.L(y(file)), file.getName(), file));
            } catch (IOException e2) {
                m2b.f().l("Could not load report file " + file + "; deleting", e2);
                file.delete();
            }
        }
        return arrayList;
    }

    public void w(@NonNull CrashlyticsReport.e.d dVar, @NonNull String str, boolean z) {
        int i2 = this.c.a().a.a;
        try {
            D(this.b.o(str, m(this.a.getAndIncrement(), z)), g.k(dVar));
        } catch (IOException e2) {
            m2b.f().l("Could not persist event for session " + str, e2);
        }
        C(str, i2);
    }

    public void x(@NonNull CrashlyticsReport crashlyticsReport) {
        CrashlyticsReport.e eVarN = crashlyticsReport.n();
        if (eVarN == null) {
            m2b.f().b("Could not get session for report");
            return;
        }
        String strI = eVarN.i();
        try {
            D(this.b.o(strI, "report"), g.M(crashlyticsReport));
            E(this.b.o(strI, "start-time"), "", eVarN.l());
        } catch (IOException e2) {
            m2b.f().c("Could not persist report for session " + strI, e2);
        }
    }

    public final void z(@NonNull File file, @NonNull CrashlyticsReport.d dVar, @NonNull String str, CrashlyticsReport.a aVar) {
        String strD = this.d.d(str);
        try {
            pa4 pa4Var = g;
            D(this.b.g(str), pa4Var.M(pa4Var.L(y(file)).u(dVar).q(aVar).p(strD)));
        } catch (IOException e2) {
            m2b.f().l("Could not synthesize final native report file for " + file, e2);
        }
    }
}
