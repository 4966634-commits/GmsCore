package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J%\u0010'\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J)\u0010+\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#2\b\u0010)\u001a\u0004\u0018\u00010\u00042\b\u0010*\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b+\u0010(J\u001d\u0010.\u001a\u00020\u000f2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J7\u00102\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001002\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b2\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0004048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00105R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0004048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00105¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/ep7;", "", "<init>", "()V", "", "filePath", "", "k", "(Ljava/lang/String;)J", "", "photoCount", "j", "(I)J", Constant.SOURCE_PATH, "sinkPath", "", "delete", "f", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "Ljava/io/File;", "temp", "c", "(Ljava/lang/String;Ljava/io/File;Z)Z", "file", "", "g", "(Ljava/io/File;)V", "fileOrDirectory", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)V", "sinkDir", "sinkFileName", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "assetPath", "targetPath", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "srcPath", "dstPath", "b", "", "filePaths", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)Z", "", "files", "e", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Z)V", "", "Ljava/util/Set;", "VALID_IMAGE_EXTENSIONS", "VALID_IMAGE_MIME_TYPES", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtil.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/engine/util/FileUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,463:1\n1563#2:464\n1634#2,3:465\n1869#2,2:469\n1761#2,3:471\n1740#2,2:474\n1742#2:477\n1761#2,2:478\n1763#2:481\n1#3:468\n29#4:476\n29#4:480\n*S KotlinDebug\n*F\n+ 1 FileUtil.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/engine/util/FileUtil\n*L\n37#1:464\n37#1:465,3\n408#1:469,2\n422#1:471,3\n432#1:474,2\n432#1:477\n447#1:478,2\n447#1:481\n437#1:476\n449#1:480\n*E\n"})
/* loaded from: classes2.dex */
public final class ep7 {

    @NotNull
    public static final ep7 a = new ep7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> VALID_IMAGE_EXTENSIONS = SetsKt.setOf((Object[]) new String[]{".png", ".jpg", ".jpeg", ".heic", ".heif", ".webp", ".bmp"});

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> VALID_IMAGE_MIME_TYPES = SetsKt.setOf((Object[]) new String[]{MimeTypes.IMAGE_PNG, MimeTypes.IMAGE_JPEG, MimeTypes.IMAGE_HEIC, MimeTypes.IMAGE_HEIF, MimeTypes.IMAGE_WEBP, MimeTypes.IMAGE_BMP});
    public static final int d = 8;

    @JvmStatic
    public static final long j(int photoCount) {
        return RangesKt.coerceAtLeast(photoCount, 0) * 1228800;
    }

    @JvmStatic
    public static final long k(@Nullable String filePath) {
        if (filePath != null && filePath.length() != 0) {
            try {
                File file = new File(filePath);
                if (file.exists() && file.isFile()) {
                    return RangesKt.coerceAtLeast(file.length(), 0L);
                }
                return 0L;
            } catch (Exception e) {
                hnp.g("FileUtil", "getFileSize failed, filePath=" + filePath + ", error=" + e);
            }
        }
        return 0L;
    }

    public final void a(@NotNull Context context, @NotNull String assetPath, @NotNull String targetPath) throws Throwable {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetPath, "assetPath");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        hnp.a("FileUtil", "[copyAssetsFiles] assetPath " + assetPath + " savePath " + targetPath);
        try {
            String[] list = context.getResources().getAssets().list(assetPath);
            hnp.a("FileUtil", "[copyAssetsFiles] fileNames " + Arrays.toString(list));
            if (list == null || list.length <= 0) {
                hnp.a("FileUtil", "copyAssetsToDst targetPath " + targetPath);
                b(context, assetPath, targetPath);
                return;
            }
            Iterator it = ArrayIteratorKt.iterator(list);
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (TextUtils.isEmpty(assetPath) || Intrinsics.areEqual("/", assetPath)) {
                    Intrinsics.checkNotNull(str2);
                    str = str2;
                } else if (StringsKt.endsWith$default(assetPath, "/", false, 2, (Object) null)) {
                    str = assetPath + str2;
                } else {
                    str = assetPath + "/" + str2;
                }
                a(context, str, targetPath + "/" + str2);
                hnp.a("FileUtil", "copyAssetsFiles targetName " + targetPath + "/" + str2);
            }
        } catch (Exception e) {
            hnp.b("FileUtil", "[copyAssetsFiles] Exception " + e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2 A[Catch: IOException -> 0x00be, TRY_LEAVE, TryCatch #8 {IOException -> 0x00be, blocks: (B:43:0x00ba, B:47:0x00c2), top: B:57:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(@NotNull Context context, @Nullable String srcPath, @Nullable String dstPath) throws Throwable {
        FileOutputStream fileOutputStream;
        String message;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(context, "context");
        InputStream inputStream = null;
        try {
            File file = new File(dstPath);
            File file2 = new File(file.getParent());
            if (!file2.exists()) {
                file2.mkdirs();
            }
            AssetManager assets = context.getAssets();
            Intrinsics.checkNotNull(srcPath);
            InputStream inputStreamOpen = assets.open(srcPath);
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            fileOutputStream.flush();
                            inputStreamOpen.close();
                            fileOutputStream.close();
                            try {
                                inputStreamOpen.close();
                                fileOutputStream.close();
                                return;
                            } catch (IOException e) {
                                message = e.getMessage();
                                sb = new StringBuilder();
                                sb.append("[copyAssetsToDst]IOException ");
                                sb.append(message);
                                hnp.b("FileUtil", sb.toString());
                                return;
                            }
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } catch (Exception e2) {
                    inputStream = inputStreamOpen;
                    e = e2;
                    try {
                        hnp.b("FileUtil", "[copyAssetsToDst]Exception " + e.getMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e3) {
                                message = e3.getMessage();
                                sb = new StringBuilder();
                                sb.append("[copyAssetsToDst]IOException ");
                                sb.append(message);
                                hnp.b("FileUtil", sb.toString());
                                return;
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e4) {
                                hnp.b("FileUtil", "[copyAssetsToDst]IOException " + e4.getMessage());
                                throw th;
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    inputStream = inputStreamOpen;
                    th = th2;
                    if (inputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e5) {
                inputStream = inputStreamOpen;
                e = e5;
                fileOutputStream = null;
            } catch (Throwable th3) {
                inputStream = inputStreamOpen;
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e6) {
            e = e6;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(@NotNull String sinkPath, @NotNull File temp, boolean delete) throws Throwable {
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
    public final boolean d(@NotNull String sourcePath, @NotNull String sinkDir, @NotNull String sinkFileName) {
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

    public final void e(String sourcePath, String sinkPath, String[] files, boolean delete) throws Exception {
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
                boolean zF = f(sourcePath + "/" + str, sinkPath + "/" + str, delete);
                StringBuilder sb = new StringBuilder();
                sb.append("[copyFile] copeStatus ");
                sb.append(zF);
                hnp.a("FileUtil", sb.toString());
                if (!zF) {
                    throw new Exception("copyFolder error");
                }
            } else {
                if (!file.exists() || !file.isFile() || !file.canRead()) {
                    hnp.a("FileUtil", "[copyFile]  oldFile not exist ||ldFile not file ||oldFile cannot read");
                    throw new Exception("oldFile not exist ||ldFile not file ||oldFile cannot read");
                }
                if (!c(sinkPath, file, delete)) {
                    throw new Exception("copyFile error");
                }
            }
        }
    }

    public final boolean f(@NotNull String sourcePath, @NotNull String sinkPath, boolean delete) {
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
            e(sourcePath, sinkPath, file2.list(), delete);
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

    public final void g(@Nullable File file) {
        if (file == null || !file.exists()) {
            return;
        }
        hnp.a("FileUtil", "[deleteFile]  delete " + file.delete());
    }

    public final void h(@Nullable File fileOrDirectory) {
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
                    h(file);
                }
                file.delete();
            }
        }
        fileOrDirectory.delete();
    }

    public final void i(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        h(new File(filePath));
    }

    public final boolean l(@Nullable List<String> filePaths) {
        String type;
        List<String> list = filePaths;
        if (list == null || list.isEmpty()) {
            return false;
        }
        ContentResolver contentResolver = jf8.a().getContentResolver();
        List<String> list2 = filePaths;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return true;
        }
        for (String str : list2) {
            if (str == null || str.length() == 0) {
                return false;
            }
            try {
                type = contentResolver.getType(Uri.parse(str));
            } catch (Exception e) {
                hnp.g("FileUtil", "isValidImageFormat getType exception: " + e);
                type = null;
            }
            if (type == null || type.length() == 0) {
                return false;
            }
            Set<String> set = VALID_IMAGE_MIME_TYPES;
            String lowerCase = type.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!set.contains(lowerCase)) {
                return false;
            }
        }
        return true;
    }
}
