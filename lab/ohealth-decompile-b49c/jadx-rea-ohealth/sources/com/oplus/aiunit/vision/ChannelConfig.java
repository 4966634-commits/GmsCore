package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/g43;", "", "", "channelId", "channelName", "", "", "notifyIds", "<init>", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Integer;)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "[Ljava/lang/Integer;", "()[Ljava/lang/Integer;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.g43, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ChannelConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String channelId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String channelName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Integer[] notifyIds;

    public ChannelConfig(@NotNull String channelId, @NotNull String channelName, @NotNull Integer[] notifyIds) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(notifyIds, "notifyIds");
        this.channelId = channelId;
        this.channelName = channelName;
        this.notifyIds = notifyIds;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getChannelName() {
        return this.channelName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Integer[] getNotifyIds() {
        return this.notifyIds;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(ChannelConfig.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.base.notification.ChannelConfig");
        ChannelConfig channelConfig = (ChannelConfig) other;
        return Intrinsics.areEqual(this.channelId, channelConfig.channelId) && Intrinsics.areEqual(this.channelName, channelConfig.channelName) && Arrays.equals(this.notifyIds, channelConfig.notifyIds);
    }

    public int hashCode() {
        return (((this.channelId.hashCode() * 31) + this.channelName.hashCode()) * 31) + Arrays.hashCode(this.notifyIds);
    }

    @NotNull
    public String toString() {
        return "ChannelConfig(channelId=" + this.channelId + ", channelName=" + this.channelName + ", notifyIds=" + Arrays.toString(this.notifyIds) + ")";
    }
}
