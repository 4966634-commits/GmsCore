package com.heytap.sports.recommend.service;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "", "", "wireValue", "<init>", "(Ljava/lang/String;II)V", "I", "getWireValue", "()I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "AVAILABLE", "DISABLED", "UNKNOWN", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AiCoachRegionState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AiCoachRegionState[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final int wireValue;
    public static final AiCoachRegionState AVAILABLE = new AiCoachRegionState("AVAILABLE", 0, 1);
    public static final AiCoachRegionState DISABLED = new AiCoachRegionState("DISABLED", 1, 2);
    public static final AiCoachRegionState UNKNOWN = new AiCoachRegionState("UNKNOWN", 2, 0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/recommend/service/AiCoachRegionState$a;", "", "<init>", "()V", "", "value", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAiCoachRegionGuard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCoachRegionGuard.kt\ncom/heytap/sports/recommend/service/AiCoachRegionState$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n295#2,2:50\n*S KotlinDebug\n*F\n+ 1 AiCoachRegionGuard.kt\ncom/heytap/sports/recommend/service/AiCoachRegionState$Companion\n*L\n16#1:50,2\n*E\n"})
    /* renamed from: com.heytap.sports.recommend.service.AiCoachRegionState$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AiCoachRegionState a(int value) {
            AiCoachRegionState next;
            Iterator<AiCoachRegionState> it = AiCoachRegionState.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getWireValue() == value) {
                    break;
                }
            }
            AiCoachRegionState aiCoachRegionState = next;
            return aiCoachRegionState == null ? AiCoachRegionState.UNKNOWN : aiCoachRegionState;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ AiCoachRegionState[] $values() {
        return new AiCoachRegionState[]{AVAILABLE, DISABLED, UNKNOWN};
    }

    static {
        AiCoachRegionState[] aiCoachRegionStateArr$values = $values();
        $VALUES = aiCoachRegionStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(aiCoachRegionStateArr$values);
        INSTANCE = new Companion(null);
    }

    private AiCoachRegionState(String str, int i, int i2) {
        this.wireValue = i2;
    }

    @NotNull
    public static EnumEntries<AiCoachRegionState> getEntries() {
        return $ENTRIES;
    }

    public static AiCoachRegionState valueOf(String str) {
        return (AiCoachRegionState) Enum.valueOf(AiCoachRegionState.class, str);
    }

    public static AiCoachRegionState[] values() {
        return (AiCoachRegionState[]) $VALUES.clone();
    }

    public final int getWireValue() {
        return this.wireValue;
    }
}
