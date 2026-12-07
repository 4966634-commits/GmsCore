package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.model.ShareCodeStatus;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/zbi;", "", "<init>", "()V", "", "status", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "", "expireTimeMillis", "d", "(ILjava/lang/Long;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "", "b", "(Ljava/lang/Long;)Z", "c", "(I)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class zbi {

    @NotNull
    public static final zbi a = new zbi();

    @JvmStatic
    @NotNull
    public static final ShareCodeStatus a(int status) {
        if (status == 0) {
            return ShareCodeStatus.SHARING;
        }
        if (status == 1) {
            return ShareCodeStatus.PAUSED;
        }
        if (status == 2) {
            return ShareCodeStatus.OFFLINE;
        }
        if (status != 3) {
            if (status == 4) {
                return ShareCodeStatus.AUDIT_REJECTED;
            }
            if (status != 5) {
                return ShareCodeStatus.PENDING_REVIEW;
            }
        }
        return ShareCodeStatus.PENDING_REVIEW;
    }

    @JvmStatic
    public static final boolean b(@Nullable Long expireTimeMillis) {
        return expireTimeMillis != null && expireTimeMillis.longValue() > 0 && System.currentTimeMillis() >= expireTimeMillis.longValue();
    }

    @JvmStatic
    public static final boolean c(int status) {
        return status == 3 || status == 5;
    }

    @JvmStatic
    @NotNull
    public static final ShareCodeStatus d(int status, @Nullable Long expireTimeMillis) {
        ShareCodeStatus shareCodeStatusA = a(status);
        return ((shareCodeStatusA == ShareCodeStatus.SHARING || shareCodeStatusA == ShareCodeStatus.PAUSED) && b(expireTimeMillis)) ? ShareCodeStatus.EXPIRED : shareCodeStatusA;
    }
}
