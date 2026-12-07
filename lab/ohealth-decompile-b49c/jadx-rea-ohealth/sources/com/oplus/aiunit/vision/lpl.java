package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.rcc;
import java.io.File;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class lpl<Data> implements rcc<String, Data> {
    public final rcc<Uri, Data> a;

    public static final class a implements scc<String, AssetFileDescriptor> {
        @Override // com.oplus.aiunit.vision.scc
        public rcc<String, AssetFileDescriptor> d(@NonNull okc okcVar) {
            return new lpl(okcVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements scc<String, ParcelFileDescriptor> {
        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<String, ParcelFileDescriptor> d(@NonNull okc okcVar) {
            return new lpl(okcVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements scc<String, InputStream> {
        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<String, InputStream> d(@NonNull okc okcVar) {
            return new lpl(okcVar.d(Uri.class, InputStream.class));
        }
    }

    public lpl(rcc<Uri, Data> rccVar) {
        this.a = rccVar;
    }

    @Nullable
    public static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? f(str) : uri;
    }

    public static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<Data> a(@NonNull String str, int i, int i2, @NonNull npd npdVar) {
        Uri uriE = e(str);
        if (uriE == null || !this.a.b(uriE)) {
            return null;
        }
        return this.a.a(uriE, i, i2, npdVar);
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull String str) {
        return true;
    }
}
