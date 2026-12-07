package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.utils.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\"\u0010\u000f\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\"\u0018\u0010\u0013\u001a\u00020\u0006*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lkotlin/Function0;", "", "runnable", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/jvm/functions/Function0;)V", "Lorg/json/JSONObject;", "", "e", "(Lorg/json/JSONObject;)Ljava/lang/String;", "Lcom/oplus/nearx/track/internal/utils/Logger;", "Lcom/oplus/nearx/track/internal/utils/Logger;", "b", "()Lcom/oplus/nearx/track/internal/utils/Logger;", "d", "(Lcom/oplus/nearx/track/internal/utils/Logger;)V", "logger", "", "c", "(Ljava/lang/Throwable;)Ljava/lang/String;", "stackMsg", "core-statistics_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class upn {

    @NotNull
    public static Logger a = new Logger(false, 1, null);

    public static final void a(@NotNull Function0<Unit> runnable) {
        Intrinsics.checkParameterIsNotNull(runnable, "runnable");
        pf8.m.g().execute(new tpn(runnable));
    }

    @NotNull
    public static final Logger b() {
        return a;
    }

    @NotNull
    public static final String c(@NotNull Throwable stackMsg) {
        Intrinsics.checkParameterIsNotNull(stackMsg, "$this$stackMsg");
        if (!pf8.m.l()) {
            return "";
        }
        String stackTraceString = Log.getStackTraceString(stackMsg);
        Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(this)");
        return stackTraceString;
    }

    public static final void d(@NotNull Logger logger) {
        Intrinsics.checkParameterIsNotNull(logger, "<set-?>");
        a = logger;
    }

    @NotNull
    public static final String e(@NotNull JSONObject toStringFormat) {
        Intrinsics.checkParameterIsNotNull(toStringFormat, "$this$toStringFormat");
        if (toStringFormat.length() == 0) {
            return "";
        }
        String string = toStringFormat.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "toString()");
        return string;
    }
}
