package com.oplus.aiunit.vision;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public class n5q {
    public static n8q a(File file, int i, String str, String str2) {
        return b(file, i, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.io.File[]] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.File, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static n8q b(File file, int i, String... strArr) {
        ?? r13;
        File[] fileArrI = i(file, strArr);
        File[] fileArr = null;
        if (fileArrI == null || fileArrI.length <= 0) {
            r13 = 0;
        } else {
            ?? J = j(fileArrI);
            if (J.length > 0) {
                ArrayList arrayList = new ArrayList();
                long j = 0;
                int i2 = 0;
                long length = 0;
                for (?? r8 : J) {
                    long jP = p(r8.getName());
                    if (j != jP) {
                        i2++;
                        j = jP;
                    }
                    if (fileArr == null && g(r8) && h(r8.getName(), strArr)) {
                        fileArr = r8;
                    }
                    if ((i2 < i || fileArr != null) && ((i2 <= i || fileArr == null) && length < 8388608)) {
                        length += r8.length();
                    } else {
                        arrayList.add(r8);
                    }
                }
                File[] fileArr2 = new File[arrayList.size()];
                arrayList.toArray(fileArr2);
                File[] fileArr3 = fileArr;
                fileArr = fileArr2;
                r13 = fileArr3;
            }
        }
        return new n8q(fileArr, r13);
    }

    public static String c() {
        return z5q.d.format(new Date());
    }

    public static String d(String str) {
        String str2;
        String strGroup;
        int iK = k(str);
        Matcher matcher = Pattern.compile("\\(\\d+\\).txt").matcher(str);
        if (matcher.find()) {
            strGroup = matcher.group();
            str2 = String.format("(%s).txt", (iK + 1) + "");
        } else {
            str2 = String.format("(%s).txt", (iK + 1) + "");
            strGroup = ".txt";
        }
        return str.replace(strGroup, str2);
    }

    public static String e(String str, String str2, String str3, String str4) {
        return str + File.separator + String.format("%s-%s_%s.txt", str3, c(), str4);
    }

    public static boolean f(long j, long j2) {
        return j + j2 > 1048576;
    }

    public static boolean g(File file) {
        return c().equals(p(file.getName()) + "");
    }

    public static boolean h(String str, String... strArr) {
        boolean zContains = true;
        if (strArr != null) {
            for (String str2 : strArr) {
                if (str2 != null) {
                    zContains &= str.contains(str2);
                }
            }
        }
        return zContains;
    }

    public static File[] i(File file, String... strArr) {
        try {
            return file.listFiles(new r6q());
        } catch (Exception unused) {
            return null;
        }
    }

    public static File[] j(File[] fileArr) {
        Arrays.sort(fileArr, new i6q());
        return fileArr;
    }

    public static int k(String str) {
        try {
            Matcher matcher = Pattern.compile("\\(\\d+\\).txt").matcher(str);
            if (!matcher.find()) {
                return 0;
            }
            String strGroup = matcher.group();
            return Integer.parseInt(strGroup.substring(strGroup.indexOf("(") + 1, strGroup.indexOf(")")));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static void l(String str) {
        try {
            File[] fileArrListFiles = new File(str).listFiles(new y5q());
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public static long p(String str) {
        try {
            Matcher matcher = Pattern.compile("\\w{12}-\\d{8}").matcher(str);
            if (matcher == null || !matcher.find()) {
                return 0L;
            }
            String[] strArrSplit = matcher.group().split("-");
            if (strArrSplit.length >= 2) {
                return Long.parseLong(strArrSplit[1].substring(0, 8));
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static boolean q(String str) {
        return Pattern.compile("^\\w{12}-\\d{8}_.*.txt$").matcher(str).matches();
    }

    public static boolean r(String str) {
        return Pattern.compile(String.format("^.*-\\w{12}-\\d{8}_.*.txt$", new Object[0])).matcher(str).matches();
    }
}
