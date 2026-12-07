package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watchface.fluid.WfFileTransInfo;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u0012J\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\u0012J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010\u0012J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0017H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010(J\u0017\u0010.\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/gnp;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Icon;", "j", "(Landroid/content/Context;)Landroid/graphics/drawable/Icon;", "Landroid/os/Bundle;", "extras", "Lcom/heytap/health/watchface/fluid/WfFileTransInfo;", "info", "", "b", "(Landroid/content/Context;Landroid/os/Bundle;Lcom/heytap/health/watchface/fluid/WfFileTransInfo;)V", "Lorg/json/JSONObject;", "e", "(Lcom/heytap/health/watchface/fluid/WfFileTransInfo;)Lorg/json/JSONObject;", "c", "(Landroid/content/Context;Lcom/heytap/health/watchface/fluid/WfFileTransInfo;)Lorg/json/JSONObject;", "", "needExpand", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)Ljava/lang/String;", "f", "(Landroid/content/Context;Lcom/heytap/health/watchface/fluid/WfFileTransInfo;)Ljava/lang/String;", "k", DataCollection.CONTENT, "Lorg/json/JSONArray;", "n", "(Ljava/lang/String;)Lorg/json/JSONArray;", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAM_TYPE_LIVE, "text", "d", "(Ljava/lang/String;)Lorg/json/JSONObject;", "ellipsize", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "iconRes", "size", CmcdData.STREAMING_FORMAT_HLS, "", "color", "g", "(I)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWfLiveAlertCardBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WfLiveAlertCardBuilder.kt\ncom/heytap/health/watchface/fluid/WfLiveAlertCardBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,286:1\n1#2:287\n*E\n"})
/* loaded from: classes2.dex */
public final class gnp {

    @NotNull
    public static final gnp a = new gnp();

    @NotNull
    public final String a(boolean needExpand) {
        String string = new JSONObject().put("remindType", needExpand ? 12 : 0).put("isMilestone", false).put("showHostMap", new JSONArray().put(8).put(16)).put("lockScreenShowHostMap", new JSONArray().put(16)).put("panelActionConfigMap", new JSONObject().put("100", 1).put("101", 1)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @SuppressLint({"NewApi"})
    public final void b(@NotNull Context context, @NotNull Bundle extras, @NotNull WfFileTransInfo info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(info, "info");
        extras.putParcelable("wf_fluid_app_icon", Icon.createWithResource(context, com.heytap.health.watch.watchface.R$drawable.watch_face_touch_face));
        extras.putParcelable("wf_fluid_status_icon_fail", Icon.createWithResource(context, com.heytap.health.watch.watchface.R$drawable.watch_face_touch_face_state_fail));
        extras.putParcelable("wf_fluid_status_icon_success", Icon.createWithResource(context, com.heytap.health.watch.watchface.R$drawable.watch_face_touch_face_state_success));
        JSONObject jSONObjectE = e(info);
        extras.putString("oplus.livealert.card", jSONObjectE.toString());
        String string = c(context, info).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        extras.putString("oplus.livealert.capsule", string);
        String strA = a(info.getNeedExpand());
        extras.putString("oplusLiveAlertAppConfig", strA);
        extras.putBoolean("android.requestPromotedOngoing", true);
        extras.putString("android.shortCriticalText", f(context, info));
        hnp.a("WfLiveAlertCard", "card=" + jSONObjectE + " , capsule=" + string + " , config=" + strA);
    }

    @NotNull
    public final JSONObject c(@NotNull Context context, @NotNull WfFileTransInfo info) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_sym").put("firstIcon", new JSONObject().put("Icon", h("icon/wf_fluid_app_icon", "SMALL")));
        int code = info.getCode();
        if (code == 1) {
            String capsuleLeftText = info.getCapsuleLeftText();
            if (capsuleLeftText.length() > 0) {
                jSONObjectPut.put("firstTitle", d(capsuleLeftText));
            }
            jSONObjectPut.put("lastTitle", d(f(context, info)));
            jSONObjectPut.put("lastIcon", new JSONObject().put("ProgressWidget", l(info)));
        } else if (code != 2) {
            jSONObjectPut.put("lastIcon", new JSONObject().put("Icon", h("icon/wf_fluid_status_icon_fail", "SMALL")));
        } else {
            String capsuleLeftText2 = info.getCapsuleLeftText();
            if (capsuleLeftText2.length() > 0) {
                jSONObjectPut.put("firstTitle", d(capsuleLeftText2));
            }
            jSONObjectPut.put("lastTitle", d(f(context, info)));
            jSONObjectPut.put("lastIcon", new JSONObject().put("Icon", h("icon/wf_fluid_status_icon_success", "SMALL")));
        }
        JSONObject jSONObjectPut2 = new JSONObject().put("capsuleData", jSONObjectPut);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    public final JSONObject d(String text) throws JSONException {
        JSONObject jSONObjectPut = i(text, "NONE").put("position", 4).put("textAttr", new JSONObject().put("animEffect", -1));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final JSONObject e(@NotNull WfFileTransInfo info) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        JSONObject jSONObjectPut = new JSONObject().put("padding", "SMALL").put("primaryData", k(info)).put("subData", m(info));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final String f(@NotNull Context context, @NotNull WfFileTransInfo info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        int code = info.getCode();
        if (code == -1) {
            return "\u2060";
        }
        if (code == 2) {
            String string = context.getString(com.heytap.health.watch.watchface.R$string.watch_face_widgets_edit_down);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String capsuleRightText = info.getCapsuleRightText();
        if (capsuleRightText.length() != 0) {
            return capsuleRightText;
        }
        return RangesKt.coerceIn(info.getProgress(), 0, 100) + "%";
    }

    public final String g(int color) {
        String str = String.format("colorInt/%08x", Arrays.copyOf(new Object[]{Integer.valueOf(color)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final JSONObject h(String iconRes, String size) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("icon", iconRes).put("size", size).put("shape", 0).put("cornerEnable", false);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject i(String text, String ellipsize) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(DBHealthReviewPlan.DESC, "LabelText").put("style", "TEXT").put("text", text).put("textAttr", new JSONObject().put("maxLine", 1).put("ellipsize", ellipsize)).put("type", "TEXT");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final Icon j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Icon iconCreateWithResource = Icon.createWithResource(context, com.heytap.health.watch.watchface.R$drawable.watch_face_touch_face);
        Intrinsics.checkNotNullExpressionValue(iconCreateWithResource, "createWithResource(...)");
        return iconCreateWithResource;
    }

    public final JSONObject k(WfFileTransInfo info) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_standard").put("icon", new JSONObject().put("Icon", h("icon/wf_fluid_app_icon", "SMALL"))).put(DBHealthReviewPlan.TITLE, i(info.getTitle(), "MARQUEE"));
        if (info.getContent().length() > 0) {
            jSONObjectPut.put("labels", new JSONArray().put(n(info.getContent())));
        }
        Intrinsics.checkNotNull(jSONObjectPut);
        return jSONObjectPut;
    }

    public final JSONObject l(WfFileTransInfo info) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("type", "PROGRESS_PIC").put("progress", RangesKt.coerceIn(info.getProgress(), 0, 100) / 100.0d).put("size", "SMALL").put("bgColor", g(-12829636)).put("color", g(-10707457));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject m(WfFileTransInfo info) throws JSONException {
        int code = info.getCode();
        if (code == 1) {
            JSONObject jSONObjectPut = new JSONObject().put("type", "t_component").put("ProgressWidget", l(info));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        if (code != 2) {
            JSONObject jSONObjectPut2 = new JSONObject().put("type", "t_component").put("icon", new JSONObject().put("Icon", h("icon/wf_fluid_status_icon_fail", "SMALL")));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
            return jSONObjectPut2;
        }
        JSONObject jSONObjectPut3 = new JSONObject().put("type", "t_component").put("icon", new JSONObject().put("Icon", h("icon/wf_fluid_status_icon_success", "SMALL")));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        return jSONObjectPut3;
    }

    public final JSONArray n(String content) {
        JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put(DBHealthReviewPlan.DESC, "LabelText").put("text", "").put("type", "ICON_LABEL")).put(i(content, "MARQUEE"));
        Intrinsics.checkNotNullExpressionValue(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }
}
