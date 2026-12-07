package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.rcc;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public class j52 implements rcc<File, ByteBuffer> {

    public static final class a implements fy4<ByteBuffer> {
        public final File i;

        public a(File file) {
            this.i = file;
        }

        @Override // com.oplus.aiunit.vision.fy4
        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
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
        public void e(@NonNull Priority priority, @NonNull fy4.a<? super ByteBuffer> aVar) {
            try {
                aVar.c(m52.a(this.i));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                aVar.d(e);
            }
        }
    }

    public static class b implements scc<File, ByteBuffer> {
        @Override // com.oplus.aiunit.vision.scc
        @NonNull
        public rcc<File, ByteBuffer> d(@NonNull okc okcVar) {
            return new j52();
        }
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public rcc.a<ByteBuffer> a(@NonNull File file, int i, int i2, @NonNull npd npdVar) {
        return new rcc.a<>(new gcd(file), new a(file));
    }

    @Override // com.oplus.aiunit.vision.rcc
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull File file) {
        return true;
    }
}
