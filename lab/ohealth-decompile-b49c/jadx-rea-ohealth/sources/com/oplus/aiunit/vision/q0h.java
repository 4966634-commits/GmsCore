package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.rcc;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class q0h<Data> implements rcc<Integer, Data> {
    public final rcc<Uri, Data> a;
    public final Resources b;

    public static final class a implements scc<Integer, AssetFileDescriptor> {
        public final Resources a;

        public a(Resources resources) {
            this.a = resources;
        }

        @Override // com.oplus.aiunit.vision.scc
        public rcc<Integer, AssetFileDescriptor> d(okc okcVar) {
            return new q0h(this.a, okcVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements scc<Integer, InputStream> {
        public final Resources a;

        public b(Resources resources) {
            this.a = resources;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Integer, InputStream> d(okc okcVar) {
            return new q0h(this.a, okcVar.d(Uri.class, InputStream.class));
        }
    }

    public static class c implements scc<Integer, Uri> {
        public final Resources a;

        public c(Resources resources) {
            this.a = resources;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Integer, Uri> d(okc okcVar) {
            return new q0h(this.a, v0o.c());
        }
    }

    public q0h(Resources resources, rcc<Uri, Data> rccVar) {
        this.b = resources;
        this.a = rccVar;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<Data> a(@NonNull Integer num, int i, int i2, @NonNull npd npdVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.a.a(uriD, i, i2, npdVar);
    }

    @Nullable
    public final Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.b.getResourcePackageName(num.intValue()) + '/' + this.b.getResourceTypeName(num.intValue()) + '/' + this.b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Integer num) {
        return true;
    }
}
