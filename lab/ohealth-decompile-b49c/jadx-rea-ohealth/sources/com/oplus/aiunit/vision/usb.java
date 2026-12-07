package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.rcc;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class usb implements rcc<Uri, InputStream> {
    public final Context a;

    public static class a implements scc<Uri, InputStream> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Uri, InputStream> d(okc okcVar) {
            return new usb(this.a);
        }
    }

    public usb(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<InputStream> a(@NonNull Uri uri, int i, int i2, @NonNull npd npdVar) {
        if (vsb.e(i, i2)) {
            return new rcc.a<>(new gcd(uri), gcn.d(this.a, uri));
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Uri uri) {
        return vsb.b(uri);
    }
}
