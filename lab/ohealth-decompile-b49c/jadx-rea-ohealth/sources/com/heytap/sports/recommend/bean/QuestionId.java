package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/recommend/bean/QuestionId;", "", "<init>", "(Ljava/lang/String;I)V", "Q_NULL", "FAVO_SPORTS", "MOTION_DISTANCE", "MOTION_DURATION", "MOTION_STATUS", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class QuestionId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QuestionId[] $VALUES;
    public static final QuestionId Q_NULL = new QuestionId("Q_NULL", 0);
    public static final QuestionId FAVO_SPORTS = new QuestionId("FAVO_SPORTS", 1);
    public static final QuestionId MOTION_DISTANCE = new QuestionId("MOTION_DISTANCE", 2);
    public static final QuestionId MOTION_DURATION = new QuestionId("MOTION_DURATION", 3);
    public static final QuestionId MOTION_STATUS = new QuestionId("MOTION_STATUS", 4);

    private static final /* synthetic */ QuestionId[] $values() {
        return new QuestionId[]{Q_NULL, FAVO_SPORTS, MOTION_DISTANCE, MOTION_DURATION, MOTION_STATUS};
    }

    static {
        QuestionId[] questionIdArr$values = $values();
        $VALUES = questionIdArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(questionIdArr$values);
    }

    private QuestionId(String str, int i) {
    }

    @NotNull
    public static EnumEntries<QuestionId> getEntries() {
        return $ENTRIES;
    }

    public static QuestionId valueOf(String str) {
        return (QuestionId) Enum.valueOf(QuestionId.class, str);
    }

    public static QuestionId[] values() {
        return (QuestionId[]) $VALUES.clone();
    }
}
