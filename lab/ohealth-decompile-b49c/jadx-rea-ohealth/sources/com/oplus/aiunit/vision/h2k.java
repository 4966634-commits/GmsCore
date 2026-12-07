package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sport.cast.SportCastQueryMode;
import com.heytap.sports.cast.manager.SportCastConsentSurface;
import com.heytap.sports.cast.manager.SportCastRegisterGateDecision;
import com.heytap.sports.cast.watch.protocol.SportCastOperateSource;
import com.heytap.sports.cast.watch.protocol.SportSessionSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/h2k;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/g2k;", "input", "Lcom/heytap/sports/cast/manager/SportCastRegisterGateDecision;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/g2k;)Lcom/heytap/sports/cast/manager/SportCastRegisterGateDecision;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class h2k {

    @NotNull
    public static final h2k a = new h2k();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportCastConsentSurface.values().length];
            try {
                iArr[SportCastConsentSurface.DIALOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportCastConsentSurface.PANEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportCastConsentSurface.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final SportCastRegisterGateDecision a(@NotNull SportCastRegisterGateInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.getSessionSource() == SportSessionSource.WATCH && !input.getCourseProjectionActive()) {
            if (input.getQueryMode() == SportCastQueryMode.ALWAYS_OFF) {
                return SportCastRegisterGateDecision.SUPPRESS;
            }
            if (input.getOperateSource() != SportCastOperateSource.AUTO && input.getQueryMode() != SportCastQueryMode.ALWAYS_ALLOW && !input.getSessionAllowed()) {
                if (input.getSessionSuppressed()) {
                    return SportCastRegisterGateDecision.SUPPRESS;
                }
                int i = a.$EnumSwitchMapping$0[input.getConsentSurface().ordinal()];
                if (i == 1 || i == 2) {
                    return SportCastRegisterGateDecision.WAIT;
                }
                if (i == 3) {
                    return input.getMainAppForeground() ? SportCastRegisterGateDecision.SHOW_FOREGROUND_DIALOG : SportCastRegisterGateDecision.SHOW_BACKGROUND_PROMPT;
                }
                throw new NoWhenBranchMatchedException();
            }
            return SportCastRegisterGateDecision.REGISTER_NOW;
        }
        return SportCastRegisterGateDecision.REGISTER_NOW;
    }
}
