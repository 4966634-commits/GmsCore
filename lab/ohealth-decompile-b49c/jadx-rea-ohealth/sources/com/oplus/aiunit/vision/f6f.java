package com.oplus.aiunit.vision;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.oplus.aiunit.vision.e6f;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public class f6f implements an7 {
    public static final Charset d = Charset.forName("UTF-8");
    public final File a;
    public final int b;
    public e6f c;

    public class a implements e6f.d {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ int[] b;

        public a(byte[] bArr, int[] iArr) {
            this.a = bArr;
            this.b = iArr;
        }

        @Override // com.oplus.aiunit.vision.e6f.d
        public void a(InputStream inputStream, int i) throws IOException {
            try {
                inputStream.read(this.a, this.b[0], i);
                int[] iArr = this.b;
                iArr[0] = iArr[0] + i;
            } finally {
                inputStream.close();
            }
        }
    }

    public static class b {
        public final byte[] a;
        public final int b;

        public b(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }
    }

    public f6f(File file, int i) {
        this.a = file;
        this.b = i;
    }

    @Override // com.oplus.aiunit.vision.an7
    public byte[] a() {
        b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        int i = bVarG.b;
        byte[] bArr = new byte[i];
        System.arraycopy(bVarG.a, 0, bArr, 0, i);
        return bArr;
    }

    @Override // com.oplus.aiunit.vision.an7
    public void b() throws IOException {
        d();
        this.a.delete();
    }

    @Override // com.oplus.aiunit.vision.an7
    public void c(long j, String str) {
        h();
        f(j, str);
    }

    @Override // com.oplus.aiunit.vision.an7
    public void d() throws IOException {
        CommonUtils.f(this.c, "There was a problem closing the Crashlytics log file.");
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.an7
    public String e() {
        byte[] bArrA = a();
        if (bArrA != null) {
            return new String(bArrA, d);
        }
        return null;
    }

    public final void f(long j, String str) {
        if (this.c == null) {
            return;
        }
        if (str == null) {
            str = AbstractJsonLexerKt.NULL;
        }
        try {
            int i = this.b / 4;
            if (str.length() > i) {
                str = "..." + str.substring(str.length() - i);
            }
            this.c.S(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(d));
            while (!this.c.l0() && this.c.w0() > this.b) {
                this.c.s0();
            }
        } catch (IOException e) {
            m2b.f().e("There was a problem writing to the Crashlytics log.", e);
        }
    }

    public final b g() {
        if (!this.a.exists()) {
            return null;
        }
        h();
        e6f e6fVar = this.c;
        if (e6fVar == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[e6fVar.w0()];
        try {
            this.c.f0(new a(bArr, iArr));
        } catch (IOException e) {
            m2b.f().e("A problem occurred while reading the Crashlytics log file.", e);
        }
        return new b(bArr, iArr[0]);
    }

    public final void h() {
        if (this.c == null) {
            try {
                this.c = new e6f(this.a);
            } catch (IOException e) {
                m2b.f().e("Could not open log file: " + this.a, e);
            }
        }
    }
}
