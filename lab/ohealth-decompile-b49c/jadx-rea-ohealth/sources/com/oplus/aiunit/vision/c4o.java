package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.rcc;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public class c4o<Data> implements rcc<Uri, Data> {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", DataCollection.CONTENT, "android.resource")));
    public final c<Data> a;

    public static final class a implements scc<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // com.oplus.aiunit.vision.c4o.c
        public fy4<AssetFileDescriptor> a(Uri uri) {
            return new po0(this.a, uri);
        }

        @Override // com.oplus.aiunit.vision.scc
        public rcc<Uri, AssetFileDescriptor> d(okc okcVar) {
            return new c4o(this);
        }
    }

    public static class b implements scc<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {
        public final ContentResolver a;

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // com.oplus.aiunit.vision.c4o.c
        public fy4<ParcelFileDescriptor> a(Uri uri) {
            return new im7(this.a, uri);
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Uri, ParcelFileDescriptor> d(okc okcVar) {
            return new c4o(this);
        }
    }

    public interface c<Data> {
        fy4<Data> a(Uri uri);
    }

    public static class d implements scc<Uri, InputStream>, c<InputStream> {
        public final ContentResolver a;

        public d(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // com.oplus.aiunit.vision.c4o.c
        public fy4<InputStream> a(Uri uri) {
            return new sgl(this.a, uri);
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Uri, InputStream> d(okc okcVar) {
            return new c4o(this);
        }
    }

    public c4o(c<Data> cVar) {
        this.a = cVar;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<Data> a(@NonNull Uri uri, int i, int i2, @NonNull npd npdVar) {
        return new rcc.a<>(new gcd(uri), this.a.a(uri));
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Uri uri) {
        return b.contains(uri.getScheme());
    }
}
