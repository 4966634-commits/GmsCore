package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.record.list.bean.SportModeValueType;
import com.heytap.sports.record.list.helper.DataHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0011\u0016\r\u0014B7\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\r\u0010\u0019\u0082\u0001\u0004\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/fek;", "", "Lcom/heytap/sports/record/list/bean/SportModeValueType;", "valueType", "", "titleId", "", "valueString", "unitString", "", "duration", "<init>", "(Lcom/heytap/sports/record/list/bean/SportModeValueType;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/record/list/bean/SportModeValueType;", "e", "()Lcom/heytap/sports/record/list/bean/SportModeValueType;", "b", "I", "()I", "c", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Ljava/lang/Long;", "()Ljava/lang/Long;", "Lcom/oplus/aiunit/vision/fek$a;", "Lcom/oplus/aiunit/vision/fek$b;", "Lcom/oplus/aiunit/vision/fek$c;", "Lcom/oplus/aiunit/vision/fek$d;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public abstract class fek {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SportModeValueType valueType;

    /* renamed from: b, reason: from kotlin metadata */
    public final int titleId;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String valueString;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String unitString;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final Long duration;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/fek$a;", "Lcom/oplus/aiunit/vision/fek;", "", "distance", "<init>", "(J)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends fek {
        public a(long j) {
            super(SportModeValueType.DistanceKm, com.heytap.sports.R$string.sports_stat_dis_title, DataHelper.n(fwk.b(j)), cwk.INSTANCE.c(), null, null);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/fek$b;", "Lcom/oplus/aiunit/vision/fek;", "", "duration", "<init>", "(J)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends fek {
        public b(long j) {
            super(SportModeValueType.Duration, com.heytap.sports.R$string.fit_his_static_total_duration, null, null, Long.valueOf(j), null);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/fek$c;", "Lcom/oplus/aiunit/vision/fek;", "", "distance", "<init>", "(J)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends fek {
        public c(long j) {
            super(SportModeValueType.RunAmount, com.heytap.sports.R$string.sport_records_stat_total_runs_card_title_all, DataHelper.n(fwk.b(j)), cwk.INSTANCE.c(), null, null);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/fek$d;", "Lcom/oplus/aiunit/vision/fek;", "", "distance", "<init>", "(J)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends fek {
        /* JADX WARN: Illegal instructions before constructor call */
        public d(long j) {
            int i = (int) j;
            super(SportModeValueType.SwimDistanceM, com.heytap.sports.R$string.sports_stat_dis_title, c3d.h(fwk.j(i)), cwk.INSTANCE.e(i), null, null);
        }
    }

    public /* synthetic */ fek(SportModeValueType sportModeValueType, int i, String str, String str2, Long l, DefaultConstructorMarker defaultConstructorMarker) {
        this(sportModeValueType, i, str, str2, l);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Long getDuration() {
        return this.duration;
    }

    /* renamed from: b, reason: from getter */
    public final int getTitleId() {
        return this.titleId;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getUnitString() {
        return this.unitString;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getValueString() {
        return this.valueString;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SportModeValueType getValueType() {
        return this.valueType;
    }

    public fek(SportModeValueType sportModeValueType, int i, String str, String str2, Long l) {
        this.valueType = sportModeValueType;
        this.titleId = i;
        this.valueString = str;
        this.unitString = str2;
        this.duration = l;
    }
}
