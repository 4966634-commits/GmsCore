package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.facekit.packageBin.font.LanguageWatchFaceNameLoader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/q5h;", "", "<init>", "()V", "", "packageResourceRoot", "Lcom/oplus/aiunit/vision/nvo;", "manifest", "Lcom/oplus/aiunit/vision/p5h;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/nvo;)Lcom/oplus/aiunit/vision/p5h;", "table", "Lcom/oplus/aiunit/vision/npl;", "stringPool", "", "b", "(Lcom/oplus/aiunit/vision/p5h;Lcom/oplus/aiunit/vision/npl;)V", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class q5h {

    @NotNull
    public static final q5h a = new q5h();

    @NotNull
    public final RootNameLocaleTable a(@NotNull String packageResourceRoot, @NotNull WatchFaceManifest manifest) {
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        List<LanguageWatchFaceNameEntry> listA = LanguageWatchFaceNameLoader.a.a(packageResourceRoot);
        return !listA.isEmpty() ? RootNameLocaleTable.INSTANCE.a(listA) : RootNameLocaleTable.INSTANCE.b(manifest);
    }

    public final void b(@NotNull RootNameLocaleTable table, @NotNull npl stringPool) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(stringPool, "stringPool");
        if (table.b()) {
            stringPool.c(EncodingMode.NORMAL);
            stringPool.c(EncodingMode.AOD);
        }
    }
}
