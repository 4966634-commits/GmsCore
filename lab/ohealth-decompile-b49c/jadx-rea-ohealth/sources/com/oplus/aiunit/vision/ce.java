package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceBean;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.LineNumberReader;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes11.dex */
public class ce {
    public static /* synthetic */ boolean f(String str, File file, String str2) {
        return str2.startsWith(str) && str2.endsWith(".trace");
    }

    public static synchronized void k(Context context) {
        File fileS = s(context);
        AcLogUtil.i("AcOpenCoreTraceFileUtils", "Deleting all trace files from directory: " + fileS.getAbsolutePath());
        if (!fileS.exists()) {
            AcLogUtil.i("AcOpenCoreTraceFileUtils", "Trace directory does not exist, skipping deletion");
            return;
        }
        File[] fileArrListFiles = fileS.listFiles(new FilenameFilter() { // from class: com.oplus.aiunit.vision.wd
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.endsWith(".trace");
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                try {
                    if (file.delete()) {
                        AcLogUtil.i("AcOpenCoreTraceFileUtils", "Trace file deleted successfully: " + file.getName());
                    } else {
                        AcLogUtil.e("AcOpenCoreTraceFileUtils", "Failed to delete trace file: " + file.getName());
                    }
                } catch (Throwable th) {
                    AcLogUtil.e("AcOpenCoreTraceFileUtils", "Error deleting trace file: " + file.getName(), th);
                }
            }
        }
    }

    public static boolean l(File file, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis() - (i * 86400000);
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.oplus.aiunit.vision.ud
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return str.endsWith(".trace");
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return false;
        }
        long j = 0;
        boolean z = false;
        int i2 = 0;
        for (File file2 : fileArrListFiles) {
            if (file2.lastModified() < jCurrentTimeMillis) {
                long length = file2.length();
                if (file2.delete()) {
                    i2++;
                    j += length;
                    AcLogUtil.i("AcOpenCoreTraceFileUtils", "Deleted expired file: " + file2.getName() + ", age: " + ((System.currentTimeMillis() - file2.lastModified()) / 86400000) + " days");
                    z = true;
                } else {
                    AcLogUtil.e("AcOpenCoreTraceFileUtils", "Failed to delete expired file: " + file2.getName());
                }
            }
        }
        if (z) {
            AcLogUtil.i("AcOpenCoreTraceFileUtils", "Expired file cleanup completed, deleted " + i2 + " files, freed " + j + " bytes");
        }
        return z;
    }

    public static boolean m(Context context, File file, long j, final String str) {
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.oplus.aiunit.vision.xd
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                return ce.f(str, file2, str2);
            }
        });
        int i = 0;
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            AcLogUtil.d("AcOpenCoreTraceFileUtils", "No high frequency files found with prefix: " + str);
            return false;
        }
        Arrays.sort(fileArrListFiles, new Comparator() { // from class: com.oplus.aiunit.vision.yd
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            }
        });
        AcLogUtil.i("AcOpenCoreTraceFileUtils", "Found " + fileArrListFiles.length + " high frequency files, starting deletion...");
        long jR = r(context);
        int length = fileArrListFiles.length;
        boolean z = false;
        while (true) {
            if (i >= length) {
                break;
            }
            File file2 = fileArrListFiles[i];
            if (jR <= j) {
                AcLogUtil.i("AcOpenCoreTraceFileUtils", "Size threshold met, stopping high frequency file deletion");
                break;
            }
            long length2 = file2.length();
            if (file2.delete()) {
                jR -= length2;
                AcLogUtil.i("AcOpenCoreTraceFileUtils", "Deleted high frequency file: " + file2.getName() + ", size: " + length2 + ", remaining size: " + jR);
                z = true;
            } else {
                AcLogUtil.e("AcOpenCoreTraceFileUtils", "Failed to delete high frequency file: " + file2.getName());
            }
            i++;
        }
        if (z) {
            AcLogUtil.i("AcOpenCoreTraceFileUtils", "High frequency file cleanup completed");
        }
        return z;
    }

    public static void n(Context context, File file, long j) {
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.oplus.aiunit.vision.ae
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return str.endsWith(".trace");
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        Arrays.sort(fileArrListFiles, new Comparator() { // from class: com.oplus.aiunit.vision.be
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            }
        });
        long jR = r(context);
        AcLogUtil.i("AcOpenCoreTraceFileUtils", "Starting normal file deletion, remaining size: " + jR);
        int length = fileArrListFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            File file2 = fileArrListFiles[i];
            if (jR <= j) {
                AcLogUtil.i("AcOpenCoreTraceFileUtils", "Size threshold met, stopping normal file deletion");
                break;
            }
            long length2 = file2.length();
            if (file2.delete()) {
                jR -= length2;
                AcLogUtil.i("AcOpenCoreTraceFileUtils", "Deleted normal file: " + file2.getName() + ", size: " + length2 + ", remaining size: " + jR);
            } else {
                AcLogUtil.e("AcOpenCoreTraceFileUtils", "Failed to delete normal file: " + file2.getName());
            }
            i++;
        }
        AcLogUtil.i("AcOpenCoreTraceFileUtils", "Normal file deletion completed, final size: " + jR);
    }

    public static synchronized void o(Context context, long j, int i, String str) {
        File fileS = s(context);
        if (fileS.exists()) {
            AcLogUtil.i("AcOpenCoreTraceFileUtils", "Starting file cleanup, current total size: " + r(context) + ", threshold: " + j + ", max days: " + i);
            if (l(fileS, i)) {
                long jR = r(context);
                AcLogUtil.i("AcOpenCoreTraceFileUtils", "After deleting expired files, current size: " + jR);
                if (jR <= j) {
                    AcLogUtil.i("AcOpenCoreTraceFileUtils", "Size threshold met after deleting expired files");
                    return;
                }
            }
            if (!TextUtils.isEmpty(str) && m(context, fileS, j, str)) {
                long jR2 = r(context);
                AcLogUtil.i("AcOpenCoreTraceFileUtils", "After deleting high frequency files, current size: " + jR2);
                if (jR2 <= j) {
                    AcLogUtil.i("AcOpenCoreTraceFileUtils", "Size threshold met after deleting high frequency files");
                    return;
                }
            }
            n(context, fileS, j);
        }
    }

    public static String p(long j) {
        if (j <= 0) {
            return null;
        }
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date(j));
    }

    public static int q(Context context) {
        File[] fileArrListFiles;
        FileReader fileReader;
        File fileS = s(context);
        if (!fileS.exists() || (fileArrListFiles = fileS.listFiles(new FilenameFilter() { // from class: com.oplus.aiunit.vision.zd
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.endsWith(".trace");
            }
        })) == null) {
            return 0;
        }
        int i = 0;
        for (File file : fileArrListFiles) {
            try {
                try {
                    fileReader = new FileReader(file);
                } catch (IOException e) {
                    AcLogUtil.e("AcOpenCoreTraceFileUtils", "getTotalTraceCount error for file: " + file.getName(), e);
                }
            } catch (Throwable th) {
                AcLogUtil.e("AcOpenCoreTraceFileUtils", "getTotalTraceCount error for file: " + file.getName(), th);
            }
            try {
                LineNumberReader lineNumberReader = new LineNumberReader(fileReader);
                try {
                    lineNumberReader.skip(Long.MAX_VALUE);
                    int lineNumber = lineNumberReader.getLineNumber();
                    if (lineNumber > 0) {
                        lineNumber++;
                    }
                    i += lineNumber;
                    lineNumberReader.close();
                    fileReader.close();
                } catch (Throwable th2) {
                    try {
                        lineNumberReader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                try {
                    fileReader.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        }
        return i;
    }

    public static long r(Context context) {
        File fileS = s(context);
        long length = 0;
        if (!fileS.exists()) {
            return 0L;
        }
        File[] fileArrListFiles = fileS.listFiles(new FilenameFilter() { // from class: com.oplus.aiunit.vision.sd
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.endsWith(".trace");
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                length += file.length();
            }
        }
        return length;
    }

    public static File s(Context context) {
        File file = new File(context.getExternalCacheDir(), "account_opencore_trace_data");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static int t(Context context) {
        File[] fileArrListFiles;
        File fileS = s(context);
        if (!fileS.exists() || (fileArrListFiles = fileS.listFiles(new FilenameFilter() { // from class: com.oplus.aiunit.vision.td
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.endsWith(".trace");
            }
        })) == null || fileArrListFiles.length == 0) {
            return 0;
        }
        HashSet hashSet = new HashSet();
        for (File file : fileArrListFiles) {
            String strP = p(file.lastModified());
            if (strP != null) {
                hashSet.add(strP);
            }
        }
        return hashSet.size();
    }

    public static List<AcTraceBean> u(Context context) {
        File fileS = s(context);
        if (!fileS.exists()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = fileS.listFiles(new FilenameFilter() { // from class: com.oplus.aiunit.vision.vd
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.endsWith(".trace");
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                try {
                    arrayList.addAll(v(file));
                } catch (Throwable th) {
                    AcLogUtil.e("AcOpenCoreTraceFileUtils", "readAllTraceFromDir error for file: " + file.getName(), th);
                }
            }
        }
        return arrayList;
    }

    public static synchronized List<AcTraceBean> v(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    FileLock fileLockLock = channel.lock(0L, Long.MAX_VALUE, true);
                    try {
                        if (file.exists() && file.length() != 0) {
                            ArrayList arrayList = new ArrayList();
                            byte[] bArr = new byte[(int) file.length()];
                            randomAccessFile.read(bArr);
                            String strW = w(bArr);
                            if (TextUtils.isEmpty(strW)) {
                                ArrayList arrayList2 = new ArrayList();
                                fileLockLock.release();
                                channel.close();
                                randomAccessFile.close();
                                return arrayList2;
                            }
                            for (String str : strW.split("\n")) {
                                String strTrim = str.trim();
                                if (!TextUtils.isEmpty(strTrim)) {
                                    try {
                                        AcTraceBean acTraceBean = (AcTraceBean) ib.c(strTrim, AcTraceBean.class);
                                        if (acTraceBean != null) {
                                            arrayList.add(acTraceBean);
                                        }
                                    } catch (Exception e) {
                                        AcLogUtil.e("AcOpenCoreTraceFileUtils", "Failed to parse line: " + strTrim, e);
                                    }
                                }
                            }
                            channel.close();
                            randomAccessFile.close();
                            return arrayList;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        fileLockLock.release();
                        channel.close();
                        randomAccessFile.close();
                        return arrayList3;
                    } finally {
                        fileLockLock.release();
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            AcLogUtil.e("AcOpenCoreTraceFileUtils", "readWithFileLock fail", th);
            return new ArrayList();
        }
    }

    public static String w(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                String str = new String(bArr, "UTF-8");
                AcLogUtil.d("AcOpenCoreTraceFileUtils", "Successfully decoded with encoding: UTF-8");
                return str;
            } catch (Exception unused) {
                AcLogUtil.e("AcOpenCoreTraceFileUtils", "Failed to decode with encoding: UTF-8");
                AcLogUtil.e("AcOpenCoreTraceFileUtils", "Failed to decode file content with any encoding");
            }
        }
        return "";
    }

    public static synchronized void x(Context context, String str, List<AcTraceBean> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    Iterator<AcTraceBean> it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(ib.d(it.next()));
                        sb.append('\n');
                    }
                    File file = new File(s(context), str + ".trace");
                    AcLogUtil.i("AcOpenCoreTraceFileUtils", "save " + list.size() + " traces to " + str);
                    try {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                        try {
                            FileChannel channel = randomAccessFile.getChannel();
                            try {
                                FileLock fileLockLock = channel.lock();
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                                    try {
                                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 8192);
                                        try {
                                            bufferedOutputStream.write(sb.toString().getBytes("UTF-8"));
                                            bufferedOutputStream.flush();
                                            bufferedOutputStream.close();
                                            fileOutputStream.close();
                                            channel.close();
                                            randomAccessFile.close();
                                        } finally {
                                        }
                                    } finally {
                                    }
                                } finally {
                                    fileLockLock.release();
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        AcLogUtil.e("AcOpenCoreTraceFileUtils", "saveTraceToFile fail!", th);
                    }
                    return;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AcLogUtil.w("AcOpenCoreTraceFileUtils", "traceBeans is null or empty");
    }
}
