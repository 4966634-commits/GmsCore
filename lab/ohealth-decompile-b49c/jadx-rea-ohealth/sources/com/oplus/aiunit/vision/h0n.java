package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\tJ'\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rJ/\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/h0n;", "", "<init>", "()V", "Ljava/io/File;", "shareRoot", "", "packageName", "e", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "", "shareId", "f", "(Ljava/io/File;Ljava/lang/String;J)Ljava/io/File;", "g", "d", "source", "c", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;J)Ljava/io/File;", "", "b", "(Ljava/io/File;Ljava/lang/String;)V", "packageDir", "", "keepShareDir", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;Z)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateShareArtifacts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareArtifacts.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareArtifacts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
/* loaded from: classes2.dex */
public final class h0n {

    @NotNull
    public static final h0n a = new h0n();

    public final void a(@NotNull File packageDir, boolean keepShareDir) {
        Intrinsics.checkNotNullParameter(packageDir, "packageDir");
        if (keepShareDir || !packageDir.exists()) {
            return;
        }
        ep7.a.h(packageDir);
    }

    public final void b(@NotNull File shareRoot, @NotNull String packageName) {
        Intrinsics.checkNotNullParameter(shareRoot, "shareRoot");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        File fileE = e(shareRoot, packageName);
        if (fileE.exists()) {
            ep7.a.h(fileE);
        }
        File fileG = g(shareRoot, packageName);
        if (fileG.exists()) {
            fileG.delete();
        }
    }

    @Nullable
    public final File c(@NotNull File source, @NotNull File shareRoot, @NotNull String packageName, long shareId) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(shareRoot, "shareRoot");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (shareId <= 0 || StringsKt.isBlank(packageName) || !source.isDirectory()) {
            return null;
        }
        File fileF = f(shareRoot, packageName, shareId);
        if (fileF.exists()) {
            ep7.a.h(fileF);
            if (fileF.exists()) {
                return null;
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ep7 ep7Var = ep7.a;
            String absolutePath = source.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String absolutePath2 = fileF.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(ep7Var.f(absolutePath, absolutePath2, false)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        if (((Boolean) objM4889constructorimpl).booleanValue() && fileF.isDirectory()) {
            return fileF;
        }
        return null;
    }

    @Nullable
    public final File d(@NotNull File shareRoot, @NotNull String packageName, long shareId) {
        Intrinsics.checkNotNullParameter(shareRoot, "shareRoot");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (shareId <= 0 || StringsKt.isBlank(packageName)) {
            return null;
        }
        return c(e(shareRoot, packageName), shareRoot, packageName, shareId);
    }

    @NotNull
    public final File e(@NotNull File shareRoot, @NotNull String packageName) {
        Intrinsics.checkNotNullParameter(shareRoot, "shareRoot");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new File(shareRoot, packageName);
    }

    @NotNull
    public final File f(@NotNull File shareRoot, @NotNull String packageName, long shareId) {
        Intrinsics.checkNotNullParameter(shareRoot, "shareRoot");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new File(shareRoot, packageName + "_" + shareId);
    }

    @NotNull
    public final File g(@NotNull File shareRoot, @NotNull String packageName) {
        Intrinsics.checkNotNullParameter(shareRoot, "shareRoot");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new File(shareRoot, packageName + ".zip");
    }
}
