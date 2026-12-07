package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.olc.OlcManager;
import com.customer.feedback.sdk.util.LogUtil;
import com.oplus.os.OplusBuild;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class v7q {
    @JvmStatic
    public static final void a(Bundle bundle) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            LogUtil.d("LogKitUtil", Intrinsics.stringPlus("sendEvent result:", Integer.valueOf(OlcManager.sendEvent(bundle))));
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            LogUtil.e("LogKitUtil", Intrinsics.stringPlus("sendEvent error:", thM4892exceptionOrNullimpl.getMessage()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    @JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean b() {
        boolean z;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        boolean z2 = false;
        try {
            Result.Companion companion = Result.INSTANCE;
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        if (OplusBuild.VERSION.SDK_VERSION < 33) {
            LogUtil.d("LogKitUtil", "canSendToLogKit: isBelow 14.1");
            return false;
        }
        if (ol0.d.n()) {
            LogUtil.d("LogKitUtil", "canSendToLogKit: isExpVersion");
            return false;
        }
        boolean z3 = z6q.D;
        try {
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            z = z3;
            th = th2;
            Result.Companion companion2 = Result.INSTANCE;
            boolean z4 = z;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            z3 = z4;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl == null) {
            }
            LogUtil.d("LogKitUtil", Intrinsics.stringPlus("canSendToLogKit: ", Boolean.valueOf(z2)));
            return z2;
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            LogUtil.e("LogKitUtil", Intrinsics.stringPlus("sendEvent error:", thM4892exceptionOrNullimpl.getMessage()));
        } else {
            z2 = z3;
        }
        LogUtil.d("LogKitUtil", Intrinsics.stringPlus("canSendToLogKit: ", Boolean.valueOf(z2)));
        return z2;
    }
}
