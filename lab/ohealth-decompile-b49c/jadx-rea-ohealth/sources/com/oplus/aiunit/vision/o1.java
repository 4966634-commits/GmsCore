package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u000fJ'\u0010\u0018\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001a\u0010\u000fJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001b\u0010\u000fJ\u000f\u0010\u001c\u001a\u00020\bH\u0001¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\bH\u0001¢\u0006\u0004\b\u001d\u0010\u0003R\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\"\u0010%\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b'\u0010\"R$\u0010*\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b)\u0010\"R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 \u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/o1;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "debug", "", "g", "(Landroid/content/Context;Z)V", "", "tag", NotificationCompat.CATEGORY_MESSAGE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function0;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "f", "n", "c", "", "throwable", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "j", "k", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "BIZ_TAG", "Z", "e", "()Z", "setDebugMode", "(Z)V", "debugMode", "<set-?>", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isLogOn", CmcdData.STREAMING_FORMAT_HLS, "isDebugging", "isInitialized", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class o1 {

    @NotNull
    public static final o1 a = new o1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static String BIZ_TAG = "";

    /* renamed from: c, reason: from kotlin metadata */
    public static volatile boolean debugMode;

    /* renamed from: d, reason: from kotlin metadata */
    public static volatile boolean isLogOn;

    /* renamed from: e, reason: from kotlin metadata */
    public static volatile boolean isDebugging;

    /* renamed from: f, reason: from kotlin metadata */
    public static volatile boolean isInitialized;

    @JvmStatic
    public static final void a(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (debugMode || isDebugging) {
            Log.d(BIZ_TAG + Soundex.SILENT_MARKER + tag, msg);
        }
    }

    @JvmStatic
    public static final void b(@NotNull String tag, @NotNull Function0<String> msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        o1 o1Var = a;
        if (o1Var.e() || o1Var.h()) {
            j(tag, msg.invoke());
        }
    }

    @JvmStatic
    public static final void c(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.e(BIZ_TAG + Soundex.SILENT_MARKER + tag, msg);
    }

    @JvmStatic
    public static final void d(@NotNull String tag, @NotNull String msg, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Log.e(BIZ_TAG + Soundex.SILENT_MARKER + tag, msg, throwable);
    }

    @JvmStatic
    public static final void f(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isLogOn || debugMode) {
            Log.i(BIZ_TAG + Soundex.SILENT_MARKER + tag, msg);
        }
    }

    @JvmStatic
    public static final void g(@NotNull Context context, boolean debug) {
        String string;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInitialized) {
            return;
        }
        String str = context.getApplicationInfo().packageName;
        Intrinsics.checkNotNull(str);
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
        if (iLastIndexOf$default <= 0 || (i = iLastIndexOf$default + 1) >= str.length()) {
            string = "AIUnit-SDK";
        } else {
            StringBuilder sb = new StringBuilder("AIUnit-SDK(");
            String strSubstring = str.substring(i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append(')');
            string = sb.toString();
        }
        BIZ_TAG = string;
        debugMode = debug;
        l();
        m();
        isInitialized = true;
    }

    @JvmStatic
    public static final void j(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.d(BIZ_TAG + Soundex.SILENT_MARKER + tag, msg);
    }

    @JvmStatic
    public static final void k(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.i(BIZ_TAG + Soundex.SILENT_MARKER + tag, msg);
    }

    @JvmStatic
    public static final void l() {
        isDebugging = Log.isLoggable("AIUnit", 3);
        k(BIZ_TAG, "refreshDebugSwitch: isDebugging = " + isDebugging);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0065 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x0006, B:5:0x0056, B:7:0x0061, B:10:0x0068, B:9:0x0065), top: B:18:0x0006 }] */
    @JvmStatic
    @SuppressLint({"PrivateApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Method method = cls.getMethod("getBoolean", String.class, Boolean.TYPE);
            Boolean bool = Boolean.FALSE;
            Object objInvoke = method.invoke(cls, "persist.sys.assert.panic", bool);
            Object objInvoke2 = method.invoke(cls, "persist.sys.assert.enable", bool);
            k(BIZ_TAG, "refreshLogSwitch: qeOff = " + objInvoke + ", qeOffMtk = " + objInvoke2);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) objInvoke).booleanValue()) {
                Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) objInvoke2).booleanValue() || isDebugging) {
                    isLogOn = true;
                }
                k(BIZ_TAG, "refreshLogSwitch: isLogOn = " + isLogOn);
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Log.e(BIZ_TAG, "refreshLogSwitch exception", thM4892exceptionOrNullimpl);
        }
    }

    @JvmStatic
    public static final void n(@NotNull String tag, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.w(BIZ_TAG + Soundex.SILENT_MARKER + tag, msg);
    }

    public final boolean e() {
        return debugMode;
    }

    public final boolean h() {
        return isDebugging;
    }

    public final boolean i() {
        return isLogOn;
    }
}
