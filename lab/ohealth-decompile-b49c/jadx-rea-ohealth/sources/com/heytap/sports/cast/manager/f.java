package com.heytap.sports.cast.manager;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.cast.manager.g;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aw\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", Constants.EXTRA_INTENT_ACTION, "source", "", "refreshType", "endCalibrationType", "endCalibrationValue", "", "realtimeActionToken", "requestedControlAction", "sessionId", "recordId", "Lcom/heytap/sports/cast/manager/g;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/heytap/sports/cast/manager/g;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class f {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static final g a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable Integer num2, @Nullable Long l, @Nullable String str4, @Nullable Long l2, @Nullable String str5) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2108614506:
                    if (str.equals("com.heytap.sports.ACTION_STOP")) {
                        return new g.Stop(l);
                    }
                    break;
                case -1882223028:
                    if (str.equals("com.heytap.sports.ACTION_END_WITHOUT_SAVE")) {
                        return new g.EndWithoutSave(l, l2);
                    }
                    break;
                case -1871141704:
                    if (str.equals("com.heytap.sports.ACTION_SWITCH_TO_NOTIFICATION")) {
                        return g.p.a;
                    }
                    break;
                case -1461325041:
                    if (str.equals("com.heytap.sports.ACTION_SWITCH_TO_FLOAT")) {
                        return new g.SwitchToFloat(str2);
                    }
                    break;
                case -1339693453:
                    if (str.equals("com.heytap.sports.ACTION_MAIN_APP_FOREGROUND")) {
                        return new g.MainAppForegroundChanged(true);
                    }
                    break;
                case -823097191:
                    if (str.equals("com.heytap.sports.ACTION_SPORT_RES_INVALID")) {
                        return g.k.a;
                    }
                    break;
                case -361377186:
                    if (str.equals("com.heytap.sports.ACTION_MAIN_APP_BACKGROUND")) {
                        return new g.MainAppForegroundChanged(false);
                    }
                    break;
                case -152116283:
                    if (str.equals("com.heytap.sports.ACTION_STOP_LOCAL_DISPLAY")) {
                        return g.m.a;
                    }
                    break;
                case -145050806:
                    if (str.equals("com.heytap.sports.ACTION_CANCEL_END_CONFIRMATION")) {
                        return new g.CancelEndConfirmation(l, l2);
                    }
                    break;
                case 37728536:
                    if (str.equals("com.heytap.sports.ACTION_CAST_CONSENT_DISMISSED")) {
                        return g.c.a;
                    }
                    break;
                case 95924849:
                    if (str.equals("com.heytap.sports.ACTION_RECORD_READY_CLICKED")) {
                        return new g.RecordReadyClicked(str5);
                    }
                    break;
                case 647021111:
                    if (str.equals("com.heytap.health.action_data_refresh") && num != null && num.intValue() == 22) {
                        return g.r.a;
                    }
                    return null;
                case 879935416:
                    if (str.equals("com.heytap.sports.ACTION_SWITCH_TO_REALTIME")) {
                        return new g.SwitchToRealTime(str2);
                    }
                    break;
                case 1027671130:
                    if (str.equals("com.heytap.sports.ACTION_STOP_WITH_CALIBRATION")) {
                        return new g.StopWithCalibration(str3, num2, l);
                    }
                    break;
                case 1085043145:
                    if (str.equals("com.heytap.sports.ACTION_NOTIFICATION_DISMISSED")) {
                        return g.C0476g.a;
                    }
                    break;
                case 1317331431:
                    if (str.equals("com.heytap.sports.ACTION_CAST_CONSENT_CLOSE")) {
                        return g.b.a;
                    }
                    break;
                case 1867232074:
                    if (str.equals("com.heytap.sports.ACTION_PAUSE_RESUME")) {
                        return new g.PauseResume(str2, l, str4);
                    }
                    break;
                case 2098637686:
                    if (str.equals("com.heytap.sports.ACTION_PRE_END_CALIBRATION")) {
                        return new g.PreEndCalibration(l);
                    }
                    break;
                case 2121267382:
                    if (str.equals("com.heytap.sports.ACTION_CAST_CONSENT_VIEW")) {
                        return g.d.a;
                    }
                    break;
            }
        }
        return null;
    }
}
