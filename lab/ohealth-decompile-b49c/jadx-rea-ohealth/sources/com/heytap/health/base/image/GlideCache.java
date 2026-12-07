package com.heytap.health.base.image;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bumptech.glide.Registry;
import com.bumptech.glide.a;
import com.bumptech.glide.b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ph0;
import com.oplus.aiunit.vision.ta6;
import com.oplus.aiunit.vision.wa6;
import com.oplus.aiunit.vision.xyg;
import java.io.File;

/* loaded from: classes8.dex */
public class GlideCache extends ph0 {
    @Override // com.oplus.aiunit.vision.eta
    public void a(Context context, a aVar, Registry registry) {
        super.a(context, aVar, registry);
    }

    @Override // com.oplus.aiunit.vision.ph0
    @SuppressLint({"ObsoleteSdkInt"})
    public void b(Context context, b bVar) {
        if (i1f.c()) {
            bVar.d(new wa6(hp7.j() + "/SportHealth/Medal/Picture", 209715200));
        } else {
            File[] externalMediaDirs = jf8.a().getExternalMediaDirs();
            File file = (externalMediaDirs == null || externalMediaDirs.length <= 0) ? null : externalMediaDirs[0];
            if (file == null) {
                f2b.o("GlideCache", "glide cache, file dir is null");
                return;
            }
            bVar.d(new wa6(new File(file.getAbsolutePath(), "SportHealth/Medal/Picture").getAbsolutePath(), 209715200));
        }
        bVar.c(new xyg().f(ta6.b));
    }
}
