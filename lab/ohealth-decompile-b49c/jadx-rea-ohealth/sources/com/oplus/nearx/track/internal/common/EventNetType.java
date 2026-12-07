package com.oplus.nearx.track.internal.common;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/nearx/track/internal/common/EventNetType;", "", "", DBPhysicalMentalAchievement.LEVEL, "<init>", "(Ljava/lang/String;II)V", "value", "()I", "I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "NET_TYPE_ALL_NET", "NET_TYPE_WIFI", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public enum EventNetType {
    NET_TYPE_ALL_NET(1),
    NET_TYPE_WIFI(2);

    private final int level;

    EventNetType(int i) {
        this.level = i;
    }

    /* renamed from: value, reason: from getter */
    public final int getLevel() {
        return this.level;
    }
}
