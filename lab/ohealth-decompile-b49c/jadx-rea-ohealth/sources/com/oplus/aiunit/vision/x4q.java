package com.oplus.aiunit.vision;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes7.dex */
public class x4q {
    public File a;
    public int b;
    public int c;
    public byte[] d;
    public int e;
    public String f;

    public x4q(File file, int i, int i2) {
        this.a = file;
        this.b = i;
        this.c = i2;
        this.e = 0;
        this.d = e(file);
        this.f = file.getName();
        byte[] bArr = this.d;
        if (bArr != null) {
            this.e = bArr.length;
        }
    }

    public float a(int i, int i2, int i3) {
        return (i2 - i) / i3;
    }

    public j5q b(int i, int i2) {
        if (i < 0) {
            return null;
        }
        int i3 = this.e;
        if (i >= i3) {
            return new j5q(true);
        }
        int i4 = i2 * this.c;
        if ((i3 - i) / i4 > 0) {
            byte[] bArr = new byte[i4];
            System.arraycopy(this.d, i, bArr, 0, i4);
            j5q j5qVar = new j5q(o3q.i(bArr, this.c), i4);
            j5qVar.a(false);
            return j5qVar;
        }
        int i5 = i3 - i;
        byte[] bArr2 = new byte[i5];
        System.arraycopy(this.d, i, bArr2, 0, i5);
        j5q j5qVar2 = new j5q(o3q.i(bArr2, this.c), i5);
        j5qVar2.a(true);
        return j5qVar2;
    }

    public void c(int i) {
        this.c = i;
    }

    public byte[] d() {
        int i = this.b;
        byte[] bArr = new byte[i];
        byte[] bArr2 = this.d;
        if (bArr2 != null && i < bArr2.length) {
            System.arraycopy(bArr2, 0, bArr, 0, i);
        }
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] e(File file) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        byte[] bArr;
        FileInputStream fileInputStream2 = null;
        byte[] bArr2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Exception unused) {
            bArr = null;
        } catch (Throwable th2) {
            fileInputStream = null;
            th = th2;
        }
        try {
            bArr2 = new byte[fileInputStream.available()];
            do {
            } while (fileInputStream.read(bArr2) > 0);
            fileInputStream.close();
            return bArr2;
        } catch (Exception unused2) {
            bArr = bArr2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused3) {
                }
            }
            return bArr;
        } catch (Throwable th3) {
            th = th3;
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    public int f() {
        return this.e;
    }

    public byte[] g(int i, int i2) {
        byte[] bArr = new byte[i2];
        System.arraycopy(this.d, i, bArr, 0, i2);
        return o3q.G(bArr);
    }
}
