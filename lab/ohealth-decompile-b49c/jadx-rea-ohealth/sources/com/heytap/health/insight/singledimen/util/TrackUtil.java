package com.heytap.health.insight.singledimen.util;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.Consumption;
import com.heytap.health.health.insight.Sleep;
import com.heytap.health.health.insight.Snore;
import com.heytap.health.health.insight.Step;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.z2b;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/insight/singledimen/util/TrackUtil;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/z2b;", "logicType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/z2b;)Ljava/lang/String;", "", "b", "(Lcom/oplus/aiunit/vision/z2b;)V", "Lcom/heytap/health/insight/singledimen/util/TrackUtil$NotifySource;", "source", "notifyCode", "d", "(Lcom/heytap/health/insight/singledimen/util/TrackUtil$NotifySource;Ljava/lang/String;)V", "c", "", "I", "getInsightCardPos", "()I", "e", "(I)V", "insightCardPos", "NotifySource", "NotifyCondition", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TrackUtil {

    /* renamed from: b, reason: from kotlin metadata */
    public static int insightCardPos;

    @NotNull
    public static final TrackUtil a = new TrackUtil();
    public static final int c = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/insight/singledimen/util/TrackUtil$NotifyCondition;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "MATCH_CONDITION", "REAL_SEND", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotifyCondition {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ NotifyCondition[] $VALUES;
        public static final NotifyCondition MATCH_CONDITION = new NotifyCondition("MATCH_CONDITION", 0, 0);
        public static final NotifyCondition REAL_SEND = new NotifyCondition("REAL_SEND", 1, 1);
        private final int id;

        private static final /* synthetic */ NotifyCondition[] $values() {
            return new NotifyCondition[]{MATCH_CONDITION, REAL_SEND};
        }

        static {
            NotifyCondition[] notifyConditionArr$values = $values();
            $VALUES = notifyConditionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(notifyConditionArr$values);
        }

        private NotifyCondition(String str, int i, int i2) {
            this.id = i2;
        }

        @NotNull
        public static EnumEntries<NotifyCondition> getEntries() {
            return $ENTRIES;
        }

        public static NotifyCondition valueOf(String str) {
            return (NotifyCondition) Enum.valueOf(NotifyCondition.class, str);
        }

        public static NotifyCondition[] values() {
            return (NotifyCondition[]) $VALUES.clone();
        }

        public final int getId() {
            return this.id;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/insight/singledimen/util/TrackUtil$NotifySource;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "NET", "LOCAL", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotifySource {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ NotifySource[] $VALUES;
        private final int id;
        public static final NotifySource NET = new NotifySource("NET", 0, 0);
        public static final NotifySource LOCAL = new NotifySource("LOCAL", 1, 1);

        private static final /* synthetic */ NotifySource[] $values() {
            return new NotifySource[]{NET, LOCAL};
        }

        static {
            NotifySource[] notifySourceArr$values = $values();
            $VALUES = notifySourceArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(notifySourceArr$values);
        }

        private NotifySource(String str, int i, int i2) {
            this.id = i2;
        }

        @NotNull
        public static EnumEntries<NotifySource> getEntries() {
            return $ENTRIES;
        }

        public static NotifySource valueOf(String str) {
            return (NotifySource) Enum.valueOf(NotifySource.class, str);
        }

        public static NotifySource[] values() {
            return (NotifySource[]) $VALUES.clone();
        }

        public final int getId() {
            return this.id;
        }
    }

    @NotNull
    public final String a(@Nullable z2b logicType) {
        return logicType == null ? "" : (logicType == Step.STEP_TRENT_MONTH || logicType == Step.STEP_TRENT_WEEK) ? "步数趋势" : (logicType == Step.STEP_REACH_GOAL_WEEK || logicType == Step.STEP_REACH_GOAL_MONTH) ? "步数达标" : (logicType == Step.STEP_DISTANCE_MONTH || logicType == Step.STEP_DISTANCE_WEEK) ? "活动距离" : (logicType == Consumption.CALORIE_TRENT_MONTH || logicType == Consumption.CALORIE_TRENT_WEEK) ? "消耗趋势" : (logicType == Consumption.CALORIE_REACH_GOAL_MONTH || logicType == Consumption.CALORIE_REACH_GOAL_WEEK) ? "消耗达标" : logicType == Sleep.SLEEP_DURATION_WEEK ? "睡眠时长" : logicType == Sleep.SLEEP_SCORE_WEEK ? "睡眠评分" : logicType == Sleep.SLEEP_PATTERN_WEEK ? "睡眠规律" : logicType == Snore.SNORE_RISK_WEEK ? "鼾症风险" : logicType == Snore.SNORE_DECIBEL_WEEK ? "鼾声分贝" : logicType == Snore.SNORE_DURATION_WEEK ? "鼾声时长" : logicType == Snore.SNORE_TIMES_WEEK ? "鼾声个数" : "";
    }

    public final void b(@NotNull z2b logicType) {
        Intrinsics.checkNotNullParameter(logicType, "logicType");
        pqc.a().a("moduleid", Integer.valueOf(insightCardPos)).a("element", a(logicType)).a("home_card_name", "健康智眼").b();
    }

    public final void c(@NotNull NotifySource source, @NotNull String notifyCode) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(notifyCode, "notifyCode");
    }

    public final void d(@NotNull NotifySource source, @NotNull String notifyCode) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(notifyCode, "notifyCode");
    }

    public final void e(int i) {
        insightCardPos = i;
    }
}
