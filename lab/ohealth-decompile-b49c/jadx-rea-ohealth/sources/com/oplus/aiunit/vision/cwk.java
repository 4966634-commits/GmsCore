package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.RunExtra;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/cwk;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class cwk {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/cwk$a;", "", "<init>", "()V", "", "runExtraJson", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Ljava/lang/Double;", "c", "()Ljava/lang/String;", "", "value", CmcdData.STREAMING_FORMAT_HLS, "(I)Ljava/lang/String;", "f", "d", "e", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "g", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.cwk$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String a() {
            if (fwk.K()) {
                String string = jf8.a().getString(com.heytap.sports.R$string.sports_calorie_kj);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = jf8.a().getString(com.heytap.sports.R$string.sports_calorie);
            Intrinsics.checkNotNull(string2);
            return string2;
        }

        @JvmStatic
        @NotNull
        public final String b(int value) throws Resources.NotFoundException {
            if (fwk.K()) {
                String quantityString = jf8.a().getResources().getQuantityString(com.heytap.sports.R$plurals.sports_stat_kj_unit, value);
                Intrinsics.checkNotNull(quantityString);
                return quantityString;
            }
            String string = jf8.a().getString(com.heytap.sports.R$string.sports_stat_cal_unit);
            Intrinsics.checkNotNull(string);
            return string;
        }

        @JvmStatic
        @NotNull
        public final String c() {
            if (fwk.L()) {
                String string = jf8.a().getString(com.heytap.sports.R$string.sports_distance_unit_mile);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = jf8.a().getString(com.heytap.sports.R$string.sports_distance_unit);
            Intrinsics.checkNotNull(string2);
            return string2;
        }

        @JvmStatic
        @NotNull
        public final String d(int value) throws Resources.NotFoundException {
            if (fwk.L()) {
                String quantityString = jf8.a().getResources().getQuantityString(com.heytap.sports.R$plurals.sports_detail_elevation_chart_Y_description_foot, value);
                Intrinsics.checkNotNull(quantityString);
                return quantityString;
            }
            String string = jf8.a().getString(com.heytap.sports.R$string.sports_detail_elevation_chart_Y_description);
            Intrinsics.checkNotNull(string);
            return string;
        }

        @JvmStatic
        @NotNull
        public final String e(int value) throws Resources.NotFoundException {
            if (fwk.L()) {
                String quantityString = jf8.a().getResources().getQuantityString(com.heytap.sports.R$plurals.sports_distance_unit_yard, value);
                Intrinsics.checkNotNull(quantityString);
                return quantityString;
            }
            String string = jf8.a().getString(com.heytap.sports.R$string.sports_detail_elevation_chart_Y_description);
            Intrinsics.checkNotNull(string);
            return string;
        }

        @JvmStatic
        @NotNull
        public final String f() {
            if (fwk.L()) {
                String string = jf8.a().getString(com.heytap.sports.R$string.sports_running_avg_pace_mile_unit);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = jf8.a().getString(com.heytap.sports.R$string.sports_running_avg_pace_unit);
            Intrinsics.checkNotNull(string2);
            return string2;
        }

        @JvmStatic
        @NotNull
        public final String g() {
            if (fwk.K()) {
                String string = jf8.a().getString(com.heytap.sports.R$string.sports_record_swim_pace_yard);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = jf8.a().getString(com.heytap.sports.R$string.sports_record_swim_pace);
            Intrinsics.checkNotNull(string2);
            return string2;
        }

        @JvmStatic
        @NotNull
        public final String h(int value) throws Resources.NotFoundException {
            if (fwk.L()) {
                String quantityString = jf8.a().getResources().getQuantityString(com.heytap.sports.R$plurals.sports_health_record_speed_mile_unit, value);
                Intrinsics.checkNotNull(quantityString);
                return quantityString;
            }
            String string = jf8.a().getString(com.heytap.sports.R$string.sports_health_record_speed_unit);
            Intrinsics.checkNotNull(string);
            return string;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Double i(@Nullable String runExtraJson) {
            Double dValueOf;
            boolean zL = fwk.L();
            if (zL) {
                RunExtra runExtra = (RunExtra) nk8.a(runExtraJson, RunExtra.class);
                if ((runExtra != null ? runExtra.getBsTotalDistance() : 0L) > 0) {
                    Intrinsics.checkNotNull(runExtra);
                    dValueOf = Double.valueOf(runExtra.getBsTotalDistance() / 10000.0d);
                }
            } else {
                dValueOf = null;
            }
            f2b.c("SportUnitUtil", "getTrackMetaDataBritishDistance() isBritishUnit=" + zL + "; btDistance=" + dValueOf);
            return dValueOf;
        }

        public Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final String a() {
        return INSTANCE.a();
    }

    @JvmStatic
    @NotNull
    public static final String b(int i) {
        return INSTANCE.b(i);
    }

    @JvmStatic
    @NotNull
    public static final String c() {
        return INSTANCE.c();
    }

    @JvmStatic
    @NotNull
    public static final String d(int i) {
        return INSTANCE.e(i);
    }

    @JvmStatic
    @NotNull
    public static final String e() {
        return INSTANCE.g();
    }

    @JvmStatic
    @NotNull
    public static final String f(int i) {
        return INSTANCE.h(i);
    }
}
