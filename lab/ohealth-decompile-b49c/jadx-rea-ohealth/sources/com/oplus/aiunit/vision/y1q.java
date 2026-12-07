package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/y1q;", "", "<init>", "()V", "", "zipFilePath", "destinationFolderPath", "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "folderPath", "outputZipFile", "b", "Ljava/io/Closeable;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/Closeable;)V", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZipUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipUtils.kt\ncom/heytap/health/data_migration/utils/ZipUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
/* loaded from: classes10.dex */
public final class y1q {
    public final void a(Closeable c) throws IOException {
        try {
            c.close();
        } catch (Exception unused) {
        }
    }

    public final void b(@NotNull String folderPath, @NotNull String outputZipFile) throws IOException {
        Intrinsics.checkNotNullParameter(folderPath, "folderPath");
        Intrinsics.checkNotNullParameter(outputZipFile, "outputZipFile");
        f2b.c("ZipUtils", "compressFolder() called with: folderPath = " + folderPath + ", outputZipFile = " + outputZipFile);
        File file = new File(folderPath);
        File file2 = new File(outputZipFile);
        String parent = file2.getParent();
        File file3 = parent != null ? new File(parent) : null;
        Boolean boolValueOf = file3 != null ? Boolean.valueOf(file3.exists()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (!boolValueOf.booleanValue()) {
            file3.mkdirs();
        }
        if (file2.exists()) {
            f2b.c("ZipUtils", "zipFile.exists length = " + file2.length());
            file2.delete();
        }
        File[] fileArrListFiles = file.listFiles();
        f2b.c("ZipUtils", "files " + (fileArrListFiles != null ? Integer.valueOf(fileArrListFiles.length) : null));
        if (fileArrListFiles == null) {
            return;
        }
        try {
            byte[] bArr = new byte[1024];
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file2)));
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file4 = (File) it.next();
                f2b.c("ZipUtils", "name " + file4.getName());
                if (file4.isFile()) {
                    zipOutputStream.putNextEntry(new ZipEntry(file4.getName()));
                    FileInputStream fileInputStream = new FileInputStream(file4);
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                    while (true) {
                        int i = bufferedInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            zipOutputStream.write(bArr, 0, i);
                        }
                    }
                    a(bufferedInputStream);
                    a(fileInputStream);
                }
            }
            zipOutputStream.closeEntry();
            a(zipOutputStream);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message != null) {
                f2b.g("ZipUtils", message);
            }
        }
    }

    public final void c(@NotNull String zipFilePath, @NotNull String destinationFolderPath) throws IOException {
        Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
        Intrinsics.checkNotNullParameter(destinationFolderPath, "destinationFolderPath");
        File file = new File(destinationFolderPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(zipFilePath)));
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    return;
                }
                Intrinsics.checkNotNull(nextEntry);
                File file2 = new File(destinationFolderPath, nextEntry.getName());
                if (nextEntry.isDirectory()) {
                    file2.mkdirs();
                } else {
                    File parentFile = file2.getParentFile();
                    if (parentFile != null) {
                        if (parentFile.exists()) {
                            parentFile = null;
                        }
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                    }
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                    while (true) {
                        try {
                            int i = zipInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                bufferedOutputStream.write(bArr, 0, i);
                            }
                        } finally {
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedOutputStream, null);
                }
                zipInputStream.closeEntry();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipInputStream, th);
                throw th2;
            }
        }
    }
}
