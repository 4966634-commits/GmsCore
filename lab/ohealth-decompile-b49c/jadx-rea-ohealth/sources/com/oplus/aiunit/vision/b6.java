package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import com.heytap.health.watch.watchface.business.flexible.engine.compress.CompressType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/b6;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ezg;", "res", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ezg;)Ljava/lang/String;", "Lcom/heytap/health/watch/watchface/business/flexible/engine/compress/CompressType;", "b", "()Lcom/heytap/health/watch/watchface/business/flexible/engine/compress/CompressType;", Constant.SOURCE_PATH, "sinkPath", "", "c", "(Ljava/lang/String;Ljava/lang/String;)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class b6 {
    @NotNull
    public String a(@NotNull ezg res) {
        Intrinsics.checkNotNullParameter(res, "res");
        String strG = res.g(b().getSuffixName());
        hnp.d("AbsCompress", "doPack result " + c(res.getBasePkgDir(), strG) + " outPkgPath " + strG);
        return strG;
    }

    @NotNull
    public abstract CompressType b();

    public abstract int c(@NotNull String sourcePath, @NotNull String sinkPath);
}
