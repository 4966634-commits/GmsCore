package com.oplus.nearx.track.internal.autoevent;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.os.Build;
import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.g48;
import com.oplus.aiunit.vision.lw9;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.y4i;
import com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper;
import com.oplus.nearx.track.internal.utils.Logger;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/nearx/track/internal/autoevent/AppExitReasonHelper;", "", "<init>", "()V", "", "e", "()Z", "", "f", "", "c", "()J", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "", "b", "()Ljava/lang/String;", "Landroid/app/ActivityManager;", "Lkotlin/Lazy;", "d", "()Landroid/app/ActivityManager;", "manager", "Ljava/lang/String;", "lastSPSessionID", "J", "lastSPTime", "Landroid/app/ApplicationExitInfo;", "Landroid/app/ApplicationExitInfo;", "exitInfo", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class AppExitReasonHelper {

    /* renamed from: d, reason: from kotlin metadata */
    public static long lastSPTime;

    /* renamed from: e, reason: from kotlin metadata */
    public static ApplicationExitInfo exitInfo;
    public static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppExitReasonHelper.class), "manager", "getManager()Landroid/app/ActivityManager;"))};
    public static final AppExitReasonHelper f = new AppExitReasonHelper();

    /* renamed from: b, reason: from kotlin metadata */
    public static final Lazy manager = LazyKt.lazy(new Function0<ActivityManager>() { // from class: com.oplus.nearx.track.internal.autoevent.AppExitReasonHelper$manager$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final ActivityManager invoke() {
            Object objM4889constructorimpl;
            Object systemService;
            try {
                Result.Companion companion = Result.INSTANCE;
                systemService = pf8.m.c().getSystemService("activity");
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            objM4889constructorimpl = Result.m4889constructorimpl((ActivityManager) systemService);
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            return (ActivityManager) objM4889constructorimpl;
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    public static String lastSPSessionID = "";

    public final int a() {
        ApplicationExitInfo applicationExitInfo;
        ApplicationExitInfo applicationExitInfo2 = exitInfo;
        if ((applicationExitInfo2 != null ? applicationExitInfo2.getTimestamp() : 0L) <= lastSPTime || (applicationExitInfo = exitInfo) == null) {
            return 0;
        }
        return applicationExitInfo.getReason();
    }

    @Nullable
    public final String b() {
        byte[] processStateSummary;
        ApplicationExitInfo applicationExitInfo = exitInfo;
        if ((applicationExitInfo != null ? applicationExitInfo.getTimestamp() : 0L) <= lastSPTime) {
            Logger.j(upn.b(), "AppExitReasonHelper", "getExitSessionID spRecord " + lastSPSessionID + ' ', null, null, 12, null);
            return lastSPSessionID;
        }
        ApplicationExitInfo applicationExitInfo2 = exitInfo;
        if (applicationExitInfo2 == null || (processStateSummary = applicationExitInfo2.getProcessStateSummary()) == null) {
            processStateSummary = new byte[0];
        }
        String str = new String(processStateSummary, Charsets.UTF_8);
        Logger.j(upn.b(), "AppExitReasonHelper", "getExitSessionID systemRecord " + str + ' ', null, null, 12, null);
        return str;
    }

    public final long c() {
        ApplicationExitInfo applicationExitInfo = exitInfo;
        long timestamp = applicationExitInfo != null ? applicationExitInfo.getTimestamp() : 0L;
        if (timestamp > lastSPTime) {
            Logger.j(upn.b(), "AppExitReasonHelper", "getExitTime systemInfo " + timestamp + ' ', null, null, 12, null);
            return timestamp;
        }
        Logger.j(upn.b(), "AppExitReasonHelper", "getExitTime SPTime " + lastSPTime + ' ', null, null, 12, null);
        return lastSPTime;
    }

    public final ActivityManager d() {
        Lazy lazy = manager;
        KProperty kProperty = a[0];
        return (ActivityManager) lazy.getValue();
    }

    public final boolean e() {
        lastSPSessionID = SharePreferenceHelper.h().getString("$backgroundSessionId", "");
        lastSPTime = SharePreferenceHelper.h().getLong("$backgroundSessionTime", 0L);
        String str = lastSPSessionID;
        boolean z = (str == null || str.length() == 0 || lastSPTime == 0) ? false : true;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                ActivityManager activityManagerD = d();
                List historicalProcessExitReasons = activityManagerD != null ? activityManagerD.getHistoricalProcessExitReasons(pf8.m.c().getPackageName(), 0, 1) : null;
                List list = historicalProcessExitReasons;
                if (list != null && !list.isEmpty() && historicalProcessExitReasons.size() != 0) {
                    exitInfo = g48.a(historicalProcessExitReasons.get(0));
                }
            } catch (Exception e) {
                Logger.d(upn.b(), "AppExitReasonHelper", "isHaveExitEvent  exception:" + e, null, null, 12, null);
            }
        }
        Logger.j(upn.b(), "AppExitReasonHelper", "isHaveExitEvent  " + z + "  and exitInfo is " + exitInfo, null, null, 12, null);
        return z;
    }

    public final void f() {
        ActivityManager activityManagerD;
        lw9 lw9VarH = SharePreferenceHelper.h();
        y4i y4iVar = y4i.b;
        lw9VarH.c("$backgroundSessionId", y4iVar.a());
        SharePreferenceHelper.h().b("$backgroundSessionTime", SystemClock.uptimeMillis());
        if (Build.VERSION.SDK_INT >= 30 && (activityManagerD = d()) != null) {
            String strA = y4iVar.a();
            Charset charset = Charsets.UTF_8;
            if (strA == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = strA.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            activityManagerD.setProcessStateSummary(bytes);
        }
        Logger loggerB = upn.b();
        StringBuilder sb = new StringBuilder();
        sb.append("recordSessionIDAndTime ");
        String strA2 = y4iVar.a();
        Charset charset2 = Charsets.UTF_8;
        if (strA2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes2 = strA2.getBytes(charset2);
        Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
        sb.append(new String(bytes2, charset2));
        Logger.j(loggerB, "AppExitReasonHelper", sb.toString(), null, null, 12, null);
    }
}
