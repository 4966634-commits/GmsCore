package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.rcc;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public class p4o<Data> implements rcc<Uri, Data> {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    public final rcc<gf8, Data> a;

    public static class a implements scc<Uri, InputStream> {
        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Uri, InputStream> d(okc okcVar) {
            return new p4o(okcVar.d(gf8.class, InputStream.class));
        }
    }

    public p4o(rcc<gf8, Data> rccVar) {
        this.a = rccVar;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<Data> a(@NonNull Uri uri, int i, int i2, @NonNull npd npdVar) {
        return this.a.a(new gf8(uri.toString()), i, i2, npdVar);
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Uri uri) {
        return b.contains(uri.getScheme());
    }
}
