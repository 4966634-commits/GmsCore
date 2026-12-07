package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sport.cast.SportCastQueryMode;
import com.heytap.sports.cast.manager.SportCastConsentLandingSchedule;
import com.heytap.sports.cast.manager.SportCastConsentSurface;
import com.heytap.sports.cast.manager.SportCastLaunchConsentDecision;
import com.heytap.sports.cast.manager.SportCastLaunchSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0007J\u001d\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u0016J\u0015\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b$\u0010%J5\u0010*\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/l1k;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/m1k;", "state", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/m1k;)Lcom/oplus/aiunit/vision/m1k;", "Lcom/heytap/sports/cast/manager/SportCastLaunchConsentDecision;", "decision", "", "inAppUiVisible", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/sports/cast/manager/SportCastLaunchConsentDecision;Z)Z", "mainAppForeground", "realtimePageVisible", "watchRealtimeAutoLaunchInFlight", "coursePageForeground", "c", "(ZZZZ)Z", "promptVisible", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ZZ)Z", "isChangingConfigurations", "k", "(Z)Z", "e", "Lcom/heytap/sports/cast/manager/SportCastConsentSurface;", "consentSurface", "sessionTerminal", "f", "(Lcom/heytap/sports/cast/manager/SportCastConsentSurface;Z)Z", "modeIsFloatWindow", "landingPageVisible", "j", "Lcom/heytap/sports/cast/manager/SportCastConsentLandingSchedule;", "d", "(Z)Lcom/heytap/sports/cast/manager/SportCastConsentLandingSchedule;", "watchSession", "alwaysOff", "alwaysAllow", "sessionAllowed", "g", "(ZZZZZ)Z", "Lcom/oplus/aiunit/vision/k1k;", "input", "b", "(Lcom/oplus/aiunit/vision/k1k;)Lcom/heytap/sports/cast/manager/SportCastLaunchConsentDecision;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class l1k {

    @NotNull
    public static final l1k a = new l1k();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportCastLaunchSource.values().length];
            try {
                iArr[SportCastLaunchSource.PHONE_STANDALONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportCastLaunchSource.COURSE_PROJECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportCastLaunchSource.REVERSE_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportCastLaunchSource.WATCH_LINKAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final SportCastLaunchConsentState a(@NotNull SportCastLaunchConsentState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return SportCastLaunchConsentState.b(state, true, false, false, null, SportCastConsentSurface.NONE, 8, null);
    }

    @NotNull
    public final SportCastLaunchConsentDecision b(@NotNull SportCastLaunchConsentInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        int i = a.$EnumSwitchMapping$0[input.getSource().ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return SportCastLaunchConsentDecision.ALLOW_CAST_UI;
        }
        if (i == 4) {
            return input.getQueryMode() == SportCastQueryMode.ALWAYS_OFF ? SportCastLaunchConsentDecision.SUPPRESS_CAST_UI : input.getQueryMode() == SportCastQueryMode.ALWAYS_ALLOW ? SportCastLaunchConsentDecision.ALLOW_CAST_UI : input.getSessionSuppressed() ? SportCastLaunchConsentDecision.SUPPRESS_CAST_UI : input.getSessionAllowed() ? SportCastLaunchConsentDecision.ALLOW_CAST_UI : input.getPromptVisible() ? SportCastLaunchConsentDecision.SUPPRESS_CAST_UI : SportCastLaunchConsentDecision.SHOW_PROMPT;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean c(boolean mainAppForeground, boolean realtimePageVisible, boolean watchRealtimeAutoLaunchInFlight, boolean coursePageForeground) {
        return mainAppForeground || realtimePageVisible || watchRealtimeAutoLaunchInFlight || coursePageForeground;
    }

    @NotNull
    public final SportCastConsentLandingSchedule d(boolean mainAppForeground) {
        return mainAppForeground ? SportCastConsentLandingSchedule.LAUNCH_IMMEDIATELY : SportCastConsentLandingSchedule.DEFER_UNTIL_FOREGROUND;
    }

    @NotNull
    public final SportCastLaunchConsentState e(@NotNull SportCastLaunchConsentState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return SportCastLaunchConsentState.b(state, false, false, false, null, SportCastConsentSurface.NONE, 3, null);
    }

    public final boolean f(@NotNull SportCastConsentSurface consentSurface, boolean sessionTerminal) {
        Intrinsics.checkNotNullParameter(consentSurface, "consentSurface");
        return consentSurface == SportCastConsentSurface.DIALOG && !sessionTerminal;
    }

    public final boolean g(boolean watchSession, boolean alwaysOff, boolean alwaysAllow, boolean sessionAllowed, boolean mainAppForeground) {
        if (!watchSession || alwaysOff || mainAppForeground) {
            return false;
        }
        return alwaysAllow || sessionAllowed;
    }

    public final boolean h(@NotNull SportCastLaunchConsentDecision decision, boolean inAppUiVisible) {
        Intrinsics.checkNotNullParameter(decision, "decision");
        return decision == SportCastLaunchConsentDecision.SHOW_PROMPT && inAppUiVisible;
    }

    public final boolean i(boolean coursePageForeground, boolean promptVisible) {
        return coursePageForeground && promptVisible;
    }

    public final boolean j(boolean modeIsFloatWindow, boolean landingPageVisible) {
        return modeIsFloatWindow && !landingPageVisible;
    }

    public final boolean k(boolean isChangingConfigurations) {
        return isChangingConfigurations;
    }
}
