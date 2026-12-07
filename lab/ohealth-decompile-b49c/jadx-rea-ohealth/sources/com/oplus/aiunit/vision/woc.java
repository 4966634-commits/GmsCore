package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000bJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/woc;", "", "<init>", "()V", "Ljava/io/File;", "cacheDir", "d", "(Ljava/io/File;)Ljava/io/File;", "dir", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;)V", "file", "c", "Ljava/io/InputStream;", "source", "tempDir", "", "limitFileName", "b", "(Ljava/io/InputStream;Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "music_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMusicTransferTempFileHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusicTransferTempFileHelper.kt\ncom/heytap/health/watch/music/transfer/helper/MusicTransferTempFileHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,63:1\n13472#2,2:64\n*S KotlinDebug\n*F\n+ 1 MusicTransferTempFileHelper.kt\ncom/heytap/health/watch/music/transfer/helper/MusicTransferTempFileHelper\n*L\n23#1:64,2\n*E\n"})
/* loaded from: classes2.dex */
public final class woc {

    @NotNull
    public static final woc a = new woc();

    @JvmStatic
    public static final void a(@NotNull File dir) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (dir.exists() && (fileArrListFiles = dir.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                c(file);
            }
        }
    }

    @JvmStatic
    @Nullable
    public static final File b(@NotNull InputStream source, @NotNull File tempDir, @NotNull String limitFileName) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(tempDir, "tempDir");
        Intrinsics.checkNotNullParameter(limitFileName, "limitFileName");
        if (!tempDir.exists() && !tempDir.mkdirs()) {
            f2b.v("MusicTransferTempFileHelper", "mkdirs failed: " + tempDir.getAbsolutePath());
            return null;
        }
        File file = new File(tempDir, limitFileName);
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    ByteStreamsKt.copyTo$default(source, fileOutputStream, 0, 2, null);
                    fileOutputStream.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    CloseableKt.closeFinally(source, null);
                    return file;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            f2b.v("MusicTransferTempFileHelper", "copyToTemp failed: " + th.getMessage());
            c(file);
            return null;
        }
    }

    @JvmStatic
    public static final void c(@Nullable File file) {
        if (file == null) {
            return;
        }
        try {
            if (!file.exists() || file.delete()) {
                return;
            }
            f2b.v("MusicTransferTempFileHelper", "delete failed: " + file.getAbsolutePath());
        } catch (Throwable th) {
            f2b.v("MusicTransferTempFileHelper", "delete exception: " + th.getMessage());
        }
    }

    @JvmStatic
    @NotNull
    public static final File d(@NotNull File cacheDir) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        File file = new File(cacheDir, "music_oaf_xfer");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
