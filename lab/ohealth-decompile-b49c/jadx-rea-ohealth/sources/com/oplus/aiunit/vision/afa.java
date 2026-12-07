package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.wa6;
import java.io.File;

/* loaded from: classes9.dex */
public final class afa extends wa6 {

    public class a implements wa6.b {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.wa6.b
        public File a() {
            File cacheDir = this.a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.b != null ? new File(cacheDir, this.b) : cacheDir;
        }
    }

    public afa(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public afa(Context context, String str, long j) {
        super(new a(context, str), j);
    }
}
