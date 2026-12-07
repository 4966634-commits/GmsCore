package com.oplus.aiunit.vision;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.rcc;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public final class y35<Model, Data> implements rcc<Model, Data> {
    public final a<Data> a;

    public interface a<Data> {
        Class<Data> a();

        void b(Data data) throws IOException;

        Data decode(String str) throws IllegalArgumentException;
    }

    public static final class b<Data> implements fy4<Data> {
        public final String i;
        public final a<Data> j;
        public Data k;

        public b(String str, a<Data> aVar) {
            this.i = str;
            this.j = aVar;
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
            try {
                this.j.b(this.k);
            } catch (IOException unused) {
            }
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [Data, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.fy4
        public void e(@NonNull Priority priority, @NonNull fy4.a<? super Data> aVar) {
            try {
                Data dataDecode = this.j.decode(this.i);
                this.k = dataDecode;
                aVar.c(dataDecode);
            } catch (IllegalArgumentException e) {
                aVar.d(e);
            }
        }
    }

    public static final class c<Model> implements scc<Model, InputStream> {
        public final a<InputStream> a = new a();

        public class a implements a<InputStream> {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.y35.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // com.oplus.aiunit.vision.y35.a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.oplus.aiunit.vision.y35.a
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public InputStream decode(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<Model, InputStream> d(@NonNull okc okcVar) {
            return new y35(this.a);
        }
    }

    public y35(a<Data> aVar) {
        this.a = aVar;
    }

    @Override // com.oplus.aiunit.vision.rcc
    public rcc.a<Data> a(@NonNull Model model, int i, int i2, @NonNull npd npdVar) {
        return new rcc.a<>(new gcd(model), new b(model.toString(), this.a));
    }

    @Override // com.oplus.aiunit.vision.rcc
    public boolean b(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }
}
