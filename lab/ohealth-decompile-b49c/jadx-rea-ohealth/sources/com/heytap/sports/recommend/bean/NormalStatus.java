package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/recommend/bean/NormalStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "LEVEL_NONE", "LEVEL_NORMAL", "LEVEL_ABNORMAL", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class NormalStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NormalStatus[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final NormalStatus LEVEL_NONE = new NormalStatus("LEVEL_NONE", 0);
    public static final NormalStatus LEVEL_NORMAL = new NormalStatus("LEVEL_NORMAL", 1);
    public static final NormalStatus LEVEL_ABNORMAL = new NormalStatus("LEVEL_ABNORMAL", 2);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/recommend/bean/NormalStatus$a;", "", "<init>", "()V", "Lcom/heytap/sports/recommend/bean/NormalStatus;", "status", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/recommend/bean/NormalStatus;)Ljava/lang/Integer;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.recommend.bean.NormalStatus$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final Integer a(@NotNull NormalStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (status == NormalStatus.LEVEL_NONE) {
                return null;
            }
            return Integer.valueOf(status.ordinal());
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ NormalStatus[] $values() {
        return new NormalStatus[]{LEVEL_NONE, LEVEL_NORMAL, LEVEL_ABNORMAL};
    }

    static {
        NormalStatus[] normalStatusArr$values = $values();
        $VALUES = normalStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(normalStatusArr$values);
        INSTANCE = new Companion(null);
    }

    private NormalStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<NormalStatus> getEntries() {
        return $ENTRIES;
    }

    public static NormalStatus valueOf(String str) {
        return (NormalStatus) Enum.valueOf(NormalStatus.class, str);
    }

    public static NormalStatus[] values() {
        return (NormalStatus[]) $VALUES.clone();
    }
}
