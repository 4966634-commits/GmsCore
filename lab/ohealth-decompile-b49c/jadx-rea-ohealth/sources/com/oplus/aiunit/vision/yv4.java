package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.DataCellValueKind;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/yv4;", "", "<init>", "()V", "", ResourcesUtil.ResourceType.RAW, "Lcom/heytap/sports/cast/data/DataCellValueKind;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Integer;)Lcom/heytap/sports/cast/data/DataCellValueKind;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class yv4 {

    @NotNull
    public static final yv4 a = new yv4();

    @NotNull
    public final DataCellValueKind a(@Nullable Integer raw) {
        return (raw == null || raw.intValue() == 0) ? DataCellValueKind.PENDING : raw.intValue() == Integer.MIN_VALUE ? DataCellValueKind.UNSUPPORTED : DataCellValueKind.VALID;
    }
}
