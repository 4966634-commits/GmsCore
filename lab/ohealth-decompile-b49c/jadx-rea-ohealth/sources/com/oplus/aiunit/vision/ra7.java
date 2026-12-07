package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.sa7;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\t\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/ra7;", "", "<init>", "()V", "Ljava/io/File;", "dir", "b", "(Ljava/io/File;)Ljava/io/File;", "Lcom/oplus/aiunit/vision/sa7$a$a;", "spec", "Lkotlin/Triple;", "d", "(Lcom/oplus/aiunit/vision/sa7$a$a;)Lkotlin/Triple;", "Lcom/oplus/aiunit/vision/sa7$b$a;", "Lkotlin/Pair;", "c", "(Lcom/oplus/aiunit/vision/sa7$b$a;)Lkotlin/Pair;", "root", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;)V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportOutputDirs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportOutputDirs.kt\ncom/heytap/health/video/internal/export/ExportOutputDirs\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,60:1\n1#2:61\n13472#3,2:62\n*S KotlinDebug\n*F\n+ 1 ExportOutputDirs.kt\ncom/heytap/health/video/internal/export/ExportOutputDirs\n*L\n52#1:62,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ra7 {

    @NotNull
    public static final ra7 a = new ra7();

    public final void a(@NotNull File root) {
        Intrinsics.checkNotNullParameter(root, "root");
        if (root.exists()) {
            File[] fileArrListFiles = root.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    Intrinsics.checkNotNull(file);
                    if (!FilesKt.deleteRecursively(file)) {
                        FilesKt.deleteRecursively(file);
                    }
                }
            }
            FilesKt.deleteRecursively(root);
        }
    }

    @NotNull
    public final File b(@NotNull File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    @NotNull
    public final Pair<File, File> c(@NotNull sa7.b.a spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        throw null;
    }

    @NotNull
    public final Triple<File, File, File> d(@NotNull sa7.a.Sequence spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        File fileB = b(spec.getOutputRootDir());
        File file = new File(fileB, spec.getBgSubDirName());
        file.mkdirs();
        File file2 = new File(fileB, spec.getPortraitSubDirName());
        file2.mkdirs();
        return new Triple<>(fileB, file, file2);
    }
}
