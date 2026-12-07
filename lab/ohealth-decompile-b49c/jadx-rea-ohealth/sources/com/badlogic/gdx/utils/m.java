package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.Architecture;
import com.heytap.sporthealth.blib.Consistents;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Random;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes9.dex */
public class m {
    public static Os b;
    public static Architecture.Bitness c;
    public static Architecture d;

    @Deprecated
    public static boolean e;

    @Deprecated
    public static boolean f;

    @Deprecated
    public static boolean g;

    @Deprecated
    public static boolean h;

    @Deprecated
    public static boolean i;

    @Deprecated
    public static boolean j;

    @Deprecated
    public static boolean k;
    public static final HashSet<String> l;
    public static final Random m;
    public String a;

    static {
        Architecture.Bitness bitness = Architecture.Bitness._32;
        c = bitness;
        Architecture architecture = Architecture.x86;
        d = architecture;
        if (System.getProperty("os.name").contains("Windows")) {
            b = Os.Windows;
        } else if (System.getProperty("os.name").contains("Linux")) {
            b = Os.Linux;
        } else if (System.getProperty("os.name").contains("Mac")) {
            b = Os.MacOsX;
        }
        if (System.getProperty("os.arch").startsWith("arm") || System.getProperty("os.arch").startsWith("aarch64")) {
            d = Architecture.ARM;
        } else if (System.getProperty("os.arch").startsWith("riscv")) {
            d = Architecture.RISCV;
        } else if (System.getProperty("os.arch").startsWith("loongarch")) {
            d = Architecture.LOONGARCH;
        }
        if (System.getProperty("os.arch").contains("64") || System.getProperty("os.arch").startsWith("armv8")) {
            c = Architecture.Bitness._64;
        } else if (System.getProperty("os.arch").contains("128")) {
            c = Architecture.Bitness._128;
        }
        boolean z = System.getProperty("moe.platform.name") != null;
        String property = System.getProperty("java.runtime.name");
        if (property != null && property.contains("Android Runtime")) {
            b = Os.Android;
            c = bitness;
            d = architecture;
        }
        if (z || (b != Os.Android && b != Os.Windows && b != Os.Linux && b != Os.MacOsX)) {
            b = Os.IOS;
            c = bitness;
            d = architecture;
        }
        e = b == Os.Windows;
        f = b == Os.Linux;
        g = b == Os.MacOsX;
        h = b == Os.IOS;
        i = b == Os.Android;
        j = d == Architecture.ARM;
        k = c == Architecture.Bitness._64;
        l = new HashSet<>();
        m = new Random();
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized boolean d(String str) {
        return l.contains(str);
    }

    public static synchronized void j(String str) {
        l.add(str);
    }

    public String b(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException("input cannot be null.");
        }
        CRC32 crc32 = new CRC32();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                crc32.update(bArr, 0, i2);
            } catch (Exception unused) {
            } catch (Throwable th) {
                a(inputStream);
                throw th;
            }
        }
        a(inputStream);
        return Long.toString(crc32.getValue(), 16);
    }

    public final File c(String str, String str2, File file) throws Throwable {
        String strB;
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        if (file.exists()) {
            try {
                strB = b(new FileInputStream(file));
            } catch (FileNotFoundException unused) {
            }
        } else {
            strB = null;
        }
        if (strB == null || !strB.equals(str2)) {
            try {
                InputStream inputStreamI = i(str);
                try {
                    file.getParentFile().mkdirs();
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i2 = inputStreamI.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i2);
                        }
                        a(inputStreamI);
                        a(fileOutputStream);
                    } catch (IOException e2) {
                        e = e2;
                        inputStream = inputStreamI;
                        try {
                            throw new SharedLibraryLoadRuntimeException("Error extracting file: " + str + "\nTo: " + file.getAbsolutePath(), e);
                        } catch (Throwable th) {
                            th = th;
                            a(inputStream);
                            a(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStreamI;
                        a(inputStream);
                        a(fileOutputStream);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } catch (IOException e4) {
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        }
        return file;
    }

    public void e(String str) {
        String strH;
        String str2;
        if (b == Os.IOS) {
            return;
        }
        synchronized (m.class) {
            try {
                if (d(str)) {
                    return;
                }
                strH = h(str);
                if (b == Os.Android) {
                    System.loadLibrary(strH);
                } else {
                    g(strH);
                }
                j(str);
            } catch (Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append("Couldn't load shared library '");
                sb.append(strH);
                sb.append("' for target: ");
                if (b == Os.Android) {
                    str2 = "Android";
                } else {
                    str2 = System.getProperty("os.name") + Consistents.SPLIT_DOS + d.name() + Consistents.SPLIT_DOS + c.name().substring(1) + "-bit";
                }
                sb.append(str2);
                throw new SharedLibraryLoadRuntimeException(sb.toString(), th);
            } finally {
            }
        }
    }

    public final Throwable f(String str, String str2, File file) {
        try {
            System.load(c(str, str2, file).getAbsolutePath());
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    public final void g(String str) {
        String strB = b(i(str));
        String name = new File(str).getName();
        Throwable thF = f(str, strB, new File(System.getProperty("java.io.tmpdir") + "/libgdx" + System.getProperty("user.name") + "/" + strB, name));
        if (thF == null) {
            return;
        }
        try {
            File fileCreateTempFile = File.createTempFile(strB, null);
            if (fileCreateTempFile.delete()) {
                if (f(str, strB, fileCreateTempFile) == null) {
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        if (f(str, strB, new File(System.getProperty("user.home") + "/.libgdx/" + strB, name)) == null) {
            return;
        }
        if (f(str, strB, new File(".temp/" + strB, name)) == null) {
            return;
        }
        File file = new File(System.getProperty("java.library.path"), str);
        if (!file.exists()) {
            throw new SharedLibraryLoadRuntimeException(thF);
        }
        System.load(file.getAbsolutePath());
    }

    public String h(String str) {
        if (b == Os.Android) {
            return str;
        }
        return b.getLibPrefix() + str + d.toSuffix() + c.toSuffix() + "." + b.getLibExtension();
    }

    public final InputStream i(String str) {
        if (this.a == null) {
            InputStream resourceAsStream = m.class.getResourceAsStream("/" + str);
            if (resourceAsStream != null) {
                return resourceAsStream;
            }
            throw new SharedLibraryLoadRuntimeException("Unable to read file for extraction: " + str);
        }
        try {
            ZipFile zipFile = new ZipFile(this.a);
            ZipEntry entry = zipFile.getEntry(str);
            if (entry != null) {
                return zipFile.getInputStream(entry);
            }
            throw new SharedLibraryLoadRuntimeException("Couldn't find '" + str + "' in JAR: " + this.a);
        } catch (IOException e2) {
            throw new SharedLibraryLoadRuntimeException("Error reading '" + str + "' in JAR: " + this.a, e2);
        }
    }
}
