package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010!J\u001f\u0010%\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010!J\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/rdk;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/app/Notification;", "notification", "", DBHealthReviewPlan.TITLE, "subtitle", "Landroid/graphics/drawable/Icon;", "sportIcon", "closeLabel", "viewLabel", "Landroid/app/PendingIntent;", "closePendingIntent", "viewPendingIntent", "", "b", "(Landroid/content/Context;Landroid/app/Notification;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Icon;Ljava/lang/String;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)V", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/app/Notification;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "Landroid/widget/RemoteViews;", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Icon;)Landroid/widget/RemoteViews;", "chipText", "Lorg/json/JSONObject;", "e", "(Ljava/lang/String;)Lorg/json/JSONObject;", "f", "(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "g", "text", "intent", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "color", "d", "(I)Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class rdk {

    @NotNull
    public static final rdk a = new rdk();

    @NotNull
    public final String a() {
        String string = new JSONObject().put("remindType", 0).put("isMilestone", false).put("showHostMap", new JSONArray().put(16)).put("lockScreenShowHostMap", new JSONArray().put(16)).put("panelActionConfigMap", new JSONObject().put("100", 1).put("101", 1)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @SuppressLint({"NewApi"})
    public final void b(@NotNull Context context, @NotNull Notification notification, @NotNull String title, @NotNull String subtitle, @NotNull Icon sportIcon, @NotNull String closeLabel, @NotNull String viewLabel, @NotNull PendingIntent closePendingIntent, @NotNull PendingIntent viewPendingIntent) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(sportIcon, "sportIcon");
        Intrinsics.checkNotNullParameter(closeLabel, "closeLabel");
        Intrinsics.checkNotNullParameter(viewLabel, "viewLabel");
        Intrinsics.checkNotNullParameter(closePendingIntent, "closePendingIntent");
        Intrinsics.checkNotNullParameter(viewPendingIntent, "viewPendingIntent");
        Bundle bundle = notification.extras;
        bundle.putParcelable("fc_launch_consent_card_rv", c(context, title, subtitle, sportIcon));
        bundle.putParcelable("fc_consent_sport_icon", sportIcon);
        bundle.putParcelable("fc_consent_pi_close", closePendingIntent);
        bundle.putParcelable("fc_consent_pi_view", viewPendingIntent);
        JSONObject jSONObjectPut = new JSONObject().put("structure", 1).put("primaryData", new JSONObject().put("type", "t_custom").put("rvId", "layout/fc_launch_consent_card_rv")).put("criticalData", f(title, subtitle)).put("extensionData", g(closeLabel, viewLabel));
        bundle.putString("oplus.livealert.card", jSONObjectPut.toString());
        String string = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_launch_consent_chip);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        bundle.putString("oplus.livealert.capsule", e(string).toString());
        h(notification);
        f2b.o("SportLaunchConsentNotify", "attach custom consent card: rvKey=fc_launch_consent_card_rv, criticalType=t_sym_action, title=" + title + ", subtitle=" + subtitle + ", cardLen=" + jSONObjectPut.length() + ", capsuleWritten=true, statusBarCapsuleHost=false");
        StringBuilder sb = new StringBuilder();
        sb.append("attach custom consent card json=");
        sb.append(jSONObjectPut);
        f2b.c("SportLaunchConsentNotify", sb.toString());
    }

    @SuppressLint({"NewApi"})
    public final RemoteViews c(Context context, String title, String subtitle, Icon sportIcon) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), com.heytap.sports.sportcast.R$layout.sport_cast_fc_launch_consent_card);
        Icon iconCreateWithResource = Icon.createWithResource(context, com.heytap.sports.sportcast.R$drawable.sport_cast_ic_health);
        Intrinsics.checkNotNullExpressionValue(iconCreateWithResource, "createWithResource(...)");
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_consent_app_title, ml0.d(context.getPackageName()));
        remoteViews.setImageViewIcon(com.heytap.sports.sportcast.R$id.fc_consent_health_icon, iconCreateWithResource);
        remoteViews.setImageViewIcon(com.heytap.sports.sportcast.R$id.fc_consent_sport_icon, sportIcon);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_consent_title, title);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_consent_subtitle, subtitle);
        return remoteViews;
    }

    public final String d(int color) {
        String str = String.format("colorInt/%08X", Arrays.copyOf(new Object[]{Integer.valueOf(color)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final JSONObject e(String chipText) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("capsuleData", new JSONObject().put("type", "t_sym").put("firstIcon", new JSONObject().put("Icon", new JSONObject().put("icon", "icon/fc_consent_sport_icon").put("shape", 0).put("size", "SMALL"))).put("lastTitle", new JSONObject().put("text", chipText).put(DBHealthReviewPlan.DESC, chipText).put("position", 4)));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject f(String title, String subtitle) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_sym_action").put("firstIcon", new JSONObject().put("Icon", new JSONObject().put("icon", "icon/fc_consent_sport_icon").put("shape", 0).put("size", "SMALL"))).put("firstTitle", new JSONObject().put("text", title).put(DBHealthReviewPlan.DESC, title)).put("firstContent", new JSONObject().put("text", subtitle).put(DBHealthReviewPlan.DESC, subtitle));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject g(String closeLabel, String viewLabel) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_actions").put("arr", "eqd").put("btns", new JSONArray().put(i(closeLabel, "pi/fc_consent_pi_close")).put(i(viewLabel, "pi/fc_consent_pi_view")));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final void h(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        notification.extras.putString("oplusLiveAlertAppConfig", a());
    }

    public final JSONObject i(String text, String intent) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("style", "BUTTON").put("size", "LARGE").put("state", "ON").put("text", text).put("textColor", d(-1)).put("intent", intent).put("type", "TEXT_LABEL");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
