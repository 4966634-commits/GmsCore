package com.oplus.nearx.track.internal.utils;

import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.mm8;
import com.oplus.aiunit.vision.nim;
import com.oplus.aiunit.vision.od5;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.ts9;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u001f\u0018\u0000 \u00192\u00020\u0001:\u0001\u0015B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0010\"\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0010\"\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0013J?\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0010\"\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0013J?\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0010\"\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0013J?\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0010\"\u00020\u0001¢\u0006\u0004\b\u0017\u0010\u0013J?\u0010\u0018\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0010\"\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001e\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0010\"\u00020\u0001H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010!\u001a\u0004\u0018\u00010\u000e2\u0016\u0010 \u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0010\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010'R\u001b\u0010*\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010(\u001a\u0004\b)\u0010\u001aR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010#\u001a\u0004\b-\u0010'\"\u0004\b.\u0010\u0005¨\u0006/"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/Logger;", "", "", "enableLog", "<init>", "(Z)V", "Lcom/oplus/aiunit/vision/ts9;", "logHook", "", "n", "(Lcom/oplus/aiunit/vision/ts9;)V", "", "tag", "format", "", "throwable", "", "obj", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;[Ljava/lang/Object;)V", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "q", "c", "g", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)Ljava/lang/String;", "objs", "e", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "args", CmcdData.STREAMING_FORMAT_HLS, "([Ljava/lang/Object;)Ljava/lang/Throwable;", "Z", "isDebugByProp", "b", "isPrintLog", "()Z", "Lkotlin/Lazy;", "f", "cacheProcessFlag", "d", "Lcom/oplus/aiunit/vision/ts9;", "getEnableLog", "setEnableLog", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class Logger {
    public static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Logger.class), "cacheProcessFlag", "getCacheProcessFlag()Ljava/lang/String;"))};

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isDebugByProp;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isPrintLog;

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy cacheProcessFlag;

    /* renamed from: d, reason: from kotlin metadata */
    public ts9 logHook;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean enableLog;

    public Logger() {
        this(false, 1, null);
    }

    public static /* synthetic */ void b(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        logger.a(str, str2, th, objArr);
    }

    public static /* synthetic */ void d(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        logger.c(str, str2, th, objArr);
    }

    public static /* synthetic */ void j(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        logger.i(str, str2, th, objArr);
    }

    public static /* synthetic */ void l(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        logger.k(str, str2, th, objArr);
    }

    public static /* synthetic */ void p(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        logger.o(str, str2, th, objArr);
    }

    public static /* synthetic */ void r(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            objArr = new Object[0];
        }
        logger.q(str, str2, th, objArr);
    }

    public final void a(@NotNull String tag, @NotNull String format, @Nullable Throwable throwable, @NotNull Object... obj) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(format, "format");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        if (this.isPrintLog) {
            ts9 ts9Var = this.logHook;
            Boolean boolValueOf = ts9Var != null ? Boolean.valueOf(ts9Var.c(m(tag), format, throwable, Arrays.copyOf(obj, obj.length))) : null;
            if (boolValueOf == null || Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                Log.d(m(tag), e(format, Arrays.copyOf(obj, obj.length)), throwable);
            }
        }
    }

    public final void c(@NotNull String tag, @NotNull String format, @Nullable Throwable throwable, @NotNull Object... obj) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(format, "format");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        if (this.isPrintLog) {
            ts9 ts9Var = this.logHook;
            Boolean boolValueOf = ts9Var != null ? Boolean.valueOf(ts9Var.b(m(tag), format, throwable, Arrays.copyOf(obj, obj.length))) : null;
            if (boolValueOf == null || Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                Log.e(m(tag), e(format, Arrays.copyOf(obj, obj.length)), throwable);
            }
        }
    }

    public final String e(String format, Object... objs) {
        Throwable thH = h(Arrays.copyOf(objs, objs.length));
        if (thH != null) {
            objs = Arrays.copyOf(objs, objs.length - 1);
            Intrinsics.checkExpressionValueIsNotNull(objs, "Arrays.copyOf(obj, obj.size - 1)");
        }
        if (objs != null && objs.length != 0 && format != null) {
            try {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Locale locale = Locale.US;
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.US");
                Object[] objArrCopyOf = Arrays.copyOf(objs, objs.length);
                format = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(locale, format, *args)");
            } catch (Throwable unused) {
                format = "";
            }
        }
        String str = format != null ? format : "";
        if (thH == null) {
            return str;
        }
        return str + "  " + Log.getStackTraceString(thH);
    }

    public final String f() {
        Lazy lazy = this.cacheProcessFlag;
        KProperty kProperty = f[0];
        return (String) lazy.getValue();
    }

    public final String g() {
        return (pf8.m.h() && !ProcessUtil.d.g()) ? f() : "";
    }

    public final Throwable h(Object... args) {
        if (args == null || args.length == 0) {
            return null;
        }
        Object obj = args[args.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }

    public final void i(@NotNull String tag, @NotNull String format, @Nullable Throwable throwable, @NotNull Object... obj) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(format, "format");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        if (this.isPrintLog) {
            ts9 ts9Var = this.logHook;
            Boolean boolValueOf = ts9Var != null ? Boolean.valueOf(ts9Var.a(m(tag), format, throwable, Arrays.copyOf(obj, obj.length))) : null;
            if (boolValueOf == null || Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                Log.i(m(tag), e(format, Arrays.copyOf(obj, obj.length)), throwable);
            }
        }
    }

    public final void k(@NotNull String tag, @NotNull String format, @Nullable Throwable throwable, @NotNull Object... obj) {
        String str;
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(format, "format");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        if (this.isPrintLog) {
            if (tag.length() == 0) {
                str = "Track.Core" + g();
            } else {
                str = "Track.Core." + tag + g();
            }
            ts9 ts9Var = this.logHook;
            Boolean boolValueOf = ts9Var != null ? Boolean.valueOf(ts9Var.c(str, format, throwable, Arrays.copyOf(obj, obj.length))) : null;
            if (boolValueOf == null || Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                Log.d(str, e(format, Arrays.copyOf(obj, obj.length)), throwable);
            }
            mm8.b().e(str, e(format, Arrays.copyOf(obj, obj.length)));
        }
    }

    public final String m(String tag) {
        if (tag == null || tag.length() == 0) {
            return "Track" + g();
        }
        return "Track." + tag + g();
    }

    public final void n(@NotNull ts9 logHook) {
        Intrinsics.checkParameterIsNotNull(logHook, "logHook");
        this.logHook = logHook;
    }

    public final void o(@NotNull String tag, @NotNull String format, @Nullable Throwable throwable, @NotNull Object... obj) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(format, "format");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        if (this.isPrintLog) {
            ts9 ts9Var = this.logHook;
            Boolean boolValueOf = ts9Var != null ? Boolean.valueOf(ts9Var.e(m(tag), format, throwable, Arrays.copyOf(obj, obj.length))) : null;
            if (boolValueOf == null || Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                Log.v(m(tag), e(format, Arrays.copyOf(obj, obj.length)), throwable);
            }
        }
    }

    public final void q(@NotNull String tag, @NotNull String format, @Nullable Throwable throwable, @NotNull Object... obj) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(format, "format");
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        if (this.isPrintLog) {
            ts9 ts9Var = this.logHook;
            Boolean boolValueOf = ts9Var != null ? Boolean.valueOf(ts9Var.d(m(tag), format, throwable, Arrays.copyOf(obj, obj.length))) : null;
            if (boolValueOf == null || Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                Log.w(m(tag), e(format, Arrays.copyOf(obj, obj.length)), throwable);
            }
        }
    }

    public Logger(boolean z) {
        this.enableLog = z;
        boolean zD = nim.b.d("persist.sys.assert.panic", false);
        this.isDebugByProp = zD;
        this.isPrintLog = this.enableLog || zD;
        this.cacheProcessFlag = LazyKt.lazy(new Function0<String>() { // from class: com.oplus.nearx.track.internal.utils.Logger$cacheProcessFlag$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return AbstractJsonLexerKt.BEGIN_LIST + ProcessUtil.d.b() + AbstractJsonLexerKt.END_LIST;
            }
        });
        this.logHook = od5.INSTANCE.a();
    }

    public /* synthetic */ Logger(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
