package com.heytap.webview.extension.jsapi;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0007B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0010¢\u0006\u0004\b\u0004\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/webview/extension/jsapi/a;", "", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lorg/json/JSONObject;", "", "name", "defaultValue", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "d", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;Z)Z", "", "c", "(Ljava/lang/String;J)J", "toString", "()Ljava/lang/String;", "Lorg/json/JSONObject;", "jsonObject", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public JSONObject jsonObject;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/webview/extension/jsapi/a$a;", "", "<init>", "()V", "", "json", "Lcom/heytap/webview/extension/jsapi/a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/webview/extension/jsapi/a;", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.heytap.webview.extension.jsapi.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull String json) {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                jSONObject = new JSONObject(json);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            return new a(jSONObject);
        }

        public Companion() {
        }
    }

    public a(@NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.jsonObject = json;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    public final boolean b(@NotNull String name, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.jsonObject.optBoolean(name, defaultValue);
    }

    public final long c(@NotNull String name, long defaultValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.jsonObject.optLong(name, defaultValue);
    }

    @NotNull
    public final String d(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strOptString = this.jsonObject.optString(name);
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(name)");
        return strOptString;
    }

    @NotNull
    public final String e(@NotNull String name, @NotNull String defaultValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String strOptString = this.jsonObject.optString(name, defaultValue);
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(name, defaultValue)");
        return strOptString;
    }

    @NotNull
    public String toString() {
        String string = this.jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        return string;
    }

    public a() {
        this.jsonObject = new JSONObject();
    }
}
