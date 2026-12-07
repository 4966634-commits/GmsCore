package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.rcc;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public class c52<Data> implements rcc<byte[], Data> {
    public final b<Data> a;

    public static class a implements scc<byte[], ByteBuffer> {

        /* renamed from: com.oplus.aiunit.vision.c52$a$a, reason: collision with other inner class name */
        public class C0515a implements b<ByteBuffer> {
            public C0515a() {
            }

            @Override // com.oplus.aiunit.vision.c52.b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // com.oplus.aiunit.vision.c52.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<byte[], ByteBuffer> d(@NonNull okc okcVar) {
            return new c52(new C0515a());
        }
    }

    public interface b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    public static class c<Data> implements fy4<Data> {
        public final byte[] i;
        public final b<Data> j;

        public c(byte[] bArr, b<Data> bVar) {
            this.i = bArr;
            this.j = bVar;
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
        }

        @Override // com.oplus.aiunit.vision.fy4
        public void e(@NonNull Priority priority, @NonNull fy4.a<? super Data> aVar) {
            aVar.c(this.j.b(this.i));
        }
    }

    public static class d implements scc<byte[], InputStream> {

        public class a implements b<InputStream> {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.c52.b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // com.oplus.aiunit.vision.c52.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<byte[], InputStream> d(@NonNull okc okcVar) {
            return new c52(new a());
        }
    }

    public c52(b<Data> bVar) {
        this.a = bVar;
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<Data> a(@NonNull byte[] bArr, int i, int i2, @NonNull npd npdVar) {
        return new rcc.a<>(new gcd(bArr), new c(bArr, this.a));
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull byte[] bArr) {
        return true;
    }
}
