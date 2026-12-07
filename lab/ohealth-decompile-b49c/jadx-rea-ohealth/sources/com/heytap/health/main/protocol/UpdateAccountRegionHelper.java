package com.heytap.health.main.protocol;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.international.R;
import com.heytap.health.main.protocol.UpdateAccountRegionHelper;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lz5;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.n56;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.uy6;
import com.oplus.aiunit.vision.x1e;
import com.oplus.aiunit.vision.xs9;
import com.oplus.aiunit.vision.zb2;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00022\u00020\u0001:\u0004\u0003\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/main/protocol/UpdateAccountRegionHelper;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "QueryResult", "b", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class UpdateAccountRegionHelper {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u000bJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0014\u0010#\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010$\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0014\u0010%\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010&\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0014\u0010(\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/heytap/health/main/protocol/UpdateAccountRegionHelper$Companion;", "", "<init>", "()V", "", "o", "r", CmcdData.STREAMING_FORMAT_SS, "Landroid/app/Activity;", "activity", ExifInterface.LONGITUDE_EAST, "(Landroid/app/Activity;)V", "n", CmcdData.OBJECT_TYPE_MANIFEST, "H", "", "isSuccess", "w", "(Z)V", "", "millis", "", "pattern", "u", "(JLjava/lang/String;)Ljava/lang/String;", "days", "t", "(J)J", "x", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "SP_NAME", "Ljava/lang/String;", "KEY_LOGIN_BTN_CLICK", "KEY_NOT_PROCESS_CLICK", "KEY_SEE_MORE_CLICK", "KEY_NO_ACCOUNT_CLICK", "KEY_LOGIN_UER_CLICK", "KEY_RECORD_ERROR", "KEY_REGION_CHANGE_REUPLOAD", "", "SYNC_FLAG_SWITCH", "I", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a<T> implements a04 {
            public static final a<T> i = new a<>();

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(CommonBackBean result) {
                Intrinsics.checkNotNullParameter(result, "result");
                f2b.c("UpdateAccountHelper", "reSetUserDataSyncStatus " + result);
                if (result.getErrorCode() == 0) {
                    UpdateAccountRegionHelper.INSTANCE.H();
                }
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class b<T> implements a04 {
            public static final b<T> i = new b<>();

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(CommonBackBean result) {
                Intrinsics.checkNotNullParameter(result, "result");
                f2b.c("UpdateAccountHelper", "changeCloudFlagForRegionChange reSetUserDataSyncStatus " + result);
                if (result.getErrorCode() == 0) {
                    hnh.m("APP_UPDATE_ACCOUNT_REGION").D("region_change_reupload" + bm.a().getSsoid(), true);
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004¨\u0006\f"}, d2 = {"com/heytap/health/main/protocol/UpdateAccountRegionHelper$Companion$c", "Lcom/oplus/aiunit/vision/xs9;", "", "Q6", "()V", "onLogout", "M5", "", NotificationCompat.CATEGORY_MESSAGE, "G1", "(Ljava/lang/String;)V", "n5", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c implements xs9 {
            public static final void c() {
                UpdateAccountRegionHelper.INSTANCE.r();
            }

            public static final void d() {
                UpdateAccountRegionHelper.INSTANCE.s();
            }

            @Override // com.oplus.aiunit.vision.xs9
            public void G1(String msg) {
                f2b.c("UpdateAccountHelper", "onLoginFailed " + msg);
            }

            @Override // com.oplus.aiunit.vision.xs9
            public void M5() {
                f2b.c("UpdateAccountHelper", "onLoginCancel");
            }

            @Override // com.oplus.aiunit.vision.xs9
            public void Q6() {
                f2b.c("UpdateAccountHelper", "onLoginSuccess");
            }

            @Override // com.oplus.aiunit.vision.xs9
            public void n5() {
                f2b.c("UpdateAccountHelper", "onAccountLogin");
                ThreadUtils.doInBackground("AccountReg", new Runnable() { // from class: com.oplus.aiunit.vision.k2o
                    @Override // java.lang.Runnable
                    public final void run() {
                        UpdateAccountRegionHelper.Companion.c.c();
                    }
                }, 400L);
                ThreadUtils.doInBackground("RegionChange", new Runnable() { // from class: com.oplus.aiunit.vision.l2o
                    @Override // java.lang.Runnable
                    public final void run() {
                        UpdateAccountRegionHelper.Companion.c.d();
                    }
                }, 400L);
            }

            @Override // com.oplus.aiunit.vision.xs9
            public void onLogout() {
                f2b.c("UpdateAccountHelper", "onLogout");
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void B(hnh hnhVar, DialogInterface dialogInterface, int i) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("UpdateAccountHelper", "showNoLoginDialog() called with: dialog = " + dialogInterface + ", which = " + i);
            hnhVar.A("not_process_click", jCurrentTimeMillis);
        }

        public static final void C(hnh hnhVar, DialogInterface dialogInterface, int i) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("UpdateAccountHelper", "showDialog() called with: dialog = " + dialogInterface + ", which = " + i);
            hnhVar.A("no_account_click", jCurrentTimeMillis);
        }

        public static final void D(hnh hnhVar, Activity activity, DialogInterface dialogInterface, int i) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("UpdateAccountHelper", "showDialog() called with: dialog = " + dialogInterface + ", which = " + i);
            hnhVar.A("login_btn_click", jCurrentTimeMillis);
            bm.a().l(activity, IAccount.HealthBrand.OPPO);
        }

        public static final void F(Activity activity) {
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            UpdateAccountRegionHelper.INSTANCE.x(activity);
        }

        public static final void G(Activity activity) {
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            UpdateAccountRegionHelper.INSTANCE.A(activity);
        }

        public static final void p() {
            UpdateAccountRegionHelper.INSTANCE.r();
        }

        public static final void q() {
            UpdateAccountRegionHelper.INSTANCE.s();
        }

        public static /* synthetic */ String v(Companion companion, long j, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "yyyy-MM-dd HH:mm:ss";
            }
            return companion.u(j, str);
        }

        public static final void y(hnh hnhVar, DialogInterface dialogInterface, int i) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("UpdateAccountHelper", "showLoginDialog() called with: dialog = " + dialogInterface + ", which = " + i);
            hnhVar.A("login_user_click", jCurrentTimeMillis);
        }

        public static final void z(hnh hnhVar, Activity activity, DialogInterface dialogInterface, int i) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("UpdateAccountHelper", "showLoginDialog() called with: dialog = " + dialogInterface + ", which = " + i);
            hnhVar.A("login_user_click", jCurrentTimeMillis);
            bm.a().j(activity);
        }

        public final void A(final Activity activity) {
            f2b.o("UpdateAccountHelper", "showNoLoginDialog");
            String string = activity.getString(R.string.app_see_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = activity.getString(R.string.app_update_region_tips_us);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new a(activity), iIndexOf$default, string.length() + iIndexOf$default, 33);
            final hnh hnhVarM = hnh.m("APP_UPDATE_ACCOUNT_REGION");
            TextView textView = (TextView) new HealthAlertDialogBuilder(activity).setTitle(R.string.app_update_region_title_us).setMessage(spannableStringBuilder).f0(80).setPositiveButton(R.string.app_not_process_yet, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.h2o
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    UpdateAccountRegionHelper.Companion.B(hnhVarM, dialogInterface, i);
                }
            }).setNegativeButton(R.string.app_no_account, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.i2o
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    UpdateAccountRegionHelper.Companion.C(hnhVarM, dialogInterface, i);
                }
            }).W(R.string.app_update_account_region, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.j2o
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    UpdateAccountRegionHelper.Companion.D(hnhVarM, activity, dialogInterface, i);
                }
            }, false).setCancelable(false).show().findViewById(android.R.id.message);
            if (textView != null) {
                textView.setClickable(true);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }

        @JvmStatic
        public final void E(@NotNull final Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            RegionUtils.AccountRegion accountRegionB = nl0.b(activity);
            boolean zIsLogin = bm.a().isLogin();
            n56 n56VarC = lz5.c();
            f2b.c("UpdateAccountHelper", "showUpdateDialogIfNeed region is " + accountRegionB + ", login is " + zIsLogin + ", deviceType is " + n56VarC);
            if (accountRegionB != RegionUtils.AccountRegion.US) {
                return;
            }
            hnh hnhVarM = hnh.m("APP_UPDATE_ACCOUNT_REGION");
            if (!zIsLogin) {
                if (Intrinsics.areEqual(n56VarC, n56.f.c)) {
                    long jR = hnhVarM.r("login_btn_click", -1L);
                    if (System.currentTimeMillis() - jR < t(7L) && jR > 0) {
                        f2b.o("UpdateAccountHelper", "showUpdateDialogIfNeed KEY_LOGIN_CLICK trigger");
                        return;
                    }
                    long jR2 = hnhVarM.r("see_more_click", -1L);
                    if (System.currentTimeMillis() - jR2 < t(7L) && jR2 > 0) {
                        f2b.o("UpdateAccountHelper", "showUpdateDialogIfNeed KEY_SEE_MORE_CLICK trigger");
                        return;
                    }
                    long jR3 = hnhVarM.r("no_account_click", -1L);
                    if (System.currentTimeMillis() - jR3 < t(120L) && jR3 > 0) {
                        f2b.o("UpdateAccountHelper", "KEY_NO_ACCOUNT_CLICK trigger");
                        return;
                    } else {
                        f2b.o("UpdateAccountHelper", "Not OppoDevice trigger");
                        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.e2o
                            @Override // java.lang.Runnable
                            public final void run() {
                                UpdateAccountRegionHelper.Companion.G(activity);
                            }
                        });
                        return;
                    }
                }
                return;
            }
            IAccount.HealthBrand healthBrandX = bm.a().x();
            Intrinsics.checkNotNullExpressionValue(healthBrandX, "currentBrand(...)");
            if (healthBrandX == IAccount.HealthBrand.ONEPLUS) {
                f2b.o("UpdateAccountHelper", "showUpdateDialogIfNeed ONEPLUS brand trigger");
                return;
            }
            long jR4 = hnhVarM.r("login_user_click", -1L);
            long jT = t(3L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jR4;
            f2b.c("UpdateAccountHelper", "showUpdateDialogIfNeed current " + v(this, jCurrentTimeMillis, null, 2, null) + ", last " + v(this, jR4, null, 2, null) + ", interval " + jT + ", diff " + jCurrentTimeMillis2);
            if (jCurrentTimeMillis2 >= jT || jR4 <= 0) {
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.d2o
                    @Override // java.lang.Runnable
                    public final void run() {
                        UpdateAccountRegionHelper.Companion.F(activity);
                    }
                });
            } else {
                f2b.o("UpdateAccountHelper", "showUpdateDialogIfNeed KEY_LOGIN_CLICK trigger");
            }
        }

        public final void H() {
            f2b.c("UpdateAccountHelper", "updateUserRegisterCountrySyncFlag() called");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("UpdateReg")), null, null, new UpdateAccountRegionHelper$Companion$updateUserRegisterCountrySyncFlag$1(null), 3, null);
        }

        @SuppressLint({"CheckResult"})
        public final void m() {
            f2b.c("UpdateAccountHelper", "changeCloudFlag");
            SportHealthDataAPI.getInstance().reSetUserDataSyncStatus(bm.a().getSsoid()).D0(mqh.d()).d(a.i);
        }

        @SuppressLint({"CheckResult"})
        public final void n() {
            f2b.c("UpdateAccountHelper", "changeCloudFlagForRegionChange");
            SportHealthDataAPI.getInstance().reSetUserDataSyncStatus(bm.a().getSsoid()).D0(mqh.d()).d(b.i);
        }

        @JvmStatic
        public final void o() {
            f2b.o("UpdateAccountHelper", "checkCloudSwitchRegionFlag");
            ThreadUtils.doInBackground("AccountReg", new Runnable() { // from class: com.oplus.aiunit.vision.b2o
                @Override // java.lang.Runnable
                public final void run() {
                    UpdateAccountRegionHelper.Companion.p();
                }
            }, 100L);
            ThreadUtils.doInBackground("RegionChange", new Runnable() { // from class: com.oplus.aiunit.vision.c2o
                @Override // java.lang.Runnable
                public final void run() {
                    UpdateAccountRegionHelper.Companion.q();
                }
            }, 100L);
            bm.a().w(new c());
        }

        public final void r() {
            String ssoid = bm.a().getSsoid();
            RegionUtils.AccountRegion accountRegionB = nl0.b(jf8.a());
            IAccount.HealthBrand healthBrandX = bm.a().x();
            Intrinsics.checkNotNullExpressionValue(healthBrandX, "currentBrand(...)");
            f2b.c("UpdateAccountHelper", "checkCloudSwitchRegionFlagOnLogin region is " + accountRegionB + ", brand = " + healthBrandX + ", ssoid = " + ssoid);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("UpdateReg")), null, null, new UpdateAccountRegionHelper$Companion$checkCloudSwitchRegionFlagOnLogin$1(ssoid, null), 3, null);
        }

        public final void s() {
            String ssoid = bm.a().getSsoid();
            String strA = nl0.a(jf8.a());
            boolean zD = RegionUtils.d(strA);
            boolean zG = hnh.m("APP_UPDATE_ACCOUNT_REGION").g("region_change_reupload" + ssoid);
            f2b.c("UpdateAccountHelper", "checkRegionChangedCountryOnLogin country " + strA + ", isRegionChanged " + zD + ", alreadyReuploaded " + zG + ", ssoid " + ssoid);
            if (!zD || zG) {
                return;
            }
            n();
        }

        public final long t(long days) {
            long j = 60;
            return days * 24 * j * j * 1000;
        }

        public final String u(long millis, String pattern) {
            try {
                String str = new SimpleDateFormat(pattern, Locale.getDefault()).format(new Date(millis));
                Intrinsics.checkNotNull(str);
                return str;
            } catch (Exception unused) {
                return "";
            }
        }

        public final void w(boolean isSuccess) {
            String ssoid = bm.a().getSsoid();
            f2b.c("UpdateAccountHelper", "recordError() called with: isSuccess = " + isSuccess + ", ssoid " + ssoid);
            if (isSuccess) {
                return;
            }
            hnh.m("APP_UPDATE_ACCOUNT_REGION").D("record_error" + ssoid, true);
        }

        public final void x(final Activity activity) {
            f2b.o("UpdateAccountHelper", "showLoginDialog");
            String string = activity.getString(R.string.app_see_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = activity.getString(R.string.app_update_region_login_tips_us);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String strV = bm.a().v();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string2, Arrays.copyOf(new Object[]{strV, string}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new a(activity), iIndexOf$default, string.length() + iIndexOf$default, 33);
            final hnh hnhVarM = hnh.m("APP_UPDATE_ACCOUNT_REGION");
            TextView textView = (TextView) new HealthAlertDialogBuilder(activity).setTitle(R.string.app_update_region_title_us).setMessage(spannableStringBuilder).f0(80).setPositiveButton(R.string.app_not_process_yet, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.f2o
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    UpdateAccountRegionHelper.Companion.y(hnhVarM, dialogInterface, i);
                }
            }).W(R.string.app_update_account_region, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.g2o
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    UpdateAccountRegionHelper.Companion.z(hnhVarM, activity, dialogInterface, i);
                }
            }, false).setCancelable(false).show().findViewById(android.R.id.message);
            if (textView != null) {
                textView.setClickable(true);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }

        public Companion() {
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/main/protocol/UpdateAccountRegionHelper$QueryResult;", "", "sourceCountry", "", "syncFlag", "", "<init>", "(Ljava/lang/String;I)V", "getSourceCountry", "()Ljava/lang/String;", "getSyncFlag", "()I", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryResult {

        @NotNull
        private final String sourceCountry;
        private final int syncFlag;

        public QueryResult(@NotNull String sourceCountry, int i) {
            Intrinsics.checkNotNullParameter(sourceCountry, "sourceCountry");
            this.sourceCountry = sourceCountry;
            this.syncFlag = i;
        }

        public static /* synthetic */ QueryResult copy$default(QueryResult queryResult, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = queryResult.sourceCountry;
            }
            if ((i2 & 2) != 0) {
                i = queryResult.syncFlag;
            }
            return queryResult.copy(str, i);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getSourceCountry() {
            return this.sourceCountry;
        }

        /* renamed from: component2, reason: from getter */
        public final int getSyncFlag() {
            return this.syncFlag;
        }

        @NotNull
        public final QueryResult copy(@NotNull String sourceCountry, int syncFlag) {
            Intrinsics.checkNotNullParameter(sourceCountry, "sourceCountry");
            return new QueryResult(sourceCountry, syncFlag);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryResult)) {
                return false;
            }
            QueryResult queryResult = (QueryResult) other;
            return Intrinsics.areEqual(this.sourceCountry, queryResult.sourceCountry) && this.syncFlag == queryResult.syncFlag;
        }

        @NotNull
        public final String getSourceCountry() {
            return this.sourceCountry;
        }

        public final int getSyncFlag() {
            return this.syncFlag;
        }

        public int hashCode() {
            return (this.sourceCountry.hashCode() * 31) + Integer.hashCode(this.syncFlag);
        }

        @NotNull
        public String toString() {
            return "QueryResult(sourceCountry=" + this.sourceCountry + ", syncFlag=" + this.syncFlag + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/main/protocol/UpdateAccountRegionHelper$a;", "Landroid/text/style/ClickableSpan;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUpdateAccountRegionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateAccountRegionHelper.kt\ncom/heytap/health/main/protocol/UpdateAccountRegionHelper$CollectPersonalInfoSpan\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,469:1\n29#2:470\n*S KotlinDebug\n*F\n+ 1 UpdateAccountRegionHelper.kt\ncom/heytap/health/main/protocol/UpdateAccountRegionHelper$CollectPersonalInfoSpan\n*L\n442#1:470\n*E\n"})
    public static final class a extends ClickableSpan {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Activity activity;

        public a(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.activity = activity;
        }

        @Override // android.text.style.ClickableSpan
        @SuppressLint({"UnsafeImplicitIntentLaunch"})
        public void onClick(@NotNull View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            f2b.o("UpdateAccountHelper", "see more click");
            if (bm.a().isLogin()) {
                hnh.m("APP_UPDATE_ACCOUNT_REGION").A("login_user_click", System.currentTimeMillis());
            } else {
                hnh.m("APP_UPDATE_ACCOUNT_REGION").A("see_more_click", System.currentTimeMillis());
            }
            String strA = oi.b.j;
            if (ml0.t()) {
                strA = uy6.a(jf8.a(), tg0.s);
            }
            Intrinsics.checkNotNull(strA);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strA));
            intent.addFlags(268435456);
            intent.addCategory("android.intent.category.BROWSABLE");
            jf8.a().startActivity(intent);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            super.updateDrawState(ds);
            ds.setColor(zb2.a(this.activity, R.attr.couiColorPrimary));
            ds.setUnderlineText(false);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H§@¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/main/protocol/UpdateAccountRegionHelper$b;", "", "Lcom/heytap/health/network/core/BaseResponse;", "Lcom/heytap/health/main/protocol/UpdateAccountRegionHelper$QueryResult;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        @x1e("v1/c2s/account/queryUserRegisterCountryRecord")
        @Nullable
        Object a(@NotNull Continuation<? super BaseResponse<QueryResult>> continuation);

        @x1e("v1/c2s/account/updateUserRegisterCountrySyncFlag")
        @Nullable
        Object b(@NotNull Continuation<? super BaseResponse<Boolean>> continuation);
    }

    @JvmStatic
    public static final void a() {
        INSTANCE.o();
    }

    @JvmStatic
    public static final void b(@NotNull Activity activity) {
        INSTANCE.E(activity);
    }
}
