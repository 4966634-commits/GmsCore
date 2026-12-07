package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class vn7 {
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public final File f;

    public vn7(Context context) {
        String str;
        File filesDir = context.getFilesDir();
        this.a = filesDir;
        if (v()) {
            str = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator + u(Application.getProcessName());
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileQ = q(new File(filesDir, str));
        this.b = fileQ;
        this.c = q(new File(fileQ, "open-sessions"));
        this.d = q(new File(fileQ, "reports"));
        this.e = q(new File(fileQ, "priority-reports"));
        this.f = q(new File(fileQ, "native-reports"));
    }

    public static synchronized File q(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                m2b.f().b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                m2b.f().d("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static File r(File file) {
        file.mkdirs();
        return file;
    }

    public static boolean s(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                s(file2);
            }
        }
        return file.delete();
    }

    public static <T> List<T> t(@Nullable T[] tArr) {
        return tArr == null ? Collections.EMPTY_LIST : Arrays.asList(tArr);
    }

    @VisibleForTesting
    public static String u(String str) {
        return str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    @SuppressLint({"AnnotateVersionCheck"})
    public static boolean v() {
        return true;
    }

    public final void a(File file) {
        if (file.exists() && s(file)) {
            m2b.f().b("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    public void b() {
        a(new File(this.a, ".com.google.firebase.crashlytics"));
        a(new File(this.a, ".com.google.firebase.crashlytics-ndk"));
        if (v()) {
            a(new File(this.a, ".com.google.firebase.crashlytics.files.v1"));
        }
    }

    public boolean c(String str) {
        return s(new File(this.c, str));
    }

    public List<String> d() {
        return t(this.c.list());
    }

    public File e(String str) {
        return new File(this.b, str);
    }

    public List<File> f(FilenameFilter filenameFilter) {
        return t(this.b.listFiles(filenameFilter));
    }

    public File g(String str) {
        return new File(this.f, str);
    }

    public List<File> h() {
        return t(this.f.listFiles());
    }

    public File i(String str) {
        return r(new File(n(str), "native"));
    }

    public File j(String str) {
        return new File(this.e, str);
    }

    public List<File> k() {
        return t(this.e.listFiles());
    }

    public File l(String str) {
        return new File(this.d, str);
    }

    public List<File> m() {
        return t(this.d.listFiles());
    }

    public final File n(String str) {
        return r(new File(this.c, str));
    }

    public File o(String str, String str2) {
        return new File(n(str), str2);
    }

    public List<File> p(String str, FilenameFilter filenameFilter) {
        return t(n(str).listFiles(filenameFilter));
    }
}
