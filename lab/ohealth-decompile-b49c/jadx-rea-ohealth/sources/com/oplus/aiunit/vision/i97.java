package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.ExportCancelledException;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\fJ)\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/i97;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/jb7;", "runHandle", "Ljava/io/File;", "outputRoot", "Lcom/oplus/aiunit/vision/ha7;", "writePool", "", "d", "(Lcom/oplus/aiunit/vision/jb7;Ljava/io/File;Lcom/oplus/aiunit/vision/ha7;)V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class i97 {

    @NotNull
    public static final i97 a = new i97();

    public static /* synthetic */ void c(i97 i97Var, jb7 jb7Var, File file, ha7 ha7Var, int i, Object obj) {
        if ((i & 4) != 0) {
            ha7Var = null;
        }
        i97Var.b(jb7Var, file, ha7Var);
    }

    public static /* synthetic */ void e(i97 i97Var, jb7 jb7Var, File file, ha7 ha7Var, int i, Object obj) {
        if ((i & 4) != 0) {
            ha7Var = null;
        }
        i97Var.d(jb7Var, file, ha7Var);
    }

    public final void a(jb7 runHandle, File outputRoot, ha7 writePool) {
        if (writePool != null) {
            ha7.e(writePool, 0L, 1, null);
        }
        ra7 ra7Var = ra7.a;
        ra7Var.a(outputRoot);
        if (outputRoot.exists()) {
            tho.e("ExportCancellation", "export root still exists after delete, retry: " + outputRoot.getAbsolutePath());
            ra7Var.a(outputRoot);
        }
    }

    public final void b(@NotNull jb7 runHandle, @Nullable File outputRoot, @Nullable ha7 writePool) {
        Intrinsics.checkNotNullParameter(runHandle, "runHandle");
        if (!runHandle.b() || outputRoot == null) {
            return;
        }
        a(runHandle, outputRoot, writePool);
    }

    public final void d(@NotNull jb7 runHandle, @NotNull File outputRoot, @Nullable ha7 writePool) {
        Intrinsics.checkNotNullParameter(runHandle, "runHandle");
        Intrinsics.checkNotNullParameter(outputRoot, "outputRoot");
        if (runHandle.b()) {
            a(runHandle, outputRoot, writePool);
            throw new ExportCancelledException();
        }
    }
}
