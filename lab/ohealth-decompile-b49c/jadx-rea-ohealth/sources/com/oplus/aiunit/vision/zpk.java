package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/zpk;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class zpk {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/zpk$a;", "", "<init>", "()V", "", "type", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILandroid/content/Context;)Ljava/lang/String;", "", "value", "b", "(DI)D", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.zpk$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(int type, @Nullable Context context) {
            if (context == null) {
                return "";
            }
            switch (type) {
                case 600008:
                    String string = context.getString(com.heytap.sports.R$string.sports_stat_badminton_hand_num);
                    Intrinsics.checkNotNull(string);
                    break;
                case 600010:
                    String string2 = context.getString(com.heytap.sports.R$string.sports_stat_aerobic_te);
                    Intrinsics.checkNotNull(string2);
                    break;
                case 600011:
                    String string3 = context.getString(com.heytap.sports.R$string.sports_stat_vo2_max);
                    Intrinsics.checkNotNull(string3);
                    break;
                case 600012:
                    String string4 = context.getString(com.heytap.sports.R$string.sports_stat_avg_power);
                    Intrinsics.checkNotNull(string4);
                    break;
                case 600013:
                    String string5 = context.getString(com.heytap.sports.R$string.sports_stat_avg_stance);
                    Intrinsics.checkNotNull(string5);
                    break;
                case 600014:
                    String string6 = context.getString(com.heytap.sports.R$string.sports_stat_avg_vertical);
                    Intrinsics.checkNotNull(string6);
                    break;
                case 600015:
                    String string7 = context.getString(com.heytap.sports.R$string.sports_stat_avg_vertical_ratio);
                    Intrinsics.checkNotNull(string7);
                    break;
                case 600016:
                    String string8 = context.getString(com.heytap.sports.R$string.sports_stat_avg_baclance);
                    Intrinsics.checkNotNull(string8);
                    break;
                case 600020:
                    String string9 = context.getString(com.heytap.sports.R$string.sports_stat_avg_speed);
                    Intrinsics.checkNotNull(string9);
                    break;
                case 600025:
                    String string10 = context.getString(com.heytap.sports.R$string.sports_stat_avg_stride);
                    Intrinsics.checkNotNull(string10);
                    break;
                case 600027:
                    String string11 = context.getString(com.heytap.sports.R$string.sports_stat_amount_run);
                    Intrinsics.checkNotNull(string11);
                    break;
                case 600028:
                    String string12 = context.getString(com.heytap.sports.R$string.sports_stat_calorie);
                    Intrinsics.checkNotNull(string12);
                    break;
                case 600030:
                    String string13 = context.getString(com.heytap.sports.R$string.sports_stat_duration);
                    Intrinsics.checkNotNull(string13);
                    break;
                case 600032:
                    String string14 = context.getString(com.heytap.sports.R$string.sports_stat_time);
                    Intrinsics.checkNotNull(string14);
                    break;
            }
            return "";
        }

        public final double b(double value, int type) {
            if (value <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                return AudioStats.AUDIO_AMPLITUDE_NONE;
            }
            switch (type) {
                case 600027:
                    Double dC = fwk.c(Double.valueOf(value / 1000.0d));
                    Intrinsics.checkNotNull(dC);
                    return new BigDecimal(dC.doubleValue()).setScale(2, RoundingMode.DOWN).doubleValue();
                case 600028:
                    return new BigDecimal(fwk.e((int) (value / 1000))).setScale(1, RoundingMode.DOWN).intValue();
                case 600029:
                default:
                    return new BigDecimal(value).setScale(1, RoundingMode.DOWN).doubleValue();
                case 600030:
                    return new BigDecimal(value / 60000).setScale(1, RoundingMode.DOWN).intValue();
            }
        }

        public Companion() {
        }
    }
}
