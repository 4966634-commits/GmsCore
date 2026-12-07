package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/w1q;", "", "<init>", "()V", "", "sourceFolder", "zipFile", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/io/File;", "fileToZip", "filePathName", "ignorePath", "Ljava/util/zip/ZipOutputStream;", "zipOut", "b", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/util/zip/ZipOutputStream;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZipUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipUtil.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/engine/util/ZipUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
/* loaded from: classes2.dex */
public final class w1q {

    @NotNull
    public static final w1q a = new w1q();

    public final void a(@NotNull String sourceFolder, @NotNull String zipFile) throws IOException {
        Intrinsics.checkNotNullParameter(sourceFolder, "sourceFolder");
        Intrinsics.checkNotNullParameter(zipFile, "zipFile");
        FileOutputStream fileOutputStream = new FileOutputStream(zipFile);
        ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
        File file = new File(sourceFolder);
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        b(file, name, file.getName() + "/", zipOutputStream);
        zipOutputStream.close();
        fileOutputStream.close();
    }

    public final void b(File fileToZip, String filePathName, String ignorePath, ZipOutputStream zipOut) throws IOException {
        String str;
        if (fileToZip.isHidden()) {
            return;
        }
        hnp.a("ZipUtil", "filePathName " + filePathName);
        if (StringsKt.startsWith$default(filePathName, ignorePath, false, 2, (Object) null)) {
            str = ignorePath;
            filePathName = filePathName.substring(StringsKt.indexOf$default((CharSequence) filePathName, str, 0, false, 6, (Object) null) + str.length());
            Intrinsics.checkNotNullExpressionValue(filePathName, "substring(...)");
        } else {
            str = ignorePath;
        }
        if (fileToZip.isDirectory()) {
            if (StringsKt.endsWith$default(filePathName, "/", false, 2, (Object) null)) {
                hnp.a("ZipUtil", "compress directory fileName " + filePathName);
                zipOut.putNextEntry(new ZipEntry(filePathName));
            } else {
                hnp.a("ZipUtil", "compress directory fileName/ " + filePathName + "/");
                StringBuilder sb = new StringBuilder();
                sb.append(filePathName);
                sb.append("/");
                zipOut.putNextEntry(new ZipEntry(sb.toString()));
            }
            zipOut.closeEntry();
            File[] fileArrListFiles = fileToZip.listFiles();
            Intrinsics.checkNotNull(fileArrListFiles);
            for (File file : fileArrListFiles) {
                Intrinsics.checkNotNull(file);
                b(file, filePathName + "/" + file.getName(), str, zipOut);
            }
            return;
        }
        hnp.a("ZipUtil", "compress fileToZip " + fileToZip + " - fileName " + filePathName + "\"");
        FileInputStream fileInputStream = new FileInputStream(fileToZip);
        zipOut.putNextEntry(new ZipEntry(filePathName));
        byte[] bArr = new byte[1024];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i < 0) {
                fileInputStream.close();
                return;
            }
            zipOut.write(bArr, 0, i);
        }
    }
}
