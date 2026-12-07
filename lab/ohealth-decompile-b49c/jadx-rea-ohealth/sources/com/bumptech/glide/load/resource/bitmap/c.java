package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.a;
import com.oplus.aiunit.vision.cn1;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.d9b;
import com.oplus.aiunit.vision.en0;
import com.oplus.aiunit.vision.l0h;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.s17;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class c implements l0h<InputStream, Bitmap> {
    public final com.bumptech.glide.load.resource.bitmap.a a;
    public final en0 b;

    public static class a implements a.b {
        public final RecyclableBufferedInputStream a;
        public final s17 b;

        public a(RecyclableBufferedInputStream recyclableBufferedInputStream, s17 s17Var) {
            this.a = recyclableBufferedInputStream;
            this.b = s17Var;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public void a(cn1 cn1Var, Bitmap bitmap) throws IOException {
            IOException iOExceptionH = this.b.h();
            if (iOExceptionH != null) {
                if (bitmap == null) {
                    throw iOExceptionH;
                }
                cn1Var.c(bitmap);
                throw iOExceptionH;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public void b() {
            this.a.v();
        }
    }

    public c(com.bumptech.glide.load.resource.bitmap.a aVar, en0 en0Var) {
        this.a = aVar;
        this.b = en0Var;
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d0h<Bitmap> a(@NonNull InputStream inputStream, int i, int i2, @NonNull npd npdVar) throws IOException {
        boolean z;
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z = false;
        } else {
            z = true;
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.b);
        }
        s17 s17VarV = s17.v(recyclableBufferedInputStream);
        try {
            d0h<Bitmap> d0hVarF = this.a.f(new d9b(s17VarV), i, i2, npdVar, new a(recyclableBufferedInputStream, s17VarV));
            s17VarV.release();
            if (z) {
                recyclableBufferedInputStream.release();
            }
            return d0hVarF;
        } finally {
        }
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull InputStream inputStream, @NonNull npd npdVar) {
        return this.a.p(inputStream);
    }
}
