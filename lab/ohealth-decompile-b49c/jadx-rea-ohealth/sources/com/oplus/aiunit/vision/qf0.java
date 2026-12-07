package com.oplus.aiunit.vision;

import android.os.IInterface;
import androidx.annotation.NonNull;
import com.heytap.health.annotation.ProcessName;
import java.util.concurrent.Semaphore;

/* loaded from: classes7.dex */
public class qf0 {
    public final Class<? extends vo9<? extends IInterface>> a;
    public final String b;
    public final ProcessName c;
    public final Semaphore d;
    public final ze1 e;

    public qf0(Class<? extends vo9<? extends IInterface>> cls, String str, ProcessName processName, int i, ze1 ze1Var) {
        this.a = cls;
        this.b = str;
        this.c = processName;
        this.d = new Semaphore(i);
        this.e = ze1Var;
    }

    @NonNull
    public String toString() {
        return this.b + " -> " + this.a + " proc=" + this.c + " strategy=" + this.e;
    }
}
