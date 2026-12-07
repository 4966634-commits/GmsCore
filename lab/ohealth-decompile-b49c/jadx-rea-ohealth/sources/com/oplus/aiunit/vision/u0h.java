package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.rcc;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes9.dex */
public final class u0h<DataT> implements rcc<Uri, DataT> {
    public final Context a;
    public final rcc<Integer, DataT> b;

    public static final class a implements scc<Uri, AssetFileDescriptor> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Uri, AssetFileDescriptor> d(@NonNull okc okcVar) {
            return new u0h(this.a, okcVar.d(Integer.class, AssetFileDescriptor.class));
        }
    }

    public static final class b implements scc<Uri, InputStream> {
        public final Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Uri, InputStream> d(@NonNull okc okcVar) {
            return new u0h(this.a, okcVar.d(Integer.class, InputStream.class));
        }
    }

    public u0h(Context context, rcc<Integer, DataT> rccVar) {
        this.a = context.getApplicationContext();
        this.b = rccVar;
    }

    public static scc<Uri, AssetFileDescriptor> e(Context context) {
        return new a(context);
    }

    public static scc<Uri, InputStream> f(Context context) {
        return new b(context);
    }

    @Override // com.oplus.aiunit.vision.rcc
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<DataT> a(@NonNull Uri uri, int i, int i2, @NonNull npd npdVar) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return g(uri, i, i2, npdVar);
        }
        if (pathSegments.size() == 2) {
            return h(uri, i, i2, npdVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.a.getPackageName().equals(uri.getAuthority());
    }

    @Nullable
    public final rcc.a<DataT> g(@NonNull Uri uri, int i, int i2, @NonNull npd npdVar) throws NumberFormatException {
        try {
            int i3 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i3 != 0) {
                return this.b.a(Integer.valueOf(i3), i, i2, npdVar);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e);
            }
            return null;
        }
    }

    @Nullable
    public final rcc.a<DataT> h(@NonNull Uri uri, int i, int i2, @NonNull npd npdVar) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.a.getPackageName());
        if (identifier != 0) {
            return this.b.a(Integer.valueOf(identifier), i, i2, npdVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }
}
