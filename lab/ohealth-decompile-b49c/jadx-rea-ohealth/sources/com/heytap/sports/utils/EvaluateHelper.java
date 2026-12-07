package com.heytap.sports.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.sports.R$array;
import com.heytap.sports.R$string;
import com.heytap.sports.R$style;
import com.heytap.sports.utils.EvaluateHelper;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nd2;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.x1e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u001f B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0015\u001a\u00020\u00062!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\bR\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/heytap/sports/utils/EvaluateHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;)V", "", DataCollection.CONTENT, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Ljava/lang/String;)V", "", "d", "()Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "result", "invoke", "f", "(Lkotlin/jvm/functions/Function1;)V", "g", "", "b", "I", "mSwitchStatus", "c", "Z", "sShowing", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SwitchGlobalResult", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class EvaluateHelper {

    /* renamed from: c, reason: from kotlin metadata */
    public static volatile boolean sShowing;

    @NotNull
    public static final EvaluateHelper a = new EvaluateHelper();

    /* renamed from: b, reason: from kotlin metadata */
    public static int mSwitchStatus = -1;
    public static final int d = 8;

    @StabilityInferred(parameters = 1)
    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/utils/EvaluateHelper$SwitchGlobalResult;", "", "switchStatus", "", DBTableConstants.BreathRateTable.CONFIG, "", "<init>", "(ILjava/lang/String;)V", "getSwitchStatus", "()I", "getConfig", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SwitchGlobalResult {
        public static final int $stable = 0;

        @Nullable
        private final String config;
        private final int switchStatus;

        public SwitchGlobalResult(int i, @Nullable String str) {
            this.switchStatus = i;
            this.config = str;
        }

        public static /* synthetic */ SwitchGlobalResult copy$default(SwitchGlobalResult switchGlobalResult, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = switchGlobalResult.switchStatus;
            }
            if ((i2 & 2) != 0) {
                str = switchGlobalResult.config;
            }
            return switchGlobalResult.copy(i, str);
        }

        /* renamed from: component1, reason: from getter */
        public final int getSwitchStatus() {
            return this.switchStatus;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getConfig() {
            return this.config;
        }

        @NotNull
        public final SwitchGlobalResult copy(int switchStatus, @Nullable String config) {
            return new SwitchGlobalResult(switchStatus, config);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SwitchGlobalResult)) {
                return false;
            }
            SwitchGlobalResult switchGlobalResult = (SwitchGlobalResult) other;
            return this.switchStatus == switchGlobalResult.switchStatus && Intrinsics.areEqual(this.config, switchGlobalResult.config);
        }

        @Nullable
        public final String getConfig() {
            return this.config;
        }

        public final int getSwitchStatus() {
            return this.switchStatus;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.switchStatus) * 31;
            String str = this.config;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "SwitchGlobalResult(switchStatus=" + this.switchStatus + ", config=" + this.config + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sports/utils/EvaluateHelper$a;", "", "", "", "switchType", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/health/network/core/BaseResponse;", "Lcom/heytap/sports/utils/EvaluateHelper$SwitchGlobalResult;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Map;)Lcom/oplus/aiunit/vision/ocd;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        @x1e("v1/c2s/globalSwitch/queryGlobalOpenSwitch")
        @NotNull
        ocd<BaseResponse<SwitchGlobalResult>> a(@gy1 @NotNull Map<String, String> switchType);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public static final b<T> i = new b<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.h("EvaluateHelper", it.getMessage(), it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ Function1<Boolean, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super Boolean, Unit> function1) {
            this.i = function1;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(BaseResponse<SwitchGlobalResult> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.c("EvaluateHelper", "checkSwitch " + result);
            if (!result.isSuccess()) {
                this.i.invoke(Boolean.FALSE);
                return;
            }
            EvaluateHelper evaluateHelper = EvaluateHelper.a;
            EvaluateHelper.mSwitchStatus = result.getBody().getSwitchStatus();
            if (result.getBody().getSwitchStatus() == 1) {
                this.i.invoke(Boolean.TRUE);
            } else {
                this.i.invoke(Boolean.FALSE);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public static final d<T> i = new d<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            Log.e("EvaluateHelper", error.getMessage(), error);
        }
    }

    public static final Unit e(boolean z) {
        f2b.c("EvaluateHelper", "canShowEvaluate " + z);
        return Unit.INSTANCE;
    }

    public static final void j(Context context, DialogInterface dialogInterface, int i) {
        f2b.c("EvaluateHelper", "showEvaluateDialog: chick which = " + i);
        dialogInterface.dismiss();
        sShowing = false;
        MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        MultiProgressDataStoreRepository multiProgressDataStoreRepositoryA = companion.a(contextA, "evaluate_datastore");
        multiProgressDataStoreRepositoryA.s("KEY_EVALUATE_TIME", System.currentTimeMillis());
        if (i == 0) {
            a.g(context);
            multiProgressDataStoreRepositoryA.q("KEY_EVALUATE_COMPLETED", true);
        } else {
            if (i != 1) {
                return;
            }
            u1.c().a("/settings/contact").navigation();
            multiProgressDataStoreRepositoryA.q("KEY_EVALUATE_COMPLETED", true);
        }
    }

    public final boolean d() {
        if (mSwitchStatus == -1) {
            f(new Function1() { // from class: com.oplus.aiunit.vision.uz6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EvaluateHelper.e(((Boolean) obj).booleanValue());
                }
            });
        }
        MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        MultiProgressDataStoreRepository multiProgressDataStoreRepositoryA = companion.a(contextA, "evaluate_datastore");
        boolean zJ = multiProgressDataStoreRepositoryA.j("KEY_EVALUATE_COMPLETED", false);
        long jM = multiProgressDataStoreRepositoryA.m("KEY_EVALUATE_TIME", -1L);
        long jCurrentTimeMillis = System.currentTimeMillis() - jM;
        f2b.c("EvaluateHelper", "canShowEvaluate() complected = " + zJ + ", lastEvaluate = " + jM);
        return ((jM > 0 && jCurrentTimeMillis <= 2592000000L) || zJ || mSwitchStatus == 0) ? false : true;
    }

    @SuppressLint({"CheckResult"})
    public final void f(@NotNull Function1<? super Boolean, Unit> invoke) {
        Intrinsics.checkNotNullParameter(invoke, "invoke");
        f2b.c("EvaluateHelper", "checkSwitch " + invoke);
        ((a) k3h.c(a.class)).a(MapsKt.mapOf(TuplesKt.to("switchType", "14"))).D0(mqh.d()).h0(oc0.b()).C(b.i).b(new c(invoke), d.i);
    }

    public final void g(Context context) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return;
        }
        Uri uri = Uri.parse("https://play.google.com/store/apps/details?id=" + packageName);
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.setPackage("com.android.vending");
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            f2b.g("EvaluateHelper", e.toString());
        }
    }

    public final void h(@Nullable Context context) {
        i(context, null);
    }

    public final void i(@Nullable final Context context, @Nullable String content) {
        boolean zD = d();
        f2b.c("EvaluateHelper", "showEvaluateDialog() called with: context = " + context + ", content = " + content + ",canShow " + zD + ", sShowing " + sShowing);
        if (sShowing || !zD || context == null) {
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        int i = R$style.sports_VerticalButStyle;
        AlertDialog.Builder adapter = new COUIAlertDialogBuilder(context).setCancelable(false).setAdapter(new nd2(context, context.getResources().getStringArray(R$array.sports_evaluate_dialog_array), new int[]{i, i, i}), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tz6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                EvaluateHelper.j(context, dialogInterface, i2);
            }
        });
        if (content == null) {
            adapter.setTitle(R$string.sports_evaluate_tips_v1);
        } else {
            adapter.setTitle(content);
            adapter.setMessage(R$string.sports_evaluate_tips_v1);
        }
        adapter.show();
        sShowing = true;
    }
}
