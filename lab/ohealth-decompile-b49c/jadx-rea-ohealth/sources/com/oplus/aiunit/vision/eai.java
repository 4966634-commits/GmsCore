package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.model.ShareCodeStatus;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/eai;", "", "<init>", "()V", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "dto", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "status", "", "b", "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class eai {

    @NotNull
    public static final eai a = new eai();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShareCodeStatus.values().length];
            try {
                iArr[ShareCodeStatus.PENDING_REVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShareCodeStatus.SHARING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean a(@NotNull ShareCodeDto dto, @NotNull ShareCodeStatus status) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(status, "status");
        int i = a.$EnumSwitchMapping$0[status.ordinal()];
        if (i == 1) {
            return dto.getShareId() > 0;
        }
        if (i != 2) {
            return false;
        }
        return zai.a(dto.getShareCode());
    }

    public final boolean b(@NotNull ShareCodeDto dto, @NotNull ShareCodeStatus status) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(status, "status");
        return status == ShareCodeStatus.SHARING;
    }

    public final boolean c(@NotNull ShareCodeDto dto, @NotNull ShareCodeStatus status) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(status, "status");
        return status == ShareCodeStatus.EXPIRED;
    }

    public final boolean d(@NotNull ShareCodeDto dto, @NotNull ShareCodeStatus status) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(status, "status");
        return status == ShareCodeStatus.PAUSED;
    }
}
