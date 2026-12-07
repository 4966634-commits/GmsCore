package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.core.content.pm.PackageInfoCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/c43;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "", "errCode", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "", Constants.KEY_WEB_URL, "b", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/app/Activity;", "activity", "uid", "", "e", "(Landroid/app/Activity;Ljava/lang/String;)V", CmcdData.STREAMING_FORMAT_HLS, "f", "d", "packageName", "c", "(Ljava/lang/String;)I", "activityId", "g", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCervicalVertebraUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CervicalVertebraUtil.kt\ncom/heytap/health/cervical_vertebra/util/CervicalVertebraUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n1#2:105\n*E\n"})
/* loaded from: classes8.dex */
public final class c43 {

    @NotNull
    public static final c43 a = new c43();

    public final int a(int errCode) {
        if (errCode == 1) {
            return com.heytap.health.cervical_vertebra.R$string.cervical_vertebra_err_msg_install;
        }
        if (errCode == 2) {
            return com.heytap.health.cervical_vertebra.R$string.cervical_vertebra_err_msg_support;
        }
        if (errCode == 3) {
            return com.heytap.health.cervical_vertebra.R$string.cervical_vertebra_err_msg_ota_update;
        }
        if (errCode == 4) {
            return com.heytap.health.cervical_vertebra.R$string.cervical_vertebra_err_msg_wearing;
        }
        l33.INSTANCE.a("undefine cervical vertebra error code");
        return com.heytap.health.cervical_vertebra.R$string.cervical_vertebra_err_msg_support;
    }

    @Nullable
    public final String b(@Nullable String url) {
        if (url == null) {
            return null;
        }
        String strSubstring = url.substring(StringsKt.lastIndexOf$default((CharSequence) url, "/", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final int c(String packageName) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            packageInfo = jf8.a().getPackageManager().getPackageInfo(packageName, 1);
        } catch (PackageManager.NameNotFoundException e) {
            f2b.h("CervicalVertebraUtil", "getHeadsetVersionCode not this package", e);
            packageInfo = null;
        }
        if (packageInfo != null) {
            return (int) PackageInfoCompat.getLongVersionCode(packageInfo);
        }
        return 0;
    }

    public final void d(@NotNull Activity activity, @NotNull String uid) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uid, "uid");
        g(activity, uid, "health_exercise");
    }

    public final void e(@NotNull Activity activity, @NotNull String uid) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uid, "uid");
        g(activity, uid, "health");
    }

    public final void f(@NotNull Activity activity, @NotNull String uid) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uid, "uid");
        g(activity, uid, "health_mobility");
    }

    public final void g(Activity activity, String uid, String activityId) {
        Object objM4889constructorimpl;
        Intent intent = new Intent("com.oplus.melody.ACTION_FUN_PAGE");
        intent.setPackage("com.oplus.melody");
        intent.putExtra("activity_id", activityId);
        intent.putExtra("device_id", uid);
        intent.putExtra("route_from", "health");
        try {
            Result.Companion companion = Result.INSTANCE;
            activity.startActivity(intent);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.h("CervicalVertebraUtil", "launch melody page failed", thM4892exceptionOrNullimpl);
        }
    }

    public final void h(@NotNull Activity activity, @NotNull String uid) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uid, "uid");
        g(activity, uid, "health_settings");
    }

    public final boolean i() {
        String str;
        Intent intentB = com.heytap.health.rpc.host.c.INSTANCE.b(1);
        if (intentB != null && (str = intentB.getPackage()) != null) {
            boolean zB = ml0.b(jf8.a(), str);
            int i = (Build.VERSION.SDK_INT < 30 || !xim.x()) ? 4003000 : 4003001;
            if (zB && c(str) >= i) {
                return true;
            }
        }
        return false;
    }
}
