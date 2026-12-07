package com.heytap.sports.cast.watch.protocol;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "NONE", "NOT_SATISFY_SAVE_CONDITION", "DISTANCE_TOO_SHORT", "DURATION_TOO_SHORT", "NO_VALID_DATA", "UNKNOWN", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class EndDetailReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EndDetailReason[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final EndDetailReason NONE = new EndDetailReason("NONE", 0);
    public static final EndDetailReason NOT_SATISFY_SAVE_CONDITION = new EndDetailReason("NOT_SATISFY_SAVE_CONDITION", 1);
    public static final EndDetailReason DISTANCE_TOO_SHORT = new EndDetailReason("DISTANCE_TOO_SHORT", 2);
    public static final EndDetailReason DURATION_TOO_SHORT = new EndDetailReason("DURATION_TOO_SHORT", 3);
    public static final EndDetailReason NO_VALID_DATA = new EndDetailReason("NO_VALID_DATA", 4);
    public static final EndDetailReason UNKNOWN = new EndDetailReason("UNKNOWN", 5);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/EndDetailReason$a;", "", "<init>", "()V", "", ResourcesUtil.ResourceType.RAW, "Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Integer;)Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.EndDetailReason$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EndDetailReason a(@Nullable Integer raw) {
            return (raw != null && raw.intValue() == 0) ? EndDetailReason.NONE : (raw != null && raw.intValue() == 1) ? EndDetailReason.NOT_SATISFY_SAVE_CONDITION : (raw != null && raw.intValue() == 2) ? EndDetailReason.DISTANCE_TOO_SHORT : (raw != null && raw.intValue() == 3) ? EndDetailReason.DURATION_TOO_SHORT : (raw != null && raw.intValue() == 4) ? EndDetailReason.NO_VALID_DATA : EndDetailReason.UNKNOWN;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ EndDetailReason[] $values() {
        return new EndDetailReason[]{NONE, NOT_SATISFY_SAVE_CONDITION, DISTANCE_TOO_SHORT, DURATION_TOO_SHORT, NO_VALID_DATA, UNKNOWN};
    }

    static {
        EndDetailReason[] endDetailReasonArr$values = $values();
        $VALUES = endDetailReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(endDetailReasonArr$values);
        INSTANCE = new Companion(null);
    }

    private EndDetailReason(String str, int i) {
    }

    @NotNull
    public static EnumEntries<EndDetailReason> getEntries() {
        return $ENTRIES;
    }

    public static EndDetailReason valueOf(String str) {
        return (EndDetailReason) Enum.valueOf(EndDetailReason.class, str);
    }

    public static EndDetailReason[] values() {
        return (EndDetailReason[]) $VALUES.clone();
    }
}
