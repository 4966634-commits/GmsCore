package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.model.ShareCodeStatus;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/ybi;", "", "<init>", "()V", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "dto", "", "now", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "c", "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;J)Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "", "wfType", "shareStatus", "createTimemillis", "updateTimemillis", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Integer;ILjava/lang/Long;Ljava/lang/Long;J)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareCodeLocalStatusResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCodeLocalStatusResolver.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeLocalStatusResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
/* loaded from: classes2.dex */
public final class ybi {

    @NotNull
    public static final ybi a = new ybi();

    public static /* synthetic */ boolean b(ybi ybiVar, Integer num, int i, Long l, Long l2, long j, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            j = System.currentTimeMillis();
        }
        return ybiVar.a(num, i, l, l2, j);
    }

    public static /* synthetic */ ShareCodeStatus d(ybi ybiVar, ShareCodeDto shareCodeDto, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return ybiVar.c(shareCodeDto, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0041 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(@Nullable Integer wfType, int shareStatus, @Nullable Long createTimemillis, @Nullable Long updateTimemillis, long now) {
        long jLongValue;
        if (shareStatus != 5) {
            return false;
        }
        if (wfType != null && wfType.intValue() != 10) {
            return false;
        }
        Long l = null;
        if (createTimemillis == null) {
            if (updateTimemillis != null) {
                if (updateTimemillis.longValue() <= 0) {
                    updateTimemillis = null;
                }
                l = updateTimemillis;
            }
            if (l != null) {
                jLongValue = l.longValue();
                if (now - jLongValue < 3600000) {
                    return true;
                }
            }
        } else {
            if (createTimemillis.longValue() <= 0) {
                createTimemillis = null;
            }
            if (createTimemillis != null) {
                jLongValue = createTimemillis.longValue();
            }
            if (now - jLongValue < 3600000) {
            }
        }
        return false;
    }

    @NotNull
    public final ShareCodeStatus c(@NotNull ShareCodeDto dto, long now) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        ShareCodeStatus shareCodeStatusD = zbi.d(dto.getShareStatus(), dto.getExpireTimeMillis());
        Integer wfType = dto.getWfType();
        return (wfType != null && wfType.intValue() == 10 && dto.getShareStatus() == 0 && !zai.a(dto.getShareCode())) ? ShareCodeStatus.PENDING_REVIEW : a(dto.getWfType(), dto.getShareStatus(), dto.getCreateTimemillis(), dto.getUpdateTimemillis(), now) ? ShareCodeStatus.UPLOAD_FAILED : shareCodeStatusD;
    }
}
