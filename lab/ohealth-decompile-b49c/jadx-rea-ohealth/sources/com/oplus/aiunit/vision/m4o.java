package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.rcc;
import java.io.InputStream;
import java.net.URL;

/* loaded from: classes9.dex */
public class m4o implements rcc<URL, InputStream> {
    public final rcc<gf8, InputStream> a;

    public static class a implements scc<URL, InputStream> {
        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<URL, InputStream> d(okc okcVar) {
            return new m4o(okcVar.d(gf8.class, InputStream.class));
        }
    }

    public m4o(rcc<gf8, InputStream> rccVar) {
        this.a = rccVar;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<InputStream> a(@NonNull URL url, int i, int i2, @NonNull npd npdVar) {
        return this.a.a(new gf8(url), i, i2, npdVar);
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull URL url) {
        return true;
    }
}
