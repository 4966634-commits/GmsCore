package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ra6;
import java.io.File;

/* loaded from: classes9.dex */
public class wa6 implements ra6.a {
    public final long a;
    public final b b;

    public class a implements b {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.wa6.b
        public File a() {
            return new File(this.a);
        }
    }

    public interface b {
        File a();
    }

    public wa6(String str, long j) {
        this(new a(str), j);
    }

    @Override // com.oplus.aiunit.vision.ra6.a
    public ra6 build() {
        File fileA = this.b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return xa6.c(fileA, this.a);
        }
        return null;
    }

    public wa6(b bVar, long j) {
        this.a = j;
        this.b = bVar;
    }
}
