package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.heytap.accessory.file.model.Constant;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001d\u0010\u0019J\u0015\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u0004\u0018\u00010\u00122\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\b\b\u0002\u0010(\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J#\u0010\u001f\u001a\u00020\u00172\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040+2\u0006\u0010-\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010.J/\u00104\u001a\u0004\u0018\u00010\u00122\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\b4\u00105J7\u00108\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/dp7;", "", "<init>", "()V", "", "filePath", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Ljava/lang/String;", "", "src", "k", "(Ljava/util/List;)Ljava/util/List;", Constant.SOURCE_PATH, "sinkPath", "", "delete", "e", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "Ljava/io/File;", "temp", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/io/File;Z)Z", "file", "", "g", "(Ljava/io/File;)V", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)V", "fileOrDirectory", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "f", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/io/File;)Ljava/lang/String;", DataCollection.CONTENT, "dir", "name", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "sinkDir", "sinkFileName", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "", "sources", "targetAbsolutePath", "(Ljava/util/Set;Ljava/lang/String;)V", "Lcom/google/gson/Gson;", "gson", "configObj", "baseFileDir", "configName", "n", "(Lcom/google/gson/Gson;Ljava/lang/Object;Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "", "files", "d", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Z)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtil.kt\ncom/heytap/health/watch/watchface/business/flexible/engine/util/FileUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,363:1\n1563#2:364\n1634#2,3:365\n1869#2,2:369\n1#3:368\n*S KotlinDebug\n*F\n+ 1 FileUtil.kt\ncom/heytap/health/watch/watchface/business/flexible/engine/util/FileUtil\n*L\n24#1:364\n24#1:365,3\n352#1:369,2\n*E\n"})
/* loaded from: classes2.dex */
public final class dp7 {

    @NotNull
    public static final dp7 a = new dp7();

    public static /* synthetic */ boolean c(dp7 dp7Var, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "";
        }
        return dp7Var.b(str, str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(@NotNull String sinkPath, @NotNull File temp, boolean delete) throws Throwable {
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(sinkPath, "sinkPath");
        Intrinsics.checkNotNullParameter(temp, "temp");
        File file = new File(sinkPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(temp);
            try {
                fileOutputStream = new FileOutputStream(sinkPath + "/" + temp.getName());
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream2.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                    fileOutputStream.flush();
                    if (delete) {
                        g(temp);
                    }
                    try {
                        fileInputStream2.close();
                    } catch (IOException e) {
                        hnp.a("FileUtil", "[copyFile]  fileInputStream IOException " + e.getMessage());
                    }
                    try {
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        hnp.a("FileUtil", "[copyFile]  fileOutputStream IOException " + e2.getMessage());
                    }
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    fileInputStream = fileInputStream2;
                    try {
                        hnp.a("FileUtil", "[copyFile]  Exception " + e.getMessage());
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e4) {
                                hnp.a("FileUtil", "[copyFile]  fileInputStream IOException " + e4.getMessage());
                            }
                        }
                        if (fileOutputStream == null) {
                            return false;
                        }
                        try {
                            fileOutputStream.close();
                            return false;
                        } catch (IOException e5) {
                            hnp.a("FileUtil", "[copyFile]  fileOutputStream IOException " + e5.getMessage());
                            return false;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e6) {
                                hnp.a("FileUtil", "[copyFile]  fileInputStream IOException " + e6.getMessage());
                            }
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e7) {
                            hnp.a("FileUtil", "[copyFile]  fileOutputStream IOException " + e7.getMessage());
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                }
            } catch (Exception e8) {
                e = e8;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e9) {
            e = e9;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(@NotNull String sourcePath, @NotNull String sinkDir, @NotNull String sinkFileName) throws Throwable {
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(sinkDir, "sinkDir");
        Intrinsics.checkNotNullParameter(sinkFileName, "sinkFileName");
        File file = new File(sinkDir);
        if (!file.exists()) {
            file.mkdirs();
        }
        FileInputStream fileInputStream = null;
        try {
            File file2 = new File(sourcePath);
            FileInputStream fileInputStream2 = new FileInputStream(file2);
            try {
                if (Intrinsics.areEqual(sinkFileName, "")) {
                    sinkFileName = file2.getName();
                }
                fileOutputStream = new FileOutputStream(sinkDir + "/" + sinkFileName);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream2.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                    fileOutputStream.flush();
                    try {
                        fileInputStream2.close();
                    } catch (IOException e) {
                        hnp.a("FileUtil", "[copyFile]  fileInputStream IOException " + e.getMessage());
                    }
                    try {
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        hnp.a("FileUtil", "[copyFile]  fileOutputStream IOException " + e2.getMessage());
                    }
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    fileInputStream = fileInputStream2;
                    try {
                        hnp.a("FileUtil", "[copyFile]  Exception " + e.getMessage());
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e4) {
                                hnp.a("FileUtil", "[copyFile]  fileInputStream IOException " + e4.getMessage());
                            }
                        }
                        if (fileOutputStream == null) {
                            return false;
                        }
                        try {
                            fileOutputStream.close();
                            return false;
                        } catch (IOException e5) {
                            hnp.a("FileUtil", "[copyFile]  fileOutputStream IOException " + e5.getMessage());
                            return false;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e6) {
                                hnp.a("FileUtil", "[copyFile]  fileInputStream IOException " + e6.getMessage());
                            }
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e7) {
                            hnp.a("FileUtil", "[copyFile]  fileOutputStream IOException " + e7.getMessage());
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                }
            } catch (Exception e8) {
                e = e8;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e9) {
            e = e9;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public final void d(String sourcePath, String sinkPath, String[] files, boolean delete) throws Exception {
        File file;
        if (files == null || files.length == 0) {
            return;
        }
        Iterator it = ArrayIteratorKt.iterator(files);
        while (it.hasNext()) {
            String str = (String) it.next();
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            if (StringsKt.endsWith$default(sourcePath, separator, false, 2, (Object) null)) {
                file = new File(sourcePath + str);
            } else {
                file = new File(sourcePath + separator + str);
            }
            if (file.isDirectory()) {
                boolean zE = e(sourcePath + "/" + str, sinkPath + "/" + str, delete);
                StringBuilder sb = new StringBuilder();
                sb.append("[copyFile] copeStatus ");
                sb.append(zE);
                hnp.a("FileUtil", sb.toString());
                if (!zE) {
                    throw new Exception("copyFolder error");
                }
            } else {
                if (!file.exists() || !file.isFile() || !file.canRead()) {
                    hnp.a("FileUtil", "[copyFile]  oldFile not exist ||ldFile not file ||oldFile cannot read");
                    throw new Exception("oldFile not exist ||ldFile not file ||oldFile cannot read");
                }
                if (!a(sinkPath, file, delete)) {
                    throw new Exception("copyFile error");
                }
            }
        }
    }

    public final boolean e(@NotNull String sourcePath, @NotNull String sinkPath, boolean delete) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(sinkPath, "sinkPath");
        hnp.a("FileUtil", "[copyFolder] copy from " + sourcePath + " to " + sinkPath);
        try {
            File file = new File(sinkPath);
            if (!file.exists() && !file.mkdirs()) {
                hnp.a("FileUtil", "copyFolder: cannot create directory.");
                return false;
            }
            File file2 = new File(sourcePath);
            d(sourcePath, sinkPath, file2.list(), delete);
            if (!delete) {
                return true;
            }
            g(file2);
            return true;
        } catch (Exception e) {
            hnp.a("FileUtil", "copyFolder: cannot create directory.Exception " + e.getMessage());
            return false;
        }
    }

    public final void f(@NotNull Set<String> sources, @NotNull String targetAbsolutePath) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(targetAbsolutePath, "targetAbsolutePath");
        Iterator<T> it = sources.iterator();
        while (it.hasNext()) {
            c(a, (String) it.next(), targetAbsolutePath, null, 4, null);
        }
    }

    public final void g(@Nullable File file) {
        if (file == null || !file.exists()) {
            return;
        }
        hnp.a("FileUtil", "[deleteFile]  delete " + file.delete());
    }

    public final void h(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        g(new File(filePath));
    }

    public final void i(@Nullable File fileOrDirectory) {
        if (fileOrDirectory == null || !fileOrDirectory.exists()) {
            return;
        }
        if (fileOrDirectory.isDirectory()) {
            File[] fileArrListFiles = fileOrDirectory.listFiles();
            if (fileArrListFiles == null) {
                fileOrDirectory.delete();
                return;
            }
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file = (File) it.next();
                if (file.isDirectory()) {
                    i(file);
                }
                file.delete();
            }
        }
        fileOrDirectory.delete();
    }

    public final void j(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        i(new File(filePath));
    }

    @NotNull
    public final List<String> k(@NotNull List<String> src) {
        Intrinsics.checkNotNullParameter(src, "src");
        List<String> list = src;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a.l((String) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public final String l(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        String strSubstring = filePath.substring(StringsKt.lastIndexOf$default((CharSequence) filePath, "/", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public final String m(@Nullable File f) throws Throwable {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(f));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        bufferedReader2.close();
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        return string;
                    }
                    sb.append(line);
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Nullable
    public final File n(@NotNull Gson gson, @NotNull Object configObj, @NotNull File baseFileDir, @NotNull String configName) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(configObj, "configObj");
        Intrinsics.checkNotNullParameter(baseFileDir, "baseFileDir");
        Intrinsics.checkNotNullParameter(configName, "configName");
        String json = gson.toJson(configObj);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        String absolutePath = baseFileDir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return o(json, absolutePath, configName);
    }

    @Nullable
    public final File o(@NotNull String content, @NotNull String dir, @NotNull String name) throws Throwable {
        FileWriter fileWriter;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        File file = new File(dir);
        if (!file.exists()) {
            hnp.a("FileUtil", "[writeToFile] --> mkdirs=" + file.mkdirs());
        }
        File file2 = new File(dir, name);
        FileWriter fileWriter2 = null;
        try {
            fileWriter = new FileWriter(file2);
            try {
                try {
                    fileWriter.write(content);
                    fileWriter.flush();
                    fileWriter.close();
                    ot9.a(fileWriter, "FileUtil");
                    return file2;
                } catch (IOException e) {
                    e = e;
                    hnp.b("FileUtil", "[writeToFile] --> error=" + e.getMessage());
                    ot9.a(fileWriter, "FileUtil");
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileWriter2 = fileWriter;
                ot9.a(fileWriter2, "FileUtil");
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            fileWriter = null;
        } catch (Throwable th2) {
            th = th2;
            ot9.a(fileWriter2, "FileUtil");
            throw th;
        }
    }
}
