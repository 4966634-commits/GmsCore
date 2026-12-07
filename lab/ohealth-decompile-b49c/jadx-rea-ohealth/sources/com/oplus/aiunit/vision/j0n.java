package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/j0n;", "", "<init>", "()V", "Ljava/io/File;", "downloadsRoot", "", "packageName", "c", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "packageDir", "dest", "b", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "source", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;Ljava/io/File;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateShareDebugDump.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareDebugDump.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareDebugDump\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
/* loaded from: classes2.dex */
public final class j0n {

    @NotNull
    public static final j0n a = new j0n();

    public final boolean a(File source, File dest) {
        try {
            String[] list = source.list();
            if (list == null) {
                return true;
            }
            for (String str : list) {
                File file = new File(source, str);
                File file2 = new File(dest, str);
                if (!file.isDirectory()) {
                    FilesKt.copyTo$default(file, file2, true, 0, 4, null);
                } else if ((!file2.mkdirs() && !file2.isDirectory()) || !a(file, file2)) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @NotNull
    public final File b(@NotNull File packageDir, @NotNull File dest) {
        Intrinsics.checkNotNullParameter(packageDir, "packageDir");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (!packageDir.isDirectory()) {
            throw new IllegalStateException("share package dir missing: " + packageDir.getAbsolutePath());
        }
        if (dest.exists()) {
            ep7.a.h(dest);
        }
        if (!dest.mkdirs() && !dest.isDirectory()) {
            throw new IllegalStateException("cannot create debug dump dir: " + dest.getAbsolutePath());
        }
        if (a(packageDir, dest)) {
            return dest;
        }
        throw new IllegalStateException("copy to debug dump failed: " + dest.getAbsolutePath());
    }

    @NotNull
    public final File c(@NotNull File downloadsRoot, @NotNull String packageName) {
        Intrinsics.checkNotNullParameter(downloadsRoot, "downloadsRoot");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (StringsKt.isBlank(packageName)) {
            throw new IllegalArgumentException("packageName blank");
        }
        return new File(new File(downloadsRoot, "Debugs"), packageName);
    }
}
