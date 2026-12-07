package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.autoevent.AppExitReasonHelper;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.TrackParseUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\fR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/v93;", "", "<init>", "()V", "", "startActivityCount", "Landroid/app/Activity;", "activity", "", "b", "(ILandroid/app/Activity;)V", "c", "(Landroid/app/Activity;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "e", "", "J", "startTime", "endTime", "", "Ljava/lang/String;", "previousScreen", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class v93 {

    /* renamed from: a, reason: from kotlin metadata */
    public static long startTime;

    /* renamed from: b, reason: from kotlin metadata */
    public static long endTime;

    /* renamed from: c, reason: from kotlin metadata */
    public static String previousScreen;
    public static final v93 d = new v93();

    public final void a() {
        AppExitReasonHelper.f.f();
    }

    public final void b(int startActivityCount, @NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        startTime = jCurrentTimeMillis;
        if (startActivityCount != 1 || Math.abs(jCurrentTimeMillis - endTime) < pf8.m.b()) {
            return;
        }
        y4i.b.b();
        if (AppExitReasonHelper.f.e()) {
            d();
        }
        e(activity);
    }

    public final void c(@NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        endTime = System.currentTimeMillis();
        previousScreen = hs.a(activity);
    }

    public final void d() throws JSONException {
        TrackApi trackApiI = TrackApi.INSTANCE.i();
        if (trackApiI != null) {
            Logger.b(upn.b(), "ClientVisitHelper", "client exit, create a track event", null, null, 12, null);
            JSONObject jSONObject = new JSONObject();
            AppExitReasonHelper appExitReasonHelper = AppExitReasonHelper.f;
            jSONObject.put("$backgroundSessionId", appExitReasonHelper.b());
            jSONObject.put("$backgroundSessionTime", appExitReasonHelper.c());
            jSONObject.put("$ExitReaSon", appExitReasonHelper.a());
            trackApiI.K("$preset_event", "$app_exit", jSONObject);
        }
    }

    public final void e(Activity activity) throws JSONException, SecurityException {
        TrackApi trackApiI = TrackApi.INSTANCE.i();
        if (trackApiI != null) {
            String strA = hs.a(activity);
            lrn lrnVarB = hs.b(activity);
            Logger.b(upn.b(), "ClientVisitHelper", "client start, start a track event, currentScreen=[" + strA + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("$previousScreen", previousScreen);
            jSONObject.put("$currentScreen", strA);
            jSONObject.put("$ExitReaSon", AppExitReasonHelper.f.a());
            TrackParseUtil.b.e(lrnVarB, jSONObject);
            trackApiI.K("$preset_event", "$app_start", jSONObject);
        }
    }
}
