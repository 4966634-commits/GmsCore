package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes2.dex */
public class mp7 {

    public class a implements FilenameFilter {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (!TextUtils.isEmpty(str)) {
                boolean z = str.endsWith(".dog3") || str.endsWith(".dog1") || str.endsWith(".dog2");
                boolean z2 = TextUtils.isEmpty(this.a) || str.startsWith(this.a);
                if (z && z2) {
                    return true;
                }
            }
            return false;
        }
    }

    public class b implements Comparator<File> {
        public final /* synthetic */ Map i;

        public b(Map map) {
            this.i = map;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            Long l = (Long) this.i.get(file);
            Long l2 = (Long) this.i.get(file2);
            if (l == null) {
                l = 0L;
            }
            if (l2 == null) {
                l2 = 0L;
            }
            return Long.compare(l2.longValue(), l.longValue());
        }
    }

    public interface c {
        void a(int i, String str);

        void b(int i, File file);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
    
        r16 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0135, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0138, code lost:
    
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013b, code lost:
    
        if (r23 == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0143, code lost:
    
        if (r2.length() <= r16) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0145, code lost:
    
        r23.b(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0149, code lost:
    
        r23.a(-105, "zip file is empty");
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, String str2, List<File> list, long j, c cVar) throws IOException {
        long j2;
        boolean z;
        FileInputStream fileInputStream;
        File fileC = fp7.c(str2);
        String str3 = "";
        if (fileC == null || !fileC.isDirectory() || list == null || list.size() == 0) {
            if (cVar != null) {
                cVar.a(ErrorInfo.ENV_ERROR_NO_HOST, "");
                return;
            }
            return;
        }
        long j3 = 0;
        try {
            boolean z2 = true;
            for (File file : list) {
                if (file != null && file.length() > 0) {
                    z2 = false;
                }
            }
            if (z2) {
                if (cVar != null) {
                    cVar.a(ErrorInfo.ENV_ERROR_NO_HOST, "no match file");
                    return;
                }
                return;
            }
        } catch (Exception unused) {
        }
        File fileD = fp7.d(str2 + File.separator + str);
        if (fileD == null) {
            if (cVar != null) {
                cVar.a(-103, "");
                return;
            }
            return;
        }
        boolean zI = ll0.i();
        byte[] bArr = new byte[1024];
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileD);
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
                try {
                    Iterator<File> it = list.iterator();
                    int i = 100;
                    long length = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        File next = it.next();
                        if (length >= j) {
                            i = 101;
                            break;
                        }
                        if (zI) {
                            j2 = j3;
                            StringBuilder sb = new StringBuilder();
                            sb.append("准备压缩的日志文件 : ");
                            sb.append(next.getName());
                            sb.append(" 压缩的日志大小 : ");
                            z = zI;
                            sb.append(next.length());
                            Log.d("HLog", sb.toString());
                        } else {
                            j2 = j3;
                            z = zI;
                        }
                        str3 = str3 + "upload file name : " + next.getName() + " size : " + next.length() + "\n";
                        length += next.length();
                        try {
                            fileInputStream = new FileInputStream(next);
                        } catch (Exception unused2) {
                            i = 102;
                        }
                        try {
                            zipOutputStream.putNextEntry(new ZipEntry(next.getName()));
                            while (true) {
                                int i2 = fileInputStream.read(bArr);
                                if (i2 <= 0) {
                                    break;
                                } else {
                                    zipOutputStream.write(bArr, 0, i2);
                                }
                            }
                            zipOutputStream.closeEntry();
                            fileInputStream.close();
                            zI = z;
                            j3 = j2;
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        zipOutputStream.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            } finally {
            }
        } catch (Exception e) {
            if (cVar != null) {
                cVar.a(-104, e.toString());
            }
        }
    }

    public static void b(File file) {
        if (file == null) {
            return;
        }
        if (!file.isDirectory()) {
            file.delete();
            return;
        }
        try {
            for (File file2 : file.listFiles()) {
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        b(file2);
                    } else {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
            Log.e("HLog", "delete Directory Files failure !");
        }
    }

    public static void c(String str) {
        File fileC = fp7.c(str);
        if (fileC == null) {
            return;
        }
        b(fileC);
    }

    public static List<File> d(long j, long j2, String str, String str2) {
        long time;
        File[] fileArrListFiles;
        ArrayList<File> arrayList = new ArrayList();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH");
        Log.e("FileZipper", "getFiles:" + simpleDateFormat.format(new Date(j)) + " to " + simpleDateFormat.format(new Date(j2)));
        try {
            time = simpleDateFormat.parse(simpleDateFormat.format(new Date(j))).getTime();
        } catch (ParseException unused) {
            time = j;
        }
        File fileC = fp7.c(str);
        if (fileC != null && (fileArrListFiles = fileC.listFiles(new a(str2))) != null && fileArrListFiles.length > 0) {
            for (File file : fileArrListFiles) {
                try {
                    try {
                        String[] strArrSplit = file.getName().split("\\.")[0].split("_");
                        long time2 = simpleDateFormat.parse(strArrSplit[strArrSplit.length - 4] + "-" + strArrSplit[strArrSplit.length - 3] + "-" + strArrSplit[strArrSplit.length - 2] + "-" + strArrSplit[strArrSplit.length - 1]).getTime();
                        if (j <= 0 || j2 <= 0 || (time2 >= time && time2 <= j2)) {
                            arrayList.add(file);
                        }
                    } catch (Exception unused2) {
                        Log.e("FileZipper", "zip files exception !");
                    }
                } catch (Exception unused3) {
                }
            }
            try {
                HashMap map = new HashMap();
                for (File file2 : arrayList) {
                    map.put(file2, Long.valueOf(file2.lastModified()));
                }
                Collections.sort(arrayList, new b(map));
            } catch (Exception e) {
                Log.e("FileZipper", "sort files exception: " + e.getMessage());
            }
        }
        return arrayList;
    }

    public static void e(long j, long j2, String str, String str2, String str3, String str4, long j3, c cVar) throws IOException {
        List<File> listD = d(j, j2, str, "");
        if (listD == null || listD.size() == 0) {
            if (cVar != null) {
                cVar.a(ErrorInfo.ENV_ERROR_NO_HOST, "no match file");
                return;
            }
            return;
        }
        try {
            Iterator<File> it = listD.iterator();
            while (it.hasNext()) {
                File next = it.next();
                if (next != null && !TextUtils.isEmpty(next.getName()) && !TextUtils.isEmpty(str2) && !next.getName().contains(str2)) {
                    it.remove();
                }
            }
        } catch (Exception unused) {
        }
        a(wn7.c(str4), str3, listD, j3, cVar);
    }

    public static void f(String str, long j, long j2, String str2, String str3, String str4, long j3, c cVar) throws IOException {
        List<File> listD = d(j, j2, str2, "");
        if (listD == null || listD.size() == 0) {
            if (cVar != null) {
                cVar.a(ErrorInfo.ENV_ERROR_NO_HOST, "no match file");
                return;
            }
            return;
        }
        try {
            Iterator<File> it = listD.iterator();
            boolean z = true;
            while (it.hasNext()) {
                File next = it.next();
                if (next != null && !TextUtils.isEmpty(next.getName()) && !next.getName().contains(str)) {
                    it.remove();
                }
                if (next != null && next.length() > 0) {
                    z = false;
                }
            }
            if (z) {
                if (cVar != null) {
                    cVar.a(ErrorInfo.ENV_ERROR_NO_HOST, "no match file");
                    return;
                }
                return;
            }
        } catch (Exception unused) {
        }
        a(wn7.c(str4), str3, listD, j3, cVar);
    }
}
