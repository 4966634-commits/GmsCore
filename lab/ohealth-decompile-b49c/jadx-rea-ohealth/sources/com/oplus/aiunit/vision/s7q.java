package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.util.LogUtil;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public class s7q {
    public static boolean a = true;
    public static AtomicInteger b = new AtomicInteger(0);

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[PHI: r3
  0x0045: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:3:0x000f, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File a(String str, boolean z) throws IOException {
        File file;
        boolean zCreateNewFile;
        String strReplaceAll = str.replaceAll("\\\\", "/");
        int iLastIndexOf = strReplaceAll.lastIndexOf("/");
        if (iLastIndexOf > -1) {
            File file2 = new File(strReplaceAll.substring(0, iLastIndexOf));
            zMkdirs = file2.exists() ? true : file2.mkdirs();
            if (zMkdirs) {
                file = new File(strReplaceAll);
                try {
                    if (!file.exists()) {
                        zCreateNewFile = file.createNewFile();
                    } else if (z && (zMkdirs = file.delete())) {
                        zCreateNewFile = file.createNewFile();
                    }
                    zMkdirs = zCreateNewFile;
                } catch (IOException unused) {
                }
            } else {
                file = null;
            }
        }
        if (zMkdirs) {
            return file;
        }
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:137:0x020e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String b(java.lang.String r16, long r17, long r19) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s7q.b(java.lang.String, long, long):java.lang.String");
    }

    public static boolean c(String str, String str2, String str3, boolean z) throws Throwable {
        FileWriter fileWriter;
        String[] list;
        String str4 = str2 + "fblog" + str3 + ".txt";
        if (a && str2 != null) {
            LogUtil.d("FbLogFile", "deleteFileMoreThan2Days");
            a = false;
            File file = new File(str2);
            if (file.isDirectory() && (list = file.list()) != null) {
                Arrays.sort(list);
                ArrayList arrayList = new ArrayList();
                for (String str5 : list) {
                    if (str5 != null && str5.startsWith("fblog")) {
                        arrayList.add(str5);
                    }
                }
                int size = arrayList.size();
                for (int i = 0; i < size - 2; i++) {
                    String str6 = str2 + ((String) arrayList.get(i));
                    LogUtil.d("FbLogFile", "deleteFileByPath:" + str6);
                    if (str6 != null) {
                        File file2 = new File(str6);
                        if (file2.exists()) {
                            file2.delete();
                        }
                    }
                }
            }
        }
        File fileA = a(str4, false);
        if (fileA != null) {
            FileWriter fileWriter2 = null;
            try {
                try {
                    fileWriter = new FileWriter(fileA, z);
                } catch (IOException unused) {
                }
                try {
                    fileWriter.write(str);
                    fileWriter.flush();
                    fileWriter.close();
                } catch (IOException unused2) {
                    fileWriter2 = fileWriter;
                    if (fileWriter2 != null) {
                        fileWriter2.close();
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    if (fileWriter2 != null) {
                        try {
                            fileWriter2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused4) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return false;
    }
}
