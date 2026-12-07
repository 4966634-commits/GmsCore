package com.heytap.facekit.platform;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0006\u001a\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\u0006\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"", "path", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Ljava/lang/String;", "", "d", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "filePath", "e", "", "bytes", "j", "(Ljava/lang/String;[B)V", "text", "k", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)[B", "", "c", "(Ljava/lang/String;)Z", "b", "folderPath", "", "g", "(Ljava/lang/String;)Ljava/util/List;", "f", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformFileIO.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformFileIO.android.kt\ncom/heytap/facekit/platform/PlatformFileIO_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,119:1\n1#2:120\n13579#3,2:121\n*S KotlinDebug\n*F\n+ 1 PlatformFileIO.android.kt\ncom/heytap/facekit/platform/PlatformFileIO_androidKt\n*L\n41#1:121,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PlatformFileIO_androidKt {
    public static final void a(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        d(path);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File child : fileArrListFiles) {
                Intrinsics.checkNotNullExpressionValue(child, "child");
                if (!FilesKt.deleteRecursively(child)) {
                    throw new IllegalStateException(("Failed to delete child: " + child.getAbsolutePath()).toString());
                }
            }
        }
    }

    public static final boolean b(@NotNull String path) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(new File(path).delete()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            objM4889constructorimpl = Boolean.FALSE;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    public static final boolean c(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        if (file.exists()) {
            return FilesKt.deleteRecursively(file);
        }
        return true;
    }

    public static final void d(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            throw new IllegalArgumentException(("Path exists but is not directory: " + path).toString());
        }
        if (file.mkdirs()) {
            return;
        }
        throw new IllegalStateException(("Failed to create directory: " + path).toString());
    }

    public static final void e(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        File parentFile = new File(filePath).getParentFile();
        if (parentFile == null) {
            return;
        }
        if (parentFile.exists()) {
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IllegalArgumentException(("Parent path exists but is not directory: " + parentFile.getAbsolutePath()).toString());
        }
        if (parentFile.mkdirs()) {
            return;
        }
        throw new IllegalStateException(("Failed to create parent directory: " + parentFile.getAbsolutePath()).toString());
    }

    public static final boolean f(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (StringsKt.isBlank(path)) {
            return false;
        }
        return new File(path).exists();
    }

    @NotNull
    public static final List<String> g(@NotNull String folderPath) {
        Intrinsics.checkNotNullParameter(folderPath, "folderPath");
        File file = new File(folderPath);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            return fileArrListFiles == null ? CollectionsKt.emptyList() : SequencesKt.toList(SequencesKt.map(SequencesKt.filter(ArraysKt.asSequence(fileArrListFiles), new Function1<File, Boolean>() { // from class: com.heytap.facekit.platform.PlatformFileIO_androidKt$listRegularFiles$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(File file2) {
                    return Boolean.valueOf(file2.isFile());
                }
            }), new Function1<File, String>() { // from class: com.heytap.facekit.platform.PlatformFileIO_androidKt$listRegularFiles$2
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(File file2) {
                    return file2.getAbsolutePath();
                }
            }));
        }
        throw new IllegalArgumentException("目录不存在: " + folderPath);
    }

    @NotNull
    public static final byte[] h(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        File file = new File(filePath);
        if (file.isFile()) {
            return FilesKt.readBytes(file);
        }
        throw new IllegalArgumentException(("Path is not a readable file: " + filePath).toString());
    }

    @NotNull
    public static final String i(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        if (file.isFile()) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            return FilesKt.readText(file, UTF_8);
        }
        throw new IllegalArgumentException(("Path is not a readable file: " + path).toString());
    }

    public static final void j(@NotNull String filePath, @NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        FilesKt.writeBytes(new File(filePath), bytes);
    }

    public static final void k(@NotNull String filePath, @NotNull String text) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(text, "text");
        File file = new File(filePath);
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        FilesKt.writeText(file, text, UTF_8);
    }
}
