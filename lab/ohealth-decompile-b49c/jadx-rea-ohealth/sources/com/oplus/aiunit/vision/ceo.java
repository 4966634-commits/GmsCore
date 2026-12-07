package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Ljava/io/File;", "coverFile", "videoFile", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;Ljava/io/File;)Z", "src", "dest", "b", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoCoverAssetPrepareUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoCoverAssetPrepareUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCaseKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,339:1\n1#2:340\n*E\n"})
/* loaded from: classes2.dex */
public final class ceo {
    public static final boolean a(@NotNull File coverFile, @NotNull File videoFile) {
        Intrinsics.checkNotNullParameter(coverFile, "coverFile");
        Intrinsics.checkNotNullParameter(videoFile, "videoFile");
        if (!coverFile.isFile() || !videoFile.isFile()) {
            return false;
        }
        long jLastModified = videoFile.lastModified();
        if (jLastModified <= coverFile.lastModified()) {
            return true;
        }
        return coverFile.setLastModified(jLastModified);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean b(@NotNull File src, @NotNull File dest) {
        File fileM4889constructorimpl;
        File fileM4889constructorimpl2;
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(dest, "dest");
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            fileM4889constructorimpl = Result.m4889constructorimpl(src.getCanonicalFile());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            fileM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(fileM4889constructorimpl) == null) {
            src = fileM4889constructorimpl;
        }
        File file = src;
        try {
            fileM4889constructorimpl2 = Result.m4889constructorimpl(dest.getCanonicalFile());
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            fileM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4892exceptionOrNullimpl(fileM4889constructorimpl2) == null) {
            dest = fileM4889constructorimpl2;
        }
        File file2 = dest;
        boolean z = false;
        if (Intrinsics.areEqual(file.getAbsolutePath(), file2.getAbsolutePath())) {
            return file2.isFile() && file2.length() > 0;
        }
        try {
            Intrinsics.checkNotNull(file);
            Intrinsics.checkNotNull(file2);
            FilesKt.copyTo$default(file, file2, true, 0, 4, null);
            file2.setLastModified(file.lastModified());
            if (file2.isFile() && file2.length() > 0) {
                z = true;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }
}
