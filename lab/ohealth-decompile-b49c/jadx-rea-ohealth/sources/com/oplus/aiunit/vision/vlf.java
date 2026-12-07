package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.getkeepsafe.relinker.MissingLibraryException;
import com.oplus.aiunit.vision.ulf;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes9.dex */
public class vlf {
    public final Set<String> a;
    public final ulf.b b;
    public final ulf.a c;
    public boolean d;
    public boolean e;

    public class a implements Runnable {
        public final /* synthetic */ Context i;
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;

        public a(Context context, String str, String str2, ulf.c cVar) {
            this.i = context;
            this.j = str;
            this.k = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            try {
                vlf.this.g(this.i, this.j, this.k);
                throw null;
            } catch (MissingLibraryException unused) {
                throw null;
            } catch (UnsatisfiedLinkError unused2) {
                throw null;
            }
        }
    }

    public class b implements FilenameFilter {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.a);
        }
    }

    public vlf() {
        this(new lim(), new gg0());
    }

    public void b(Context context, String str, String str2) {
        File fileC = c(context);
        File fileD = d(context, str, str2);
        File[] fileArrListFiles = fileC.listFiles(new b(this.b.e(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.d || !file.getAbsolutePath().equals(fileD.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    public File c(Context context) {
        return context.getDir("lib", 0);
    }

    public File d(Context context, String str, String str2) {
        String strE = this.b.e(str);
        if (s8n.a(str2)) {
            return new File(c(context), strE);
        }
        return new File(c(context), strE + "." + str2);
    }

    public void e(Context context, String str) {
        f(context, str, null, null);
    }

    public void f(Context context, String str, String str2, ulf.c cVar) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (s8n.a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        i("Beginning load of %s...", str);
        if (cVar == null) {
            g(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, cVar)).start();
        }
    }

    public final void g(Context context, String str, String str2) throws Throwable {
        vlf vlfVar;
        Context context2;
        dv6 dv6Var;
        Throwable th;
        if (this.a.contains(str) && !this.d) {
            i("%s already loaded previously!", str);
            return;
        }
        try {
            this.b.a(str);
            this.a.add(str);
            i("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            i("Loading the library normally failed: %s", Log.getStackTraceString(e));
            i("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileD = d(context, str, str2);
            if (!fileD.exists() || this.d) {
                if (this.d) {
                    i("Forcing a re-link of %s (%s)...", str, str2);
                }
                b(context, str, str2);
                vlfVar = this;
                context2 = context;
                this.c.a(context2, this.b.c(), this.b.e(str), fileD, vlfVar);
            } else {
                vlfVar = this;
                context2 = context;
            }
            try {
                if (vlfVar.e) {
                    try {
                        dv6Var = new dv6(fileD);
                        try {
                            List<String> listB = dv6Var.B();
                            dv6Var.close();
                            Iterator<String> it = listB.iterator();
                            while (it.hasNext()) {
                                vlfVar.e(context2, vlfVar.b.b(it.next()));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            dv6Var.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        dv6Var = null;
                        th = th3;
                    }
                }
            } catch (IOException unused) {
            }
            vlfVar.b.d(fileD.getAbsolutePath());
            vlfVar.a.add(str);
            vlfVar.i("%s (%s) was re-linked!", str, str2);
        }
    }

    public void h(String str) {
    }

    public void i(String str, Object... objArr) {
        h(String.format(Locale.US, str, objArr));
    }

    public vlf(ulf.b bVar, ulf.a aVar) {
        this.a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.b = bVar;
        this.c = aVar;
    }
}
