package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0099\u0001\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010 \u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0000¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0011H\u0000¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b&\u0010'J/\u0010(\u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b(\u0010#J7\u0010*\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0003¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010-J'\u00101\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u00102JC\u00108\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\u00132\n\b\u0002\u00105\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/che;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/app/Notification;", "notification", "", "sportName", "durationText", "distanceText", "distanceUnit", "caloriesText", "caloriesUnit", "Landroid/graphics/drawable/Icon;", "sportIcon", "", "isPaused", "", "sportMode", "pauseResumeText", "switchText", "pausedText", "Landroid/app/PendingIntent;", "pausePendingIntent", "switchPendingIntent", "requestTransientPanelExpand", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/app/Notification;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Icon;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Z)V", "Lorg/json/JSONObject;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "j", "(Ljava/lang/String;Ljava/lang/String;ZI)Lorg/json/JSONObject;", "f", "(Z)Ljava/lang/String;", "g", "(Ljava/lang/String;ZLjava/lang/String;I)Lorg/json/JSONObject;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/RemoteViews;", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/widget/RemoteViews;", "c", "(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "text", "intent", "enabled", "k", "(Ljava/lang/String;Ljava/lang/String;Z)Lorg/json/JSONObject;", "iconRes", "shape", "size", "Lcom/oplus/aiunit/vision/f38;", "lottie", "d", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/f38;)Lorg/json/JSONObject;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportLiveAlertCustomCardBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportLiveAlertCustomCardBuilder.kt\ncom/heytap/sports/cast/phone/PhoneSportLiveAlertCustomCardBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n1#2:306\n*E\n"})
/* loaded from: classes7.dex */
public final class che {

    @NotNull
    public static final che a = new che();

    public static /* synthetic */ JSONObject e(che cheVar, String str, int i, String str2, String str3, FluidCloudSportIconLottieSpec fluidCloudSportIconLottieSpec, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            fluidCloudSportIconLottieSpec = null;
        }
        return cheVar.d(str, i, str2, str3, fluidCloudSportIconLottieSpec);
    }

    @SuppressLint({"NewApi"})
    public final void a(@NotNull Context context, @NotNull Notification notification, @NotNull String sportName, @NotNull String durationText, @NotNull String distanceText, @NotNull String distanceUnit, @NotNull String caloriesText, @NotNull String caloriesUnit, @NotNull Icon sportIcon, boolean isPaused, int sportMode, @NotNull String pauseResumeText, @NotNull String switchText, @NotNull String pausedText, @NotNull PendingIntent pausePendingIntent, @NotNull PendingIntent switchPendingIntent, boolean requestTransientPanelExpand) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(distanceText, "distanceText");
        Intrinsics.checkNotNullParameter(distanceUnit, "distanceUnit");
        Intrinsics.checkNotNullParameter(caloriesText, "caloriesText");
        Intrinsics.checkNotNullParameter(caloriesUnit, "caloriesUnit");
        Intrinsics.checkNotNullParameter(sportIcon, "sportIcon");
        Intrinsics.checkNotNullParameter(pauseResumeText, "pauseResumeText");
        Intrinsics.checkNotNullParameter(switchText, "switchText");
        Intrinsics.checkNotNullParameter(pausedText, "pausedText");
        Intrinsics.checkNotNullParameter(pausePendingIntent, "pausePendingIntent");
        Intrinsics.checkNotNullParameter(switchPendingIntent, "switchPendingIntent");
        if (Build.VERSION.SDK_INT < 37) {
            return;
        }
        Bundle bundle = notification.extras;
        bundle.putParcelable("phone_fc_custom_card_rv", b(context, distanceText, distanceUnit, caloriesText, caloriesUnit));
        bundle.putParcelable("phone_fc_sport_icon", sportIcon);
        bundle.putParcelable("phone_fc_action_pause", Icon.createWithResource(context, com.heytap.sports.sportcast.R$drawable.sport_cast_ic_capsules_pause));
        bundle.putParcelable("phone_fc_action_resume", Icon.createWithResource(context, com.heytap.sports.sportcast.R$drawable.sport_cast_ic_capsules_play));
        bundle.putParcelable("phone_fc_pi_pause", pausePendingIntent);
        bundle.putParcelable("phone_fc_pi_switch", switchPendingIntent);
        bundle.putString("oplus.livealert.card", h(sportName, durationText, isPaused, sportMode, pauseResumeText, switchText).toString());
        bundle.putString("oplus.livealert.capsule", g(durationText, isPaused, pausedText, sportMode).toString());
        bundle.putString("oplusLiveAlertAppConfig", f(requestTransientPanelExpand));
    }

    @SuppressLint({"NewApi"})
    public final RemoteViews b(Context context, String distanceText, String distanceUnit, String caloriesText, String caloriesUnit) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), com.heytap.sports.sportcast.R$layout.sport_cast_fc_custom_card_phone_body);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.phone_fc_distance_value, distanceText);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.phone_fc_distance_unit, distanceUnit);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.phone_fc_calories_value, caloriesText);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.phone_fc_calories_unit, caloriesUnit);
        return remoteViews;
    }

    public final JSONObject c(String pauseResumeText, String switchText) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_actions").put("arr", "eqd").put("btns", new JSONArray().put(k(pauseResumeText, "pi/phone_fc_pi_pause", true)).put(k(switchText, "pi/phone_fc_pi_switch", true)));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject d(String iconRes, int shape, String size, String intent, FluidCloudSportIconLottieSpec lottie) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("icon", iconRes).put("shape", shape);
        if (size != null) {
            jSONObjectPut.put("size", size);
        }
        if (intent != null) {
            jSONObjectPut.put("intent", intent);
        }
        if (lottie != null) {
            jSONObjectPut.put("anim", new JSONObject().put("animSrc", lottie.getAnimSrc()).put("repeat", lottie.getRepeat()));
        }
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "apply(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final String f(boolean requestTransientPanelExpand) {
        String string = new JSONObject().put("remindType", requestTransientPanelExpand ? 12 : 0).put("isMilestone", false).put("showHostMap", new JSONArray().put(4).put(8).put(16)).put("lockScreenShowHostMap", new JSONArray().put(16)).put("panelActionConfigMap", new JSONObject().put("100", 1).put("101", 1)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final JSONObject g(@NotNull String durationText, boolean isPaused, @NotNull String pausedText, int sportMode) throws JSONException {
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(pausedText, "pausedText");
        if (isPaused) {
            durationText = pausedText;
        }
        JSONObject jSONObjectPut = new JSONObject().put("capsuleData", new JSONObject().put("type", "t_sym").put("firstIcon", new JSONObject().put("Icon", e(this, "icon/phone_fc_sport_icon", 1, "SMALL", null, a1k.a.a(sportMode, isPaused, false), 8, null))).put("lastTitle", new JSONObject().put("text", durationText).put(DBHealthReviewPlan.DESC, durationText).put("position", 4).put("textAttr", new JSONObject().put("animEffect", -1))));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final JSONObject h(@NotNull String sportName, @NotNull String durationText, boolean isPaused, int sportMode, @NotNull String pauseResumeText, @NotNull String switchText) throws JSONException {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(pauseResumeText, "pauseResumeText");
        Intrinsics.checkNotNullParameter(switchText, "switchText");
        JSONObject jSONObjectPut = new JSONObject().put("structure", 1).put("headerData", j(sportName, durationText, isPaused, sportMode)).put("primaryData", new JSONObject().put("type", "t_custom").put("rvId", "layout/phone_fc_custom_card_rv")).put("criticalData", i(sportName, durationText, isPaused, sportMode)).put("extensionData", c(pauseResumeText, switchText));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final JSONObject i(@NotNull String sportName, @NotNull String durationText, boolean isPaused, int sportMode) throws JSONException {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        String str = isPaused ? "phone_fc_action_resume" : "phone_fc_action_pause";
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_sym_action").put("firstIcon", new JSONObject().put("Icon", e(this, "icon/phone_fc_sport_icon", 1, "SMALL", null, a1k.a.a(sportMode, isPaused, false), 8, null))).put("firstTitle", new JSONObject().put("text", sportName).put(DBHealthReviewPlan.DESC, sportName)).put("firstContent", new JSONObject().put("text", durationText).put(DBHealthReviewPlan.DESC, durationText)).put("lastIcons", new JSONArray().put(new JSONObject().put("Icon", e(this, "icon/" + str, 1, "SMALL", "pi/phone_fc_pi_pause", null, 16, null))));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final JSONObject j(@NotNull String sportName, @NotNull String durationText, boolean isPaused, int sportMode) throws JSONException {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_sym").put("firstIcon", new JSONObject().put("Icon", e(this, "icon/phone_fc_sport_icon", 1, "SMALL", null, a1k.a.a(sportMode, isPaused, false), 8, null))).put("firstTitle", new JSONObject().put("text", sportName).put(DBHealthReviewPlan.DESC, sportName).put("textSize", 16.0d)).put("lastTitle", new JSONObject().put("text", durationText).put(DBHealthReviewPlan.DESC, durationText).put("textSize", 16.0d));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject k(String text, String intent, boolean enabled) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("style", "BUTTON").put("size", "LARGE").put("state", enabled ? "ON" : "DISABLE").put("text", text);
        String str = String.format("colorInt/%08X", Arrays.copyOf(new Object[]{-1}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        JSONObject jSONObjectPut2 = jSONObjectPut.put("textColor", str).put("intent", intent).put("type", "TEXT_LABEL");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }
}
