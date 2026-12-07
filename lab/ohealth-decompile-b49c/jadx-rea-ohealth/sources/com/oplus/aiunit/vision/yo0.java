package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.rcc;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class yo0<Data> implements rcc<Uri, Data> {
    public static final int c = 22;
    public final AssetManager a;
    public final a<Data> b;

    public interface a<Data> {
        fy4<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements scc<Uri, AssetFileDescriptor>, a<AssetFileDescriptor> {
        public final AssetManager a;

        public b(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // com.oplus.aiunit.vision.yo0.a
        public fy4<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new hm7(assetManager, str);
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Uri, AssetFileDescriptor> d(okc okcVar) {
            return new yo0(this.a, this);
        }
    }

    public static class c implements scc<Uri, InputStream>, a<InputStream> {
        public final AssetManager a;

        public c(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // com.oplus.aiunit.vision.yo0.a
        public fy4<InputStream> a(AssetManager assetManager, String str) {
            return new pgl(assetManager, str);
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Uri, InputStream> d(okc okcVar) {
            return new yo0(this.a, this);
        }
    }

    public yo0(AssetManager assetManager, a<Data> aVar) {
        this.a = assetManager;
        this.b = aVar;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<Data> a(@NonNull Uri uri, int i, int i2, @NonNull npd npdVar) {
        return new rcc.a<>(new gcd(uri), this.b.a(this.a, uri.toString().substring(c)));
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
