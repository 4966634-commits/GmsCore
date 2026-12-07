package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.accessory.file.model.Constant;
import com.heytap.health.watch.watchface.business.flexible.engine.compress.CompressType;
import com.heytap.health.watchface.utils.RsWfPacker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/tk1;", "Lcom/oplus/aiunit/vision/b6;", "<init>", "()V", "Lcom/heytap/health/watch/watchface/business/flexible/engine/compress/CompressType;", "b", "()Lcom/heytap/health/watch/watchface/business/flexible/engine/compress/CompressType;", "", Constant.SOURCE_PATH, "sinkPath", "", "c", "(Ljava/lang/String;Ljava/lang/String;)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class tk1 extends b6 {
    @Override // com.oplus.aiunit.vision.b6
    @NotNull
    public CompressType b() {
        return CompressType.BIN;
    }

    @Override // com.oplus.aiunit.vision.b6
    public int c(@NotNull String sourcePath, @NotNull String sinkPath) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(sinkPath, "sinkPath");
        return RsWfPacker.b().a(sourcePath, sinkPath);
    }
}
