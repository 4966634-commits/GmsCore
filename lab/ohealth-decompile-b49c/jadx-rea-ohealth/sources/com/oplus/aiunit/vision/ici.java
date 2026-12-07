package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.network.bean.share.ShareStatusResp;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/ici;", "", "<init>", "()V", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "dto", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;", "status", "b", "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;)Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareDetailMerger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareDetailMerger.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareDetailMerger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
/* loaded from: classes2.dex */
public final class ici {

    @NotNull
    public static final ici a = new ici();

    public final boolean a(@NotNull ShareCodeDto dto) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        return dto.getShareStatus() == 0 && zai.a(dto.getShareCode()) && !zbi.b(dto.getExpireTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ae  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ShareCodeDto b(@NotNull ShareCodeDto dto, @NotNull ShareStatusResp status) {
        String str;
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(status, "status");
        String expireTime = status.getExpireTime();
        String str2 = null;
        Long lA = expireTime != null ? xci.a.a(expireTime) : null;
        int shareStatus = status.getShareStatus();
        String shareCode = status.getShareCode();
        if (shareCode == null) {
            shareCode = dto.getShareCode();
        }
        String expireTime2 = status.getExpireTime();
        if (expireTime2 == null) {
            expireTime2 = dto.getExpireTime();
        }
        String str3 = expireTime2;
        if (lA == null) {
            lA = dto.getExpireTimemillis();
        }
        Long l = lA;
        Long updateTimemillis = status.getUpdateTimemillis();
        if (updateTimemillis == null) {
            updateTimemillis = dto.getUpdateTimemillis();
        }
        Long l2 = updateTimemillis;
        String unavailableReason = status.getUnavailableReason();
        if (unavailableReason == null) {
            unavailableReason = dto.getShareStatusText();
        }
        String str4 = unavailableReason;
        String coverUrl = status.getCoverUrl();
        if (coverUrl == null) {
            coverUrl = dto.getCoverUrl();
        }
        String str5 = coverUrl;
        String resourceUrl = status.getResourceUrl();
        if (resourceUrl == null) {
            resourceUrl = dto.getResourceUrl();
        }
        String str6 = resourceUrl;
        Integer wfType = status.getWfType();
        if (wfType == null) {
            wfType = dto.getWfType();
        }
        Integer num = wfType;
        String dialName = status.getDialName();
        if (dialName == null) {
            dialName = dto.getDialName();
        } else {
            if (StringsKt.isBlank(dialName)) {
                dialName = null;
            }
            if (dialName == null) {
            }
        }
        String str7 = dialName;
        String userName = status.getUserName();
        if (userName == null) {
            userName = dto.getUserName();
        }
        String str8 = userName;
        String deviceName = status.getDeviceName();
        if (deviceName == null) {
            String deviceSeriesName = status.getDeviceSeriesName();
            if (deviceSeriesName != null && !StringsKt.isBlank(deviceSeriesName)) {
                str2 = deviceSeriesName;
            }
            if (str2 == null) {
                deviceName = dto.getDeviceName();
                str = deviceName;
            } else {
                str = str2;
            }
        } else {
            if (StringsKt.isBlank(deviceName)) {
                deviceName = null;
            }
            if (deviceName != null) {
                str = deviceName;
            }
        }
        return ShareCodeDto.copy$default(dto, 0L, shareCode, shareStatus, str4, str3, l, l2, 0, str5, str6, null, null, null, num, str7, str8, str, null, null, 400513, null);
    }
}
