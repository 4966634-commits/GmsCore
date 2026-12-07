package com.oplus.aiunit.vision;

import android.util.Base64;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.platform.account.webview.constant.Constants;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u0000 \u00162\u00020\u0001:\u0001\rB9\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR%\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\r\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/q2i;", "", "", "", "header", "", "success", "bodyText", NotificationCompat.CATEGORY_MESSAGE, "<init>", "(Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Map;", "b", "()Ljava/util/Map;", "Z", "d", "()Z", "c", "Ljava/lang/String;", "e", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class q2i {

    /* renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final Map<String, String> header;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean success;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String bodyText;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String msg;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/q2i$a;", "", "<init>", "()V", "", "tag", Constants.KEY_WEB_URL, "Lcom/oplus/aiunit/vision/sv9;", "response", "", "withSign", "Lcom/oplus/aiunit/vision/yy6;", "env", "Lcom/oplus/aiunit/vision/n2b;", "logger", "Lcom/oplus/aiunit/vision/q2i;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/sv9;ZLcom/oplus/aiunit/vision/yy6;Lcom/oplus/aiunit/vision/n2b;)Lcom/oplus/aiunit/vision/q2i;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.q2i$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final q2i a(@NotNull String tag, @NotNull String url, @Nullable sv9 response, boolean withSign, @NotNull yy6 env, @Nullable n2b logger) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(env, "env");
            if (response == null) {
                if (logger != null) {
                    n2b.l(logger, tag, "checkResponseValid. url:" + url + ", response is null.", null, null, 12, null);
                }
                return new q2i(null, false, null, "response is null");
            }
            if (response.getCode() != 200) {
                if (logger != null) {
                    n2b.l(logger, tag, "checkResponseValid. url:" + url + ", response code is " + response.getCode(), null, null, 12, null);
                }
                return new q2i(response.d(), false, null, "response code is " + response.getCode());
            }
            try {
                Long lB = response.b();
                if (lB == null) {
                    if (logger != null) {
                        n2b.l(logger, tag, "checkResponseValid. url:" + url + ", body is null.", null, null, 12, null);
                    }
                    return new q2i(response.d(), false, null, "body is null");
                }
                if (lB.longValue() > 2097152) {
                    if (logger != null) {
                        n2b.l(logger, tag, "checkResponseValid. url:" + url + ", body large than 2M.", null, null, 12, null);
                    }
                    return new q2i(response.d(), false, null, "too large body");
                }
                byte[] bArrA = response.a();
                if (bArrA == null) {
                    if (logger != null) {
                        n2b.l(logger, tag, "checkResponseValid. url:" + url + ", body is null.", null, null, 12, null);
                    }
                    return new q2i(response.d(), false, null, "body is null");
                }
                Map<String, String> mapD = response.d();
                String str = mapD.get("httpdns-signature");
                if (withSign && (str == null || str.length() == 0)) {
                    if (logger != null) {
                        n2b.l(logger, tag, "checkResponseValid. url:" + url + ", withSign:true, md5:null", null, null, 12, null);
                    }
                    return new q2i(mapD, false, "", "signature is null");
                }
                String strA = r52.a(bArrA);
                if (!withSign) {
                    if (logger != null) {
                        n2b.l(logger, tag, "checkResponseValid no sign. url:" + url + " ,header:" + mapD + ", bodyText:" + strA, null, null, 12, null);
                    }
                    return new q2i(mapD, true, strA, null);
                }
                m2i m2iVar = m2i.b;
                byte[] bArrB = r52.b(m2iVar.e(env.getApiEnv()));
                byte[] bodyEnc = Base64.decode(bArrA, 0);
                if (bArrB != null) {
                    s sVar = s.b;
                    Intrinsics.checkNotNullExpressionValue(bodyEnc, "bodyEnc");
                    byte[] bArrA2 = sVar.a(bodyEnc, bArrB);
                    Charset charsetDefaultCharset = Charset.defaultCharset();
                    Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "Charset.defaultCharset()");
                    String str2 = new String(bArrA2, charsetDefaultCharset);
                    byte[] sign = Base64.decode(str, 0);
                    in6 in6Var = in6.b;
                    Intrinsics.checkNotNullExpressionValue(sign, "sign");
                    boolean zA = in6Var.a(bArrA2, sign, m2iVar.f(env.getApiEnv()));
                    if (logger != null) {
                        n2b.l(logger, tag, "checkResponseValid. url:" + url + ", signature:" + sign + ", bodyText:\n" + str2 + ",result :" + zA, null, null, 12, null);
                    }
                    if (zA) {
                        return new q2i(mapD, true, str2, null);
                    }
                }
                return new q2i(mapD, false, null, "signature failed");
            } catch (Throwable th) {
                if (logger != null) {
                    n2b.d(logger, tag, "checkResponseValid. url:" + url + ", Throwable:" + y85.c(th.getMessage()), null, null, 12, null);
                }
                return new q2i(null, false, null, th.getMessage());
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public q2i(@Nullable Map<String, String> map, boolean z, @Nullable String str, @Nullable String str2) {
        this.header = map;
        this.success = z;
        this.bodyText = str;
        this.msg = str2;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getBodyText() {
        return this.bodyText;
    }

    @Nullable
    public final Map<String, String> b() {
        return this.header;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "success:" + this.success + ", msg:" + this.msg + ". body:\n" + this.bodyText, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
        return str;
    }
}
