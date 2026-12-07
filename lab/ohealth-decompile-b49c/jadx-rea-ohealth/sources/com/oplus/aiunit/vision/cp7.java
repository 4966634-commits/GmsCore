package com.oplus.aiunit.vision;

import android.media.MediaPlayer;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class cp7 {
    public static String a = jf8.a().getFilesDir().getAbsolutePath();

    public static boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new File(str).exists();
        }
        f2b.o("FileUtil", "filePath is empty");
        return false;
    }

    public static short[] b(ir0 ir0Var) throws Throwable {
        FileInputStream fileInputStream;
        StringBuilder sb;
        FileInputStream fileInputStream2;
        File file = new File(ir0Var.j());
        FileInputStream fileInputStream3 = null;
        try {
            if (!file.exists()) {
                f2b.g("FileUtil", "covertAudio2Arr file is not exists");
                return null;
            }
            try {
                fileInputStream2 = new FileInputStream(file);
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (FileNotFoundException e) {
                    e = e;
                    fileInputStream = null;
                } catch (IOException e2) {
                    e = e2;
                    fileInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = null;
                }
            } catch (FileNotFoundException e3) {
                e = e3;
                fileInputStream = null;
            } catch (IOException e4) {
                e = e4;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
            try {
                byte[] bArr = new byte[1024];
                int i = 0;
                while (true) {
                    int i2 = fileInputStream2.read(bArr);
                    if (i2 <= 0) {
                        byte[] bArr2 = new byte[i];
                        int i3 = fileInputStream.read(bArr2);
                        byte[] bArr3 = new byte[i3];
                        System.arraycopy(bArr2, 0, bArr3, 0, i3);
                        short[] sArrC = sw4.c(bArr3);
                        try {
                            fileInputStream2.close();
                            fileInputStream.close();
                            return sArrC;
                        } catch (IOException e5) {
                            f2b.g("FileUtil", "covertAudio2Arr e3:" + e5.getMessage());
                            return sArrC;
                        }
                    }
                    i += i2;
                }
            } catch (FileNotFoundException e6) {
                e = e6;
                fileInputStream3 = fileInputStream2;
                f2b.g("FileUtil", "covertAudio2Arr e1:" + e.getMessage());
                if (fileInputStream3 != null) {
                    try {
                        fileInputStream3.close();
                    } catch (IOException e7) {
                        e = e7;
                        sb = new StringBuilder();
                        sb.append("covertAudio2Arr e3:");
                        sb.append(e.getMessage());
                        f2b.g("FileUtil", sb.toString());
                        return new short[1];
                    }
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return new short[1];
            } catch (IOException e8) {
                e = e8;
                fileInputStream3 = fileInputStream2;
                f2b.g("FileUtil", "covertAudio2Arr e2:" + e.getMessage());
                if (fileInputStream3 != null) {
                    try {
                        fileInputStream3.close();
                    } catch (IOException e9) {
                        e = e9;
                        sb = new StringBuilder();
                        sb.append("covertAudio2Arr e3:");
                        sb.append(e.getMessage());
                        f2b.g("FileUtil", sb.toString());
                        return new short[1];
                    }
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return new short[1];
            } catch (Throwable th3) {
                th = th3;
                fileInputStream3 = fileInputStream2;
                if (fileInputStream3 != null) {
                    try {
                        fileInputStream3.close();
                    } catch (IOException e10) {
                        f2b.g("FileUtil", "covertAudio2Arr e3:" + e10.getMessage());
                        throw th;
                    }
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static void d(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                d(file2);
            }
        }
        file.delete();
    }

    public static void e(long j, String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!file2.getName().contains(".mp3") && file2.lastModified() / 1000 < j) {
                    file2.delete();
                }
            }
        }
    }

    public static void f() {
        String strK = k();
        String strG = g();
        LocalDateTime.now().atZone(ZoneId.systemDefault()).toEpochSecond();
        m();
        long jN = n();
        e(jN, strK);
        e(jN, strG);
    }

    public static String g() {
        return l() + "/audio/edit";
    }

    public static long h(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        long duration = 0;
        if (str == null || str.isEmpty()) {
            return 0L;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(str);
            mediaPlayer.prepare();
            duration = mediaPlayer.getDuration();
        } catch (IOException e) {
            f2b.h("FileUtil", "exception: ", e);
        }
        mediaPlayer.stop();
        mediaPlayer.reset();
        mediaPlayer.release();
        return duration / 1000;
    }

    public static List<ir0> i(String str, String str2) {
        ir0 ir0VarF;
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.getName().endsWith(str2) && (ir0VarF = sr0.f(file.getAbsolutePath())) != null) {
                arrayList.add(ir0VarF);
            }
        }
        return arrayList;
    }

    public static String j() {
        return l() + "/audio/secret";
    }

    public static String k() {
        return l() + "/audio";
    }

    public static String l() {
        return a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.time.ZonedDateTime] */
    public static long m() {
        return LocalDateTime.now().atZone(ZoneId.systemDefault()).withHour(20).withMinute(0).withSecond(0).toEpochSecond();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.time.ZonedDateTime] */
    public static long n() {
        return LocalDateTime.now().atZone(ZoneId.systemDefault()).plusDays(-1L).withHour(20).withMinute(0).withSecond(0).toEpochSecond();
    }
}
