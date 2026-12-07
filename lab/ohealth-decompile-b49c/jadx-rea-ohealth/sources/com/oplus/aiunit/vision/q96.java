package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.rcc;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public final class q96<DataT> implements rcc<Integer, DataT> {
    public final Context a;
    public final e<DataT> b;

    public static final class a implements scc<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // com.oplus.aiunit.vision.q96.e
        public Class<AssetFileDescriptor> a() {
            return AssetFileDescriptor.class;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Integer, AssetFileDescriptor> d(@NonNull okc okcVar) {
            return new q96(this.a, this);
        }

        @Override // com.oplus.aiunit.vision.q96.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // com.oplus.aiunit.vision.q96.e
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor c(@Nullable Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResourceFd(i);
        }
    }

    public static final class b implements scc<Integer, Drawable>, e<Drawable> {
        public final Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // com.oplus.aiunit.vision.q96.e
        public Class<Drawable> a() {
            return Drawable.class;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Integer, Drawable> d(@NonNull okc okcVar) {
            return new q96(this.a, this);
        }

        @Override // com.oplus.aiunit.vision.q96.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(Drawable drawable) throws IOException {
        }

        @Override // com.oplus.aiunit.vision.q96.e
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Drawable c(@Nullable Resources.Theme theme, Resources resources, int i) {
            return xk6.a(this.a, i, theme);
        }
    }

    public static final class c implements scc<Integer, InputStream>, e<InputStream> {
        public final Context a;

        public c(Context context) {
            this.a = context;
        }

        @Override // com.oplus.aiunit.vision.q96.e
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Integer, InputStream> d(@NonNull okc okcVar) {
            return new q96(this.a, this);
        }

        @Override // com.oplus.aiunit.vision.q96.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // com.oplus.aiunit.vision.q96.e
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public InputStream c(@Nullable Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResource(i);
        }
    }

    public static final class d<DataT> implements fy4<DataT> {

        @Nullable
        public final Resources.Theme i;
        public final Resources j;
        public final e<DataT> k;
        public final int l;

        @Nullable
        public DataT m;

        public d(@Nullable Resources.Theme theme, Resources resources, e<DataT> eVar, int i) {
            this.i = theme;
            this.j = resources;
            this.k = eVar;
            this.l = i;
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public Class<DataT> a() {
            return this.k.a();
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public DataSource b() {
            return DataSource.LOCAL;
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void cancel() {
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void cleanup() {
            DataT datat = this.m;
            if (datat != null) {
                try {
                    this.k.b(datat);
                } catch (IOException unused) {
                }
            }
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [DataT, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.fy4
        public void e(@NonNull Priority priority, @NonNull fy4.a<? super DataT> aVar) {
            try {
                DataT datatC = this.k.c(this.i, this.j, this.l);
                this.m = datatC;
                aVar.c(datatC);
            } catch (Resources.NotFoundException e) {
                aVar.d(e);
            }
        }
    }

    public interface e<DataT> {
        Class<DataT> a();

        void b(DataT datat) throws IOException;

        DataT c(@Nullable Resources.Theme theme, Resources resources, int i);
    }

    public q96(Context context, e<DataT> eVar) {
        this.a = context.getApplicationContext();
        this.b = eVar;
    }

    public static scc<Integer, AssetFileDescriptor> c(Context context) {
        return new a(context);
    }

    public static scc<Integer, Drawable> e(Context context) {
        return new b(context);
    }

    public static scc<Integer, InputStream> g(Context context) {
        return new c(context);
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public rcc.a<DataT> a(@NonNull Integer num, int i, int i2, @NonNull npd npdVar) {
        Resources.Theme theme = (Resources.Theme) npdVar.c(n0h.b);
        return new rcc.a<>(new gcd(num), new d(theme, theme != null ? theme.getResources() : this.a.getResources(), this.b, num.intValue()));
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Integer num) {
        return true;
    }
}
