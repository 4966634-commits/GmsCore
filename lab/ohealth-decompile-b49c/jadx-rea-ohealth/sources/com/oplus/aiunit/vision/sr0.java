package com.oplus.aiunit.vision;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class sr0 {
    public static byte[] a(byte[] bArr, float f) {
        for (int i = 0; i < bArr.length; i += 2) {
            byte[] bArrB = sw4.b((short) Math.max(Math.min((int) (sw4.a(bArr[r2], bArr[i]) * f), 32767), -32768));
            bArr[i + 1] = bArrB[0];
            bArr[i] = bArrB[1];
        }
        return bArr;
    }

    public static void b(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, int i) throws IOException {
        byte[] bArr = new byte[2048];
        int i2 = 0;
        while (true) {
            try {
                int i3 = randomAccessFile.read(bArr);
                if (i3 == -1) {
                    return;
                }
                randomAccessFile2.write(bArr, 0, i3);
                i2 += i3;
                int i4 = i - i2;
                if (i4 <= 0) {
                    return;
                }
                if (i4 < bArr.length) {
                    bArr = new byte[i4];
                }
            } catch (Exception e) {
                f2b.g("AudioEditUtil", e.toString());
                return;
            }
        }
    }

    public static void c(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, int i, float f) throws IOException {
        byte[] bArr = new byte[2048];
        int i2 = 0;
        while (true) {
            try {
                int i3 = randomAccessFile.read(bArr);
                if (i3 == -1) {
                    return;
                }
                randomAccessFile2.write(a(bArr, f), 0, i3);
                i2 += i3;
                int i4 = i - i2;
                if (i4 <= 0) {
                    return;
                }
                if (i4 < bArr.length) {
                    bArr = new byte[i4];
                }
            } catch (Exception e) {
                f2b.g("AudioEditUtil", e.toString());
                return;
            }
        }
    }

    public static void d(byte[] bArr, RandomAccessFile randomAccessFile) throws IOException {
        try {
            randomAccessFile.seek(0L);
            randomAccessFile.write(bArr);
        } catch (Exception e) {
            f2b.g("AudioEditUtil", e.toString());
        }
    }

    public static synchronized List<ir0> e(ir0 ir0Var, List<f68> list) {
        ArrayList arrayList;
        String str;
        String str2;
        RandomAccessFile randomAccessFile;
        arrayList = new ArrayList();
        String strJ = ir0Var.j();
        int iL = ir0Var.l();
        int iC = ir0Var.c();
        int iB = ir0Var.b();
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(strJ, "rw");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            for (f68 f68Var : list) {
                long jC = f68Var.c();
                long jB = f68Var.b();
                String strA = f68Var.a();
                cp7.c(f68Var.d());
                RandomAccessFile randomAccessFile3 = new RandomAccessFile(strA, "rw");
                int iG = g(jB, iL, iC, iB) - g(jC, iL, iC, iB);
                d(h(iG, iL, iC, iB), randomAccessFile3);
                randomAccessFile.seek(r7 + 44);
                if (vx5.a()) {
                    c(randomAccessFile, randomAccessFile3, iG, 15.8f);
                } else {
                    b(randomAccessFile, randomAccessFile3, iG);
                }
                randomAccessFile3.close();
                ir0 ir0VarF = f(strA);
                if (ir0VarF != null) {
                    ir0VarF.t(f68Var.e());
                    ir0VarF.p(f68Var.f());
                    arrayList.add(ir0VarF);
                }
            }
            try {
                randomAccessFile.close();
            } catch (IOException e2) {
                str = "AudioEditUtil";
                str2 = "cutAudio error2:" + e2.getMessage();
                f2b.g(str, str2);
                return arrayList;
            }
        } catch (Exception e3) {
            e = e3;
            randomAccessFile2 = randomAccessFile;
            f2b.g("AudioEditUtil", "cutAudio error:" + e.getMessage());
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException e4) {
                    str = "AudioEditUtil";
                    str2 = "cutAudio error2:" + e4.getMessage();
                    f2b.g(str, str2);
                    return arrayList;
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException e5) {
                    f2b.g("AudioEditUtil", "cutAudio error2:" + e5.getMessage());
                }
            }
            throw th;
        }
        return arrayList;
    }

    public static synchronized ir0 f(String str) {
        File file;
        if (!cp7.a(str)) {
            f2b.o("AudioEditUtil", "file does not exist");
            return null;
        }
        try {
            file = new File(str);
        } catch (Exception e) {
            f2b.g("AudioEditUtil", "exception: " + e.getMessage() + "/path:" + str);
        }
        if (file.length() >= 1000) {
            return ir0.a(file);
        }
        f2b.g("AudioEditUtil", "The file is less than 1KB");
        cp7.d(file);
        return null;
    }

    public static int g(float f, int i, int i2, int i3) {
        int i4 = i3 / 8;
        int i5 = (int) (f * i * i2 * i4);
        int i6 = i4 * i2;
        return (i5 / i6) * i6;
    }

    public static byte[] h(long j, int i, int i2, int i3) throws IOException {
        long j2 = j + 36;
        long j3 = ((i * i2) * i3) / 8;
        return new byte[]{82, 73, 70, 70, (byte) (j2 & 255), (byte) ((j2 >> 8) & 255), (byte) ((j2 >> 16) & 255), (byte) ((j2 >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, (byte) i2, 0, (byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255), (byte) (j3 & 255), (byte) ((j3 >> 8) & 255), (byte) ((j3 >> 16) & 255), (byte) ((j3 >> 24) & 255), (byte) ((i2 * 16) / 8), 0, 16, 0, 100, 97, 116, 97, (byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)};
    }
}
