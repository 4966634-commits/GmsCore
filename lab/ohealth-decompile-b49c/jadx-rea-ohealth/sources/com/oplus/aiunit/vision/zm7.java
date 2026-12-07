package com.oplus.aiunit.vision;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.rcc;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class zm7<Data> implements rcc<File, Data> {
    public final d<Data> a;

    public static class a<Data> implements scc<File, Data> {
        public final d<Data> a;

        public a(d<Data> dVar) {
            this.a = dVar;
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public final rcc<File, Data> d(@NonNull okc okcVar) {
            return new zm7(this.a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        public class a implements d<ParcelFileDescriptor> {
            @Override // com.oplus.aiunit.vision.zm7.d
            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // com.oplus.aiunit.vision.zm7.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // com.oplus.aiunit.vision.zm7.d
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor c(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    public static final class c<Data> implements fy4<Data> {
        public final File i;
        public final d<Data> j;
        public Data k;

        public c(File file, d<Data> dVar) {
            this.i = file;
            this.j = dVar;
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public Class<Data> a() {
            return this.j.a();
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
            Data data = this.k;
            if (data != null) {
                try {
                    this.j.b(data);
                } catch (IOException unused) {
                }
            }
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [Data, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.fy4
        public void e(@NonNull Priority priority, @NonNull fy4.a<? super Data> aVar) {
            try {
                Data dataC = this.j.c(this.i);
                this.k = dataC;
                aVar.c(dataC);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                aVar.d(e);
            }
        }
    }

    public interface d<Data> {
        Class<Data> a();

        void b(Data data) throws IOException;

        Data c(File file) throws FileNotFoundException;
    }

    public static class e extends a<InputStream> {

        public class a implements d<InputStream> {
            @Override // com.oplus.aiunit.vision.zm7.d
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // com.oplus.aiunit.vision.zm7.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.oplus.aiunit.vision.zm7.d
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public zm7(d<Data> dVar) {
        this.a = dVar;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<Data> a(@NonNull File file, int i, int i2, @NonNull npd npdVar) {
        return new rcc.a<>(new gcd(file), new c(file, this.a));
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull File file) {
        return true;
    }
}
