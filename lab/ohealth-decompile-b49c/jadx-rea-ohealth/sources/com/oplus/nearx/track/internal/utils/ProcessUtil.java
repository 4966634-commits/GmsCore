package com.oplus.nearx.track.internal.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.y85;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0011\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0006R\u001b\u0010\u0010\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/ProcessUtil;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "d", "f", "", "Lkotlin/Lazy;", "g", "()Z", "isMainProcess", "Ljava/lang/String;", "sProcessName", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class ProcessUtil {
    public static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ProcessUtil.class), "isMainProcess", "isMainProcess()Z"))};
    public static final ProcessUtil d = new ProcessUtil();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy isMainProcess = LazyKt.lazy(new Function0<Boolean>() { // from class: com.oplus.nearx.track.internal.utils.ProcessUtil$isMainProcess$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return Intrinsics.areEqual(pf8.m.c().getPackageName(), ProcessUtil.d.c());
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    public static volatile String sProcessName = "";

    public final String a() {
        int iMyPid;
        Object systemService;
        pf8 pf8Var = pf8.m;
        String processName = pf8Var.c().getPackageName();
        try {
            Result.Companion companion = Result.INSTANCE;
            iMyPid = Process.myPid();
            systemService = pf8Var.c().getSystemService("activity");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) systemService).getRunningAppProcesses().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next.pid == iMyPid) {
                processName = next.processName;
                break;
            }
        }
        Result.m4889constructorimpl(Unit.INSTANCE);
        Intrinsics.checkExpressionValueIsNotNull(processName, "processName");
        return processName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final String b() {
        String strC = c();
        try {
            Result.Companion companion = Result.INSTANCE;
            int iA = y85.a(Integer.valueOf(StringsKt.indexOf$default((CharSequence) strC, ":", 0, false, 6, (Object) null)));
            if (iA <= 0) {
                return strC;
            }
            int i = iA + 1;
            if (strC == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = strC.substring(i);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
            return new Regex(":").replace(strSubstring, "_");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            if (!Result.m4895isFailureimpl(objM4889constructorimpl)) {
                strC = objM4889constructorimpl;
            }
            return strC;
        }
    }

    @NotNull
    public final String c() {
        if (!TextUtils.isEmpty(sProcessName)) {
            return sProcessName;
        }
        String strE = e();
        if (strE == null) {
            strE = "";
        }
        sProcessName = strE;
        if (TextUtils.isEmpty(sProcessName)) {
            sProcessName = d();
        }
        if (TextUtils.isEmpty(sProcessName)) {
            sProcessName = f();
        }
        if (TextUtils.isEmpty(sProcessName)) {
            String strA = a();
            Logger.b(upn.b(), "TrackExt", "get ProcessName by runningAppProcesses is " + strA, null, null, 12, null);
            sProcessName = strA;
        }
        return sProcessName;
    }

    public final String d() {
        Object objInvoke;
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            Intrinsics.checkExpressionValueIsNotNull(declaredMethod, "declaredMethod");
            declaredMethod.setAccessible(true);
            objInvoke = declaredMethod.invoke(null, null);
        } catch (Throwable unused) {
        }
        String str = objInvoke instanceof String ? (String) objInvoke : "";
        if (str.length() == 0) {
            Logger.b(upn.b(), "TrackExt", "ProcessName get by Cmd is " + str, null, null, 12, null);
        }
        return str;
    }

    public final String e() {
        String processName = Application.getProcessName();
        if (processName == null) {
            return null;
        }
        Logger.b(upn.b(), "TrackExt", "ProcessName get by Application is " + processName, null, null, 12, null);
        return processName;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String f() throws Throwable {
        Throwable th;
        String line;
        String str = "";
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/" + String.valueOf(Process.myPid()) + "/cmdline"));
            try {
                try {
                    line = bufferedReader2.readLine();
                    Intrinsics.checkExpressionValueIsNotNull(line, "br.readLine()");
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader == null) {
                        throw th;
                    }
                    try {
                        bufferedReader.close();
                        throw th;
                    } catch (Exception unused) {
                        throw th;
                    }
                }
            } catch (Exception unused2) {
            }
            try {
                if (!TextUtils.isEmpty(line)) {
                    int length = line.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = line.charAt(!z ? i : length) <= ' ';
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i++;
                        } else {
                            z = true;
                        }
                    }
                    line = line.subSequence(i, length + 1).toString();
                }
                try {
                    bufferedReader2.close();
                } catch (Exception unused3) {
                }
            } catch (Exception unused4) {
                str = line;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused5) {
                    }
                }
                line = str;
                if (line.length() == 0) {
                }
                return line;
            }
        } catch (Exception unused6) {
        } catch (Throwable th3) {
            th = th3;
        }
        if (line.length() == 0) {
            Logger.b(upn.b(), "TrackExt", "ProcessName get by Cmd is " + line, null, null, 12, null);
        }
        return line;
    }

    public final boolean g() {
        Lazy lazy = isMainProcess;
        KProperty kProperty = a[0];
        return ((Boolean) lazy.getValue()).booleanValue();
    }
}
