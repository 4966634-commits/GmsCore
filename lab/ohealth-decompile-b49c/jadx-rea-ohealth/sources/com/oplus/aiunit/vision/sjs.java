package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public final class sjs {

    @Nullable
    public static ojs a;

    public static synchronized ois a(vhs vhsVar) {
        try {
            if (a == null) {
                a = new ojs(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ois) a.b(vhsVar);
    }

    public static synchronized ois b(String str) {
        return a(vhs.d("vision-common").c());
    }
}
