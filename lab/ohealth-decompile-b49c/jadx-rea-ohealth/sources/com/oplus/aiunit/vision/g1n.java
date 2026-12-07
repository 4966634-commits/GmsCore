package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/g1n;", "", "<init>", "()V", "Ljava/io/File;", "packageDir", "", "c", "(Ljava/io/File;)V", "zipFile", "d", "(Ljava/io/File;Ljava/io/File;)V", "Ljava/util/zip/ZipOutputStream;", "zos", "", "entryName", "file", "b", "(Ljava/util/zip/ZipOutputStream;Ljava/lang/String;Ljava/io/File;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateShareUserZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareUserZip.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareUserZip\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,52:1\n1255#2,2:53\n1321#2,2:55\n*S KotlinDebug\n*F\n+ 1 TemplateShareUserZip.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareUserZip\n*L\n20#1:53,2\n34#1:55,2\n*E\n"})
/* loaded from: classes2.dex */
public final class g1n {

    @NotNull
    public static final g1n a = new g1n();

    public static final boolean e(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    public final void b(ZipOutputStream zos, String entryName, File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            zos.putNextEntry(new ZipEntry(entryName));
            ByteStreamsKt.copyTo$default(fileInputStream, zos, 0, 2, null);
            zos.closeEntry();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, null);
        } finally {
        }
    }

    public final void c(@NotNull File packageDir) {
        Intrinsics.checkNotNullParameter(packageDir, "packageDir");
        File file = new File(packageDir, "template.json");
        if (!file.isFile() || file.length() <= 0) {
            throw new IllegalStateException("share user assets missing template.json");
        }
        File file2 = new File(packageDir, "images/custom");
        if (file2.isDirectory()) {
            Iterator<File> it = FilesKt.walkTopDown(file2).iterator();
            while (it.hasNext()) {
                if (it.next().isFile()) {
                    return;
                }
            }
        }
        throw new IllegalStateException("share user assets missing images/custom files");
    }

    public final void d(@NotNull File packageDir, @NotNull File zipFile) throws Exception {
        Intrinsics.checkNotNullParameter(packageDir, "packageDir");
        Intrinsics.checkNotNullParameter(zipFile, "zipFile");
        c(packageDir);
        if (zipFile.exists()) {
            zipFile.delete();
        }
        File parentFile = zipFile.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(zipFile));
            try {
                a.b(zipOutputStream, "template.json", new File(packageDir, "template.json"));
                for (File file : SequencesKt.filter(FilesKt.walkTopDown(new File(packageDir, "images/custom")), new Function1() { // from class: com.oplus.aiunit.vision.f1n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(g1n.e((File) obj));
                    }
                })) {
                    a.b(zipOutputStream, FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(file, packageDir)), file);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(zipOutputStream, null);
            } finally {
            }
        } catch (Exception e) {
            if (zipFile.exists()) {
                zipFile.delete();
            }
            throw e;
        }
    }
}
