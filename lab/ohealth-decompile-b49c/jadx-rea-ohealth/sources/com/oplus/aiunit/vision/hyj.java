package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.utils.XmlReader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/hyj;", "", "", XmlReader.VALUE_ENABLE, "", "Lcom/oplus/aiunit/vision/bwk;", "types", "<init>", "(ZLjava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "Ljava/util/List;", "()Ljava/util/List;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class hyj {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean enable;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<bwk> types;

    public hyj(boolean z, @NotNull List<bwk> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        this.enable = z;
        this.types = types;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final List<bwk> b() {
        return this.types;
    }
}
