package com.heytap.health.oaf;

import android.content.Context;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mad;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.r6p;

@Keep
/* loaded from: classes10.dex */
public class OafInitializer {
    public static void init(final Context context) {
        f2b.c("OafInitializer", "init: ");
        final boolean z = !ml0.s();
        r6p.e(z);
        com.heytap.health.adaptersdk.a.i().j(context);
        mad.e(new Runnable() { // from class: com.oplus.aiunit.vision.bad
            @Override // java.lang.Runnable
            public final void run() {
                yc9.InitApi.b(context, z);
            }
        });
    }
}
