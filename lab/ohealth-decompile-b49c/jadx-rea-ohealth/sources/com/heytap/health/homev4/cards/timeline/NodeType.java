package com.heytap.health.homev4.cards.timeline;

import androidx.annotation.Keep;
import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/NodeType;", "", "<init>", "(Ljava/lang/String;I)V", "CONTINUOUS_STEP", "STEP", "CONSUMPTION", "WORKOUT", "MOVE_ABOUT", HeytapHealthParams.DAILY_ACTIVITY, HeytapHealthParams.SPORT, HeytapHealthParams.SLEEP, HeytapHealthParams.HEART_RATE, "BLOOD_OXYGEN", HeytapHealthParams.ECG, "BLOOD_GLUCOSE", "STRESS", "RELAX", "CHECKUP", "MEDAL", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class NodeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NodeType[] $VALUES;
    public static final NodeType CONTINUOUS_STEP = new NodeType("CONTINUOUS_STEP", 0);
    public static final NodeType STEP = new NodeType("STEP", 1);
    public static final NodeType CONSUMPTION = new NodeType("CONSUMPTION", 2);
    public static final NodeType WORKOUT = new NodeType("WORKOUT", 3);
    public static final NodeType MOVE_ABOUT = new NodeType("MOVE_ABOUT", 4);
    public static final NodeType DAILY_ACTIVITY = new NodeType(HeytapHealthParams.DAILY_ACTIVITY, 5);
    public static final NodeType SPORT = new NodeType(HeytapHealthParams.SPORT, 6);
    public static final NodeType SLEEP = new NodeType(HeytapHealthParams.SLEEP, 7);
    public static final NodeType HEART_RATE = new NodeType(HeytapHealthParams.HEART_RATE, 8);
    public static final NodeType BLOOD_OXYGEN = new NodeType("BLOOD_OXYGEN", 9);
    public static final NodeType ECG = new NodeType(HeytapHealthParams.ECG, 10);
    public static final NodeType BLOOD_GLUCOSE = new NodeType("BLOOD_GLUCOSE", 11);
    public static final NodeType STRESS = new NodeType("STRESS", 12);
    public static final NodeType RELAX = new NodeType("RELAX", 13);
    public static final NodeType CHECKUP = new NodeType("CHECKUP", 14);
    public static final NodeType MEDAL = new NodeType("MEDAL", 15);

    private static final /* synthetic */ NodeType[] $values() {
        return new NodeType[]{CONTINUOUS_STEP, STEP, CONSUMPTION, WORKOUT, MOVE_ABOUT, DAILY_ACTIVITY, SPORT, SLEEP, HEART_RATE, BLOOD_OXYGEN, ECG, BLOOD_GLUCOSE, STRESS, RELAX, CHECKUP, MEDAL};
    }

    static {
        NodeType[] nodeTypeArr$values = $values();
        $VALUES = nodeTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(nodeTypeArr$values);
    }

    private NodeType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<NodeType> getEntries() {
        return $ENTRIES;
    }

    public static NodeType valueOf(String str) {
        return (NodeType) Enum.valueOf(NodeType.class, str);
    }

    public static NodeType[] values() {
        return (NodeType[]) $VALUES.clone();
    }
}
