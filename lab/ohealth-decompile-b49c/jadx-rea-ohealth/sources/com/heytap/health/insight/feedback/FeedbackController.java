package com.heytap.health.insight.feedback;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.insight.signs.InsightRepository;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.sba;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/insight/feedback/FeedbackController;", "", "<init>", "()V", "", "code", "", "b", "(Ljava/lang/String;)Z", "result", "", "c", "(Ljava/lang/String;Z)V", "key", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/heytap/health/insight/feedback/FeedbackController$FeedbackStruct;", "feedbackStruct", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/insight/feedback/FeedbackController$FeedbackStruct;)Z", "FeedbackStruct", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FeedbackController {

    @StabilityInferred(parameters = 0)
    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/insight/feedback/FeedbackController$FeedbackStruct;", "", "code", "", "lastShowTime", "", "hasShownTimes", "", "<init>", "(Ljava/lang/String;JI)V", "getCode", "()Ljava/lang/String;", "getLastShowTime", "()J", "setLastShowTime", "(J)V", "getHasShownTimes", "()I", "setHasShownTimes", "(I)V", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FeedbackStruct {
        public static final int $stable = 8;

        @NotNull
        private final String code;
        private int hasShownTimes;
        private long lastShowTime;

        public FeedbackStruct(@NotNull String code, long j, int i) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.lastShowTime = j;
            this.hasShownTimes = i;
        }

        public static /* synthetic */ FeedbackStruct copy$default(FeedbackStruct feedbackStruct, String str, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = feedbackStruct.code;
            }
            if ((i2 & 2) != 0) {
                j = feedbackStruct.lastShowTime;
            }
            if ((i2 & 4) != 0) {
                i = feedbackStruct.hasShownTimes;
            }
            return feedbackStruct.copy(str, j, i);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* renamed from: component2, reason: from getter */
        public final long getLastShowTime() {
            return this.lastShowTime;
        }

        /* renamed from: component3, reason: from getter */
        public final int getHasShownTimes() {
            return this.hasShownTimes;
        }

        @NotNull
        public final FeedbackStruct copy(@NotNull String code, long lastShowTime, int hasShownTimes) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new FeedbackStruct(code, lastShowTime, hasShownTimes);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeedbackStruct)) {
                return false;
            }
            FeedbackStruct feedbackStruct = (FeedbackStruct) other;
            return Intrinsics.areEqual(this.code, feedbackStruct.code) && this.lastShowTime == feedbackStruct.lastShowTime && this.hasShownTimes == feedbackStruct.hasShownTimes;
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        public final int getHasShownTimes() {
            return this.hasShownTimes;
        }

        public final long getLastShowTime() {
            return this.lastShowTime;
        }

        public int hashCode() {
            return (((this.code.hashCode() * 31) + Long.hashCode(this.lastShowTime)) * 31) + Integer.hashCode(this.hasShownTimes);
        }

        public final void setHasShownTimes(int i) {
            this.hasShownTimes = i;
        }

        public final void setLastShowTime(long j) {
            this.lastShowTime = j;
        }

        @NotNull
        public String toString() {
            return "FeedbackStruct(code=" + this.code + ", lastShowTime=" + this.lastShowTime + ", hasShownTimes=" + this.hasShownTimes + ")";
        }
    }

    public final boolean a(FeedbackStruct feedbackStruct) {
        return feedbackStruct.getHasShownTimes() <= 3 && !Intrinsics.areEqual(z45.t(feedbackStruct.getLastShowTime()), LocalDate.now());
    }

    public final boolean b(@NotNull String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        f2b.o("InsightFeedbackController", "needShowFeedbackLayout " + code);
        String strU = hnh.l().u("user_ssoid", iln.a);
        String strB = sba.B();
        Intrinsics.checkNotNull(strB);
        if (strB.length() == 0) {
            f2b.o("InsightFeedbackController", "needShowFeedbackLayout , sp content is null, return true");
            return true;
        }
        try {
            FeedbackStruct feedbackStruct = (FeedbackStruct) GsonUtil.d(strB, String.class, FeedbackStruct.class).get(code + strU);
            if (feedbackStruct != null) {
                boolean zA = a(feedbackStruct);
                f2b.o("InsightFeedbackController", "needShowFeedbackLayout checkIfNeedShow " + feedbackStruct);
                return zA;
            }
            f2b.o("InsightFeedbackController", "needShowFeedbackLayout has no this key:" + code + ", return true");
            return true;
        } catch (Exception e) {
            f2b.g("InsightFeedbackController", "needShowFeedbackLayout error:" + strB + Consistents.SPLIT_DOS + e.getMessage() + ",clear");
            sba.v0("");
            return true;
        }
    }

    public final void c(@NotNull String code, boolean result) {
        Intrinsics.checkNotNullParameter(code, "code");
        f2b.o("InsightFeedbackController", "saveDisplayFeedback " + code + Consistents.SPLIT_DOS + result);
        new InsightRepository().u(code, result);
        String str = code + hnh.l().u("user_ssoid", iln.a);
        try {
            HashMap mapD = GsonUtil.d(sba.B(), String.class, FeedbackStruct.class);
            FeedbackStruct feedbackStruct = (FeedbackStruct) mapD.get(str);
            if (feedbackStruct != null) {
                feedbackStruct.setLastShowTime(System.currentTimeMillis());
                feedbackStruct.setHasShownTimes(feedbackStruct.getHasShownTimes() + 1);
                f2b.o("InsightFeedbackController", "saveDisplayFeedback update " + code + Consistents.SPLIT_DOS + feedbackStruct.getHasShownTimes() + " " + z45.t(feedbackStruct.getLastShowTime()));
            } else {
                f2b.o("InsightFeedbackController", "saveDisplayFeedback add " + code + Consistents.SPLIT_DOS + z45.t(System.currentTimeMillis()));
                Intrinsics.checkNotNull(mapD);
                mapD.put(str, new FeedbackStruct(code, System.currentTimeMillis(), 1));
            }
            sba.v0(new Gson().toJson(mapD));
        } catch (Exception unused) {
            f2b.g("InsightFeedbackController", "saveDisplayFeedback content is null,save new:" + System.currentTimeMillis());
            d(str, code);
        }
    }

    public final void d(String key, String code) {
        f2b.o("InsightFeedbackController", "saveFirstTimeFeedBack " + code);
        FeedbackStruct feedbackStruct = new FeedbackStruct(code, System.currentTimeMillis(), 1);
        HashMap map = new HashMap();
        map.put(key, feedbackStruct);
        sba.v0(new Gson().toJson(map));
    }
}
