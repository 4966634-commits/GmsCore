package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class iim {
    public aq9 a;
    public kji b;

    public class a implements Runnable {
        public final /* synthetic */ Context i;

        public a(Context context) {
            this.i = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap map = new HashMap();
            map.put(ExifInterface.TAG_MODEL, Build.PRODUCT);
            map.put("BrandOS_version", h66.c());
            map.put("SDK_version", Build.VERSION.RELEASE);
            map.put("ROM_version", Build.DISPLAY);
            map.put("RAMSize", String.valueOf(rz5.a().get("MemTotal:")));
            map.put("InternalFreeSpace", String.valueOf(fa1.b() / 1024));
            map.put("App_version", ll0.f(this.i));
            map.put("App_versioncode", String.valueOf(ll0.e(this.i)));
            if (iim.this.a != null) {
                y2b y2bVar = new y2b("BASE_INFO", "record_base_info", (byte) 4, null, map, null);
                if (iim.this.b != null) {
                    iim.this.b.t(y2bVar, iim.this.d());
                } else {
                    iim.this.a.a(y2bVar, iim.this.d());
                }
            }
        }
    }

    public iim(aq9 aq9Var, kji kjiVar) {
        this.a = aq9Var;
        this.b = kjiVar;
    }

    public final void c(Context context) {
        zbn.a(new a(context));
    }

    public int d() {
        return 104;
    }

    public void e(Context context) {
        c(context);
    }
}
