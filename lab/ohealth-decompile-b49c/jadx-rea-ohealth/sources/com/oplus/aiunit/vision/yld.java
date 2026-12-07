package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u001a\u0010!\u001a\u00020\u001d8\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/yld;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "Lcom/oplus/aiunit/vision/n2b;", "logger", "", "d", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/n2b;)Ljava/lang/String;", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "g", "clientId", "b", "(Ljava/lang/String;)Ljava/lang/String;", "localId", "", "f", "(Landroid/content/Context;Ljava/lang/String;)V", "c", "(Landroid/content/Context;)Ljava/lang/String;", "Ljava/lang/String;", "TAG", "sClientId", "Ljava/lang/Object;", "adgLock", "", "I", "getEXTRAS_KEY_CLIENT_ID_LEN", "()I", "EXTRAS_KEY_CLIENT_ID_LEN", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class yld {

    /* renamed from: b, reason: from kotlin metadata */
    public static String sClientId;
    public static final yld e = new yld();

    /* renamed from: a, reason: from kotlin metadata */
    public static final String TAG = "OpenIdHelper";

    /* renamed from: c, reason: from kotlin metadata */
    public static final Object adgLock = new Object();

    /* renamed from: d, reason: from kotlin metadata */
    public static final int EXTRAS_KEY_CLIENT_ID_LEN = 15;

    public final String a() throws NoSuchAlgorithmException {
        String str = new SimpleDateFormat("yyMMddHHmmssSSS", Locale.US).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "SimpleDateFormat(\"yyMMdd…Locale.US).format(Date())");
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        String strSubstring2 = strSubstring + g();
        int length = strSubstring2.length();
        int i = EXTRAS_KEY_CLIENT_ID_LEN;
        if (length < i) {
            String str2 = strSubstring2 + "123456789012345";
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring2 = str2.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        String strC = k9q.c(strSubstring2);
        Intrinsics.checkNotNullExpressionValue(strC, "idIOUtil.replaceNonHexChar(clientIdTemp)");
        return b(StringsKt.replace$default(strC, Consistents.CONTACT_DOS, strSubstring, false, 4, (Object) null));
    }

    public final String b(String clientId) {
        int length = clientId.length();
        if (length >= 29) {
            String strSubstring = clientId.substring(0, 29);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }
        StringBuilder sb = new StringBuilder(clientId);
        while (length < 29) {
            sb.append("0");
            length = sb.length();
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public final String c(Context appContext) {
        SharedPreferences sharedPreferences = appContext.getSharedPreferences("e3c9997fed83a974", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "appContext.getSharedPref…FO, Context.MODE_PRIVATE)");
        return sharedPreferences.getString("pref_net_okhttp_v2_clientId", null);
    }

    @Nullable
    public final String d(@NotNull Context appContext, @NotNull n2b logger) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(logger, "logger");
        if (TextUtils.isEmpty(sClientId)) {
            sClientId = e(appContext, logger);
        }
        return sClientId;
    }

    public final String e(Context appContext, n2b logger) throws NoSuchAlgorithmException {
        String strC = c(appContext);
        if (!TextUtils.isEmpty(strC)) {
            return strC;
        }
        String strA = a();
        n2b.b(logger, TAG, "自动生成ClientId：" + strA, null, null, 12, null);
        f(appContext, strA);
        return strA;
    }

    public final void f(Context appContext, String localId) {
        SharedPreferences sharedPreferences = appContext.getSharedPreferences("e3c9997fed83a974", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "appContext.getSharedPref…FO, Context.MODE_PRIVATE)");
        sharedPreferences.edit().putString("pref_net_okhttp_v2_clientId", localId).apply();
    }

    public final String g() {
        String strValueOf = String.valueOf(Math.abs(UUID.randomUUID().toString().hashCode()));
        if (strValueOf.length() < 9) {
            while (strValueOf.length() < 9) {
                strValueOf = strValueOf + "0";
            }
        }
        String strSubstring = strValueOf.substring(0, 9);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
