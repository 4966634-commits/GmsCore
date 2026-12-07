package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.rcc;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

@RequiresApi(29)
/* loaded from: classes9.dex */
public final class s4f<DataT> implements rcc<Uri, DataT> {
    public final Context a;
    public final rcc<File, DataT> b;
    public final rcc<Uri, DataT> c;
    public final Class<DataT> d;

    public static abstract class a<DataT> implements scc<Uri, DataT> {
        public final Context a;
        public final Class<DataT> b;

        public a(Context context, Class<DataT> cls) {
            this.a = context;
            this.b = cls;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public final rcc<Uri, DataT> d(@NonNull okc okcVar) {
            return new s4f(this.a, okcVar.d(File.class, this.b), okcVar.d(Uri.class, this.b), this.b);
        }
    }

    @RequiresApi(29)
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    @RequiresApi(29)
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    public static final class d<DataT> implements fy4<DataT> {
        public static final String[] s = {"_data"};
        public final Context i;
        public final rcc<File, DataT> j;
        public final rcc<Uri, DataT> k;
        public final Uri l;
        public final int m;
        public final int n;
        public final npd o;
        public final Class<DataT> p;
        public volatile boolean q;

        @Nullable
        public volatile fy4<DataT> r;

        public d(Context context, rcc<File, DataT> rccVar, rcc<Uri, DataT> rccVar2, Uri uri, int i, int i2, npd npdVar, Class<DataT> cls) {
            this.i = context.getApplicationContext();
            this.j = rccVar;
            this.k = rccVar2;
            this.l = uri;
            this.m = i;
            this.n = i2;
            this.o = npdVar;
            this.p = cls;
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public Class<DataT> a() {
            return this.p;
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public DataSource b() {
            return DataSource.LOCAL;
        }

        @Nullable
        public final rcc.a<DataT> c() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.j.a(g(this.l), this.m, this.n, this.o);
            }
            if (vsb.a(this.l)) {
                return this.k.a(this.l, this.m, this.n, this.o);
            }
            return this.k.a(f() ? MediaStore.setRequireOriginal(this.l) : this.l, this.m, this.n, this.o);
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void cancel() {
            this.q = true;
            fy4<DataT> fy4Var = this.r;
            if (fy4Var != null) {
                fy4Var.cancel();
            }
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void cleanup() {
            fy4<DataT> fy4Var = this.r;
            if (fy4Var != null) {
                fy4Var.cleanup();
            }
        }

        @Nullable
        public final fy4<DataT> d() throws FileNotFoundException {
            rcc.a<DataT> aVarC = c();
            if (aVarC != null) {
                return aVarC.c;
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void e(@NonNull Priority priority, @NonNull fy4.a<? super DataT> aVar) {
            try {
                fy4<DataT> fy4VarD = d();
                if (fy4VarD == null) {
                    aVar.d(new IllegalArgumentException("Failed to build fetcher for: " + this.l));
                    return;
                }
                this.r = fy4VarD;
                if (this.q) {
                    cancel();
                } else {
                    fy4VarD.e(priority, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.d(e);
            }
        }

        public final boolean f() {
            return this.i.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @NonNull
        public final File g(Uri uri) throws FileNotFoundException {
            try {
                Cursor cursorQuery = this.i.getContentResolver().query(uri, s, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } finally {
            }
        }
    }

    public s4f(Context context, rcc<File, DataT> rccVar, rcc<Uri, DataT> rccVar2, Class<DataT> cls) {
        this.a = context.getApplicationContext();
        this.b = rccVar;
        this.c = rccVar2;
        this.d = cls;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<DataT> a(@NonNull Uri uri, int i, int i2, @NonNull npd npdVar) {
        return new rcc.a<>(new gcd(uri), new d(this.a, this.b, this.c, uri, i, i2, npdVar, this.d));
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Uri uri) {
        return vsb.c(uri);
    }
}
