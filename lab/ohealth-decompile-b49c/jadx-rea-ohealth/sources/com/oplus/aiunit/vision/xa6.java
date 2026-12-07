package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.aiunit.vision.ra6;
import com.oplus.aiunit.vision.va6;
import java.io.File;
import java.io.IOException;

/* loaded from: classes9.dex */
public class xa6 implements ra6 {
    public final File b;
    public final long c;
    public va6 e;
    public final ua6 d = new ua6();
    public final uoh a = new uoh();

    @Deprecated
    public xa6(File file, long j) {
        this.b = file;
        this.c = j;
    }

    public static ra6 c(File file, long j) {
        return new xa6(file, j);
    }

    @Override // com.oplus.aiunit.vision.ra6
    public File a(nka nkaVar) {
        String strB = this.a.b(nkaVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + nkaVar);
        }
        try {
            va6.e eVarR0 = d().r0(strB);
            if (eVarR0 != null) {
                return eVarR0.a(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.ra6
    public void b(nka nkaVar, ra6.b bVar) {
        va6 va6VarD;
        String strB = this.a.b(nkaVar);
        this.d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + nkaVar);
            }
            try {
                va6VarD = d();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            if (va6VarD.r0(strB) != null) {
                return;
            }
            va6.c cVarO0 = va6VarD.o0(strB);
            if (cVarO0 == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + strB);
            }
            try {
                if (bVar.a(cVarO0.f(0))) {
                    cVarO0.e();
                }
                cVarO0.b();
            } catch (Throwable th) {
                cVarO0.b();
                throw th;
            }
        } finally {
            this.d.b(strB);
        }
    }

    public final synchronized va6 d() throws IOException {
        try {
            if (this.e == null) {
                this.e = va6.t0(this.b, 1, 1, this.c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }
}
