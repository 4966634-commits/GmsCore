package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public class q94 {
    public static final FilenameFilter d = new FilenameFilter() { // from class: com.oplus.aiunit.vision.o94
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("aqs.");
        }
    };
    public static final Comparator<File> e = new Comparator() { // from class: com.oplus.aiunit.vision.p94
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    };
    public final vn7 a;

    @Nullable
    public String b = null;

    @Nullable
    public String c = null;

    public q94(vn7 vn7Var) {
        this.a = vn7Var;
    }

    public static void d(vn7 vn7Var, @Nullable String str, @Nullable String str2) throws IOException {
        if (str == null || str2 == null) {
            return;
        }
        try {
            vn7Var.o(str, "aqs." + str2).createNewFile();
        } catch (IOException e2) {
            m2b.f().l("Failed to persist App Quality Sessions session id.", e2);
        }
    }

    @Nullable
    @VisibleForTesting
    public static String e(vn7 vn7Var, @NonNull String str) {
        List<File> listP = vn7Var.p(str, d);
        if (!listP.isEmpty()) {
            return ((File) Collections.min(listP, e)).getName().substring(4);
        }
        m2b.f().k("Unable to read App Quality Sessions session id.");
        return null;
    }

    @Nullable
    public synchronized String c(@NonNull String str) {
        if (Objects.equals(this.b, str)) {
            return this.c;
        }
        return e(this.a, str);
    }

    public synchronized void f(@NonNull String str) {
        if (!Objects.equals(this.c, str)) {
            d(this.a, this.b, str);
            this.c = str;
        }
    }

    public synchronized void g(@Nullable String str) {
        if (!Objects.equals(this.b, str)) {
            d(this.a, str, this.c);
            this.b = str;
        }
    }
}
