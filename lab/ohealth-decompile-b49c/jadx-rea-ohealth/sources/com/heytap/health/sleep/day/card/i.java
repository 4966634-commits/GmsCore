package com.heytap.health.sleep.day.card;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.LottieAnimationView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.button.COUILoadingButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health_base.R$style;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.audio.service.AudioRecordService2;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.day.viewmodel.SleepCardStyleViewModel;
import com.heytap.health.sleep.snore.arithmetic.OsaProcess;
import com.heytap.health.sleep.snore.viewmodel.SnoreStatusViewModel;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.cp7;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.mp9;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.p76;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.quj;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.sfl;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xx0;
import com.oplus.aiunit.vision.zde;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002rsB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\nJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\nJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\nJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010!J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\nJ\u000f\u0010*\u001a\u00020%H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u00100\u001a\u00020\b2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0014¢\u0006\u0004\b0\u00101J-\u00103\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u00102\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\b¢\u0006\u0004\b5\u0010\nJ\r\u00106\u001a\u00020\b¢\u0006\u0004\b6\u0010\nJ\u0017\u00107\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b7\u0010\u0010J\u0015\u00109\u001a\u00020\b2\u0006\u00108\u001a\u00020\u0015¢\u0006\u0004\b9\u0010!R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010Z\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010\tR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010\tR\u001c\u0010c\u001a\b\u0018\u00010aR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010\tR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010p\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010o¨\u0006t"}, d2 = {"Lcom/heytap/health/sleep/day/card/i;", "Lcom/heytap/health/sleep/day/card/h;", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfigBean", "<init>", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "", "Z", "()V", "i0", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/health/sleep/bean/SleepDayBean;", "curSleepDayBean", "k0", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "j0", "U", "n0", "t0", "", "a0", "()Z", "s0", "", DBHealthReviewPlan.TITLE, "q0", "(Ljava/lang/String;)V", "e0", "u0", "status", "d0", "(Z)V", "R", "startResult", "h0", "", "saveCode", "f0", "(I)V", "l0", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "o", "(Landroid/content/Context;Landroid/view/View;)V", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "c0", "b0", "w", "watchInstallSleepApp", "S", "B", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyConfigBean", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyConfigBean", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "Landroidx/fragment/app/FragmentActivity;", "C", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "D", "Landroid/view/View;", "rootView", "Lcom/coui/appcompat/button/COUIButton;", ExifInterface.LONGITUDE_EAST, "Lcom/coui/appcompat/button/COUIButton;", "switchSnoreDetectStart", "Lcom/coui/appcompat/button/COUILoadingButton;", UserInfo.SEX_FEMALE, "Lcom/coui/appcompat/button/COUILoadingButton;", "switchSnoreDetectEnd", "Lcom/airbnb/lottie/LottieAnimationView;", "G", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "H", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "bubbleView", "I", "bubbleView2", "L", "isAlreadyOpenRecord", "Lcom/heytap/health/sleep/snore/viewmodel/SnoreStatusViewModel;", "M", "Lcom/heytap/health/sleep/snore/viewmodel/SnoreStatusViewModel;", "mViewModel", "Q", "mRefreshActivity", "Lcom/heytap/health/sleep/day/card/i$a;", "Lcom/heytap/health/sleep/day/card/i$a;", "audioRecordReceiver", "Lcom/oplus/aiunit/vision/p76;", ExifInterface.LONGITUDE_WEST, "Lcom/oplus/aiunit/vision/p76;", "devicesAbilityUtils", "X", "watchUninstallSleepApp", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "Y", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "bottomSheetDialog", "Landroidx/appcompat/app/AlertDialog;", "Landroidx/appcompat/app/AlertDialog;", "tipDialog", "dialog", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreMonitorCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreMonitorCard.kt\ncom/heytap/health/sleep/day/card/SnoreMonitorCard\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,519:1\n106#2:520\n78#2,22:521\n106#2:543\n78#2,22:544\n106#2:566\n78#2,22:567\n106#2:589\n78#2,22:590\n*S KotlinDebug\n*F\n+ 1 SnoreMonitorCard.kt\ncom/heytap/health/sleep/day/card/SnoreMonitorCard\n*L\n241#1:520\n241#1:521,22\n244#1:543\n244#1:544,22\n247#1:566\n247#1:567,22\n250#1:589\n250#1:590,22\n*E\n"})
/* loaded from: classes11.dex */
public final class i extends h {
    public static final int f0 = 8;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyConfigBean;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public FragmentActivity fragmentActivity;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public COUIButton switchSnoreDetectStart;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public COUILoadingButton switchSnoreDetectEnd;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public LottieAnimationView lottieAnimationView;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView2;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean isAlreadyOpenRecord;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public SnoreStatusViewModel mViewModel;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean mRefreshActivity;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public a audioRecordReceiver;

    /* renamed from: W, reason: from kotlin metadata */
    @Nullable
    public p76 devicesAbilityUtils;

    /* renamed from: X, reason: from kotlin metadata */
    public boolean watchUninstallSleepApp;

    /* renamed from: Y, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog;

    /* renamed from: Z, reason: from kotlin metadata */
    @Nullable
    public AlertDialog tipDialog;

    /* renamed from: d0, reason: from kotlin metadata */
    @Nullable
    public AlertDialog dialog;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/sleep/day/card/i$a;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lcom/heytap/health/sleep/day/card/i;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            int intExtra = intent.getIntExtra("action_type", -1);
            boolean booleanExtra = intent.getBooleanExtra("broadcast_audio_state_value", false);
            f2b.o("SnoreMonitorCard", "audioRecordReceiver:" + intExtra + " ,audioState:" + booleanExtra + " ,code:" + i.this.hashCode());
            i.this.R(booleanExtra);
            if (intExtra == 1) {
                boolean booleanExtra2 = intent.getBooleanExtra("broadcast_start_record_result_value", false);
                f2b.o("SnoreMonitorCard", "audioRecordReceiver startResult:" + booleanExtra2);
                i.this.h0(booleanExtra2);
                return;
            }
            if (intExtra != 3) {
                return;
            }
            int intExtra2 = intent.getIntExtra("broadcast_stop_record_result_value", -3);
            f2b.o("SnoreMonitorCard", "audioRecordReceiver save:" + intExtra2);
            i.this.f0(intExtra2);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/sleep/day/card/i$c", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements mp9 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            hnh.m("health_sleep_share_preference").D("snore_risk_bubble_tips", true);
            i.this.j0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/sleep/day/card/i$e", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements zde.f {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            AudioRecordService2.Companion.d(AudioRecordService2.INSTANCE, false, 1, null);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            i.this.R(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull SleepHistoryDayFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        super(fragment, SleepCardStyleViewModel.SleepCardStyle.SLEEP_ANALYSIS);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.familyConfigBean = familyMoreDataDetailConfigBean;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.fragmentActivity = fragmentActivityRequireActivity;
    }

    public static final void V(i iVar, boolean z) throws Resources.NotFoundException {
        f2b.o("SnoreMonitorCard", "isRealTimeSpo2Enable:" + z);
        if (z) {
            iVar.t0();
        } else {
            iVar.R(false);
            iVar.n0();
        }
    }

    public static final void W(i iVar, View view) {
        if (iln.c() || iVar.watchUninstallSleepApp) {
            return;
        }
        iVar.U();
        pqc.a().a("moduleid", 6).a("position1", 4).b();
    }

    public static final void X(i iVar, View view) {
        iVar.u0();
        pqc.a().a("moduleid", 6).a("position1", 5).b();
    }

    public static final Unit Y(i iVar, boolean z) {
        f2b.o("SnoreMonitorCard", "snore and audio calculation complete:" + z + " " + iVar.mRefreshActivity);
        if (z && iVar.mRefreshActivity) {
            iVar.mRefreshActivity = false;
            iVar.e0();
        }
        return Unit.INSTANCE;
    }

    private final void Z() {
        this.mViewModel = (SnoreStatusViewModel) new ViewModelProvider(this.fragmentActivity).get(SnoreStatusViewModel.class);
    }

    public static final Unit g0(i iVar, String str) throws Resources.NotFoundException {
        if (!TextUtils.equals(str, "WS_SYNC_SUCCEED") && !TextUtils.equals(str, "WS_SYNC_SUCCEED_NO_UPDATE") && TextUtils.equals(str, "WS_SYNC_ERROR_DISCONNECT")) {
            String string = iVar.fragmentActivity.getResources().getString(R$string.health_sleep_snore_device_disconnect);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iVar.q0(string);
        }
        return Unit.INSTANCE;
    }

    private final void i0() {
        f2b.o("SnoreMonitorCard", "registerReceiver");
        if (this.audioRecordReceiver == null) {
            this.audioRecordReceiver = new a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.heytap.health.sleep.broadcast.audio");
            orf.a(this.fragmentActivity, this.audioRecordReceiver, intentFilter, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0() {
        if (this.bottomSheetDialog == null) {
            View viewInflate = this.fragmentActivity.getLayoutInflater().inflate(R$layout.health_sleep_snore_risk_bubble_tips_dialog2, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_risk_level1);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_risk_level2);
            TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_risk_level3);
            TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_risk_level4);
            quj qujVar = quj.a;
            String string = textView.getText().toString();
            int length = string.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) string.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            textView.setText(qujVar.a(string.subSequence(i, length + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar2 = quj.a;
            String string2 = textView2.getText().toString();
            int length2 = string2.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length2) {
                boolean z4 = Intrinsics.compare((int) string2.charAt(!z3 ? i2 : length2), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z4) {
                    i2++;
                } else {
                    z3 = true;
                }
            }
            textView2.setText(qujVar2.a(string2.subSequence(i2, length2 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar3 = quj.a;
            String string3 = textView3.getText().toString();
            int length3 = string3.length() - 1;
            int i3 = 0;
            boolean z5 = false;
            while (i3 <= length3) {
                boolean z6 = Intrinsics.compare((int) string3.charAt(!z5 ? i3 : length3), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    } else {
                        length3--;
                    }
                } else if (z6) {
                    i3++;
                } else {
                    z5 = true;
                }
            }
            textView3.setText(qujVar3.a(string3.subSequence(i3, length3 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar4 = quj.a;
            String string4 = textView4.getText().toString();
            int length4 = string4.length() - 1;
            int i4 = 0;
            boolean z7 = false;
            while (i4 <= length4) {
                boolean z8 = Intrinsics.compare((int) string4.charAt(!z7 ? i4 : length4), 32) <= 0;
                if (z7) {
                    if (!z8) {
                        break;
                    } else {
                        length4--;
                    }
                } else if (z8) {
                    i4++;
                } else {
                    z7 = true;
                }
            }
            textView4.setText(qujVar4.a(string4.subSequence(i4, length4 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(this.fragmentActivity, com.support.panel.R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(this.fragmentActivity.getString(R$string.health_sleep_snore_risk_bubble_tips));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setContentView(viewInflate);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.bottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    private final void k0(SleepDayBean curSleepDayBean) {
        HealthBubbleView healthBubbleView = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setVisibility(8);
        OsaResultBean osaResultBean = curSleepDayBean.getOsaResultBean();
        if (osaResultBean == null || osaResultBean.getOsaLevel() < 0 || osaResultBean.getFromType() == 1 || hnh.m("health_sleep_share_preference").g("snore_risk_bubble_tips")) {
            return;
        }
        HealthBubbleView healthBubbleView2 = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView2);
        healthBubbleView2.setVisibility(0);
    }

    public static final void m0(i iVar, View view) {
        AlertDialog alertDialog = iVar.dialog;
        if (alertDialog != null) {
            Intrinsics.checkNotNull(alertDialog);
            if (alertDialog.isShowing()) {
                AlertDialog alertDialog2 = iVar.dialog;
                Intrinsics.checkNotNull(alertDialog2);
                alertDialog2.dismiss();
            }
        }
    }

    public static final void o0(i iVar, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ly8.q(iVar.fragmentActivity);
        dialog.dismiss();
    }

    public static final void p0(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void r0(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public final void R(boolean status) {
        f2b.o("SnoreMonitorCard", "changeButtonStatus:" + status + " ,isInit:" + getIsInit() + " ,code:" + hashCode());
        this.isAlreadyOpenRecord = status;
        d0(status);
        if (getIsInit()) {
            if (this.isAlreadyOpenRecord) {
                COUIButton cOUIButton = this.switchSnoreDetectStart;
                Intrinsics.checkNotNull(cOUIButton);
                cOUIButton.setVisibility(8);
                COUILoadingButton cOUILoadingButton = this.switchSnoreDetectEnd;
                Intrinsics.checkNotNull(cOUILoadingButton);
                cOUILoadingButton.setVisibility(0);
                LottieAnimationView lottieAnimationView = this.lottieAnimationView;
                Intrinsics.checkNotNull(lottieAnimationView);
                lottieAnimationView.v();
                LottieAnimationView lottieAnimationView2 = this.lottieAnimationView;
                Intrinsics.checkNotNull(lottieAnimationView2);
                lottieAnimationView2.setVisibility(0);
                return;
            }
            COUIButton cOUIButton2 = this.switchSnoreDetectStart;
            Intrinsics.checkNotNull(cOUIButton2);
            cOUIButton2.setVisibility(0);
            COUILoadingButton cOUILoadingButton2 = this.switchSnoreDetectEnd;
            Intrinsics.checkNotNull(cOUILoadingButton2);
            cOUILoadingButton2.setVisibility(8);
            LottieAnimationView lottieAnimationView3 = this.lottieAnimationView;
            Intrinsics.checkNotNull(lottieAnimationView3);
            lottieAnimationView3.l();
            LottieAnimationView lottieAnimationView4 = this.lottieAnimationView;
            Intrinsics.checkNotNull(lottieAnimationView4);
            lottieAnimationView4.setVisibility(8);
        }
    }

    public final void S(boolean watchInstallSleepApp) {
        this.watchUninstallSleepApp = !watchInstallSleepApp;
        COUIButton cOUIButton = this.switchSnoreDetectStart;
        if (cOUIButton != null) {
            cOUIButton.setEnabled(watchInstallSleepApp);
        }
    }

    public final void T() {
        AudioRecordService2.INSTANCE.b();
    }

    public final void U() {
        ly8.o(new ci3() { // from class: com.oplus.aiunit.vision.goj
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) throws Resources.NotFoundException {
                com.heytap.health.sleep.day.card.i.V(this.a, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final boolean a0() {
        Intent intentA = orf.a(this.fragmentActivity, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 2);
        Intrinsics.checkNotNull(intentA);
        return intentA.getIntExtra("plugged", -1) != 0;
    }

    public final void b0() {
        a aVar = this.audioRecordReceiver;
        if (aVar != null) {
            this.fragmentActivity.unregisterReceiver(aVar);
        }
    }

    public final void c0() {
        f2b.o("SnoreMonitorCard", "onResume isInit:" + getIsInit() + " ,code:" + hashCode());
        if (getIsInit()) {
            T();
        } else if (this.audioRecordReceiver == null) {
            i0();
        }
    }

    public final void d0(boolean status) {
        if (this.mViewModel == null) {
            Z();
        }
        SnoreStatusViewModel snoreStatusViewModel = this.mViewModel;
        Intrinsics.checkNotNull(snoreStatusViewModel);
        snoreStatusViewModel.o().postValue(Boolean.valueOf(status));
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_day_snore_monitor_view;
    }

    public final void e0() {
        AlertDialog alertDialog = this.tipDialog;
        if (alertDialog != null) {
            Intrinsics.checkNotNull(alertDialog);
            if (alertDialog.isShowing()) {
                AlertDialog alertDialog2 = this.tipDialog;
                Intrinsics.checkNotNull(alertDialog2);
                alertDialog2.dismiss();
            }
        }
        Intent intent = this.fragmentActivity.getIntent();
        this.fragmentActivity.getStore().clear();
        this.fragmentActivity.finish();
        this.fragmentActivity.startActivity(intent);
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        if (cardView != null) {
            rlo.d(getFragment(), cardView);
        }
    }

    public final void f0(int saveCode) throws Resources.NotFoundException {
        f2b.o("SnoreMonitorCard", "stop recording result:" + saveCode + " ,code:" + hashCode());
        this.mRefreshActivity = true;
        COUILoadingButton cOUILoadingButton = this.switchSnoreDetectEnd;
        if (cOUILoadingButton != null) {
            cOUILoadingButton.I();
        }
        d0(false);
        if (saveCode != -2) {
            if (saveCode == -1) {
                if (this.mRefreshActivity) {
                    String string = this.fragmentActivity.getResources().getString(R$string.health_sleep_snore_dialog_audio_unavailable_message_v2);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    q0(string);
                    return;
                }
                return;
            }
            if (saveCode != 0) {
                return;
            }
        }
        if (this.mRefreshActivity) {
            if (!lo4.managerApi.isCurrentConnected()) {
                String string2 = this.fragmentActivity.getResources().getString(R$string.health_sleep_snore_device_disconnect);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                q0(string2);
            } else {
                f2b.o("SnoreMonitorCard", "Sync all when stop record snore");
                ((IDataSyncService) u1.c().g(IDataSyncService.class)).e3(7).observe(this.fragmentActivity, new d(new Function1() { // from class: com.oplus.aiunit.vision.hoj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return com.heytap.health.sleep.day.card.i.g0(this.i, (String) obj);
                    }
                }));
                String string3 = this.fragmentActivity.getResources().getString(R$string.health_sleep_device_sync_data_success);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                q0(string3);
            }
        }
    }

    public final void h0(boolean startResult) {
        f2b.o("SnoreMonitorCard", "refreshOnStartResult startResult:" + startResult);
        if (!startResult) {
            iin.e(this.fragmentActivity.getString(com.heytap.health.base.R$string.lib_base_communication_fail_timeout_retry));
        } else {
            pqc.a().a("moduleid", 3).a("position1", 1).a("position2", 1).b();
            l0();
        }
    }

    public final void l0() {
        if (hnh.m("health_sleep_share_preference").h("snore_record_first_open", false)) {
            AlertDialog alertDialog = this.dialog;
            if (alertDialog != null) {
                Intrinsics.checkNotNull(alertDialog);
                if (alertDialog.isShowing()) {
                    return;
                }
            }
            iin.d(this.fragmentActivity.getString(R$string.health_sleep_snore_recording_time_less_3));
            return;
        }
        View viewInflate = LayoutInflater.from(this.fragmentActivity).inflate(R$layout.health_sleep_dialog_snoreing_first_open, (ViewGroup) null);
        this.dialog = new AlertDismissDialog.Builder(this.fragmentActivity, com.support.dialog.R$style.COUIAlertDialog_Center).setView(viewInflate).show();
        viewInflate.findViewById(R$id.tv_dismiss).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.koj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.i.m0(this.i, view);
            }
        });
        AlertDialog alertDialog2 = this.dialog;
        Intrinsics.checkNotNull(alertDialog2);
        alertDialog2.setCancelable(false);
        AlertDialog alertDialog3 = this.dialog;
        Intrinsics.checkNotNull(alertDialog3);
        alertDialog3.setCanceledOnTouchOutside(false);
        hnh.m("health_sleep_share_preference").D("snore_record_first_open", true);
    }

    public final void n0() throws Resources.NotFoundException {
        new AlertDismissDialog.Builder(this.fragmentActivity).setTitle(this.fragmentActivity.getString(R$string.health_sleep_snore_open_spo2_title_v2)).setMessage(this.fragmentActivity.getString(R$string.health_sleep_snore_open_spo2_subtitle_v2)).setNegativeButton(this.fragmentActivity.getString(com.heytap.health.health_base.R$string.health_base_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ioj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                com.heytap.health.sleep.day.card.i.p0(dialogInterface, i);
            }
        }).setPositiveButton(this.fragmentActivity.getString(com.heytap.health.base.R$string.lib_base_dialog_notify_go_open), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.joj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                com.heytap.health.sleep.day.card.i.o0(this.i, dialogInterface, i);
            }
        }).show();
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        cp7.f();
        this.devicesAbilityUtils = new p76();
        View viewA = a(cardView, R$id.rootView);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.view.View");
        this.rootView = viewA;
        View viewA2 = a(cardView, R$id.switch_snore_detect_start);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type com.coui.appcompat.button.COUIButton");
        this.switchSnoreDetectStart = (COUIButton) viewA2;
        View viewA3 = a(cardView, R$id.switch_snore_detect_end);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type com.coui.appcompat.button.COUILoadingButton");
        this.switchSnoreDetectEnd = (COUILoadingButton) viewA3;
        View viewA4 = a(cardView, R$id.lottieAnimationView);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        this.lottieAnimationView = (LottieAnimationView) viewA4;
        View viewA5 = a(cardView, R$id.bubble_view);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type com.heytap.health.healthbase.view.HealthBubbleView");
        this.bubbleView = (HealthBubbleView) viewA5;
        View viewA6 = a(cardView, R$id.bubble_view2);
        Intrinsics.checkNotNull(viewA6, "null cannot be cast to non-null type com.heytap.health.healthbase.view.HealthBubbleView");
        this.bubbleView2 = (HealthBubbleView) viewA6;
        x(true);
        LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        Intrinsics.checkNotNull(lottieAnimationView);
        lottieAnimationView.C(0.0f, 1.0f);
        COUIButton cOUIButton = this.switchSnoreDetectStart;
        Intrinsics.checkNotNull(cOUIButton);
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.doj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.i.W(this.i, view);
            }
        });
        COUILoadingButton cOUILoadingButton = this.switchSnoreDetectEnd;
        Intrinsics.checkNotNull(cOUILoadingButton);
        cOUILoadingButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eoj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.i.X(this.i, view);
            }
        });
        OsaProcess.INSTANCE.a().i().observe(this.fragmentActivity, new d(new Function1() { // from class: com.oplus.aiunit.vision.foj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.sleep.day.card.i.Y(this.i, ((Boolean) obj).booleanValue());
            }
        }));
        HealthBubbleView healthBubbleView = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setOnBubbleClickListener(new c());
        f2b.o("SnoreMonitorCard", "initView code:" + hashCode());
        i0();
        T();
    }

    public final void q0(String title) {
        this.tipDialog = new COUIAlertDialogBuilder(this.fragmentActivity).f0(80).setPositiveButton(this.fragmentActivity.getResources().getString(R$string.health_sleep_snore_dialog_audio_unavailable_know_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.loj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                com.heytap.health.sleep.day.card.i.r0(dialogInterface, i);
            }
        }).setTitle(title).show();
    }

    public final void s0() {
        FragmentActivity fragmentActivity = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        new zde.d((AppCompatActivity) fragmentActivity, 3).o(new String[]{"android.permission.RECORD_AUDIO"}).n(new e()).t();
    }

    public final void t0() {
        int iA = xx0.a.a();
        boolean zB = sfl.b();
        boolean zA0 = a0();
        f2b.o("SnoreMonitorCard", "batteryLevel:" + iA + "/isLowMemory:" + zB + "/isCharging:" + zA0);
        if (iA < 21 && zB) {
            iin.e(this.fragmentActivity.getString(R$string.health_sleep_snore_toast_memory_battery_low));
            R(false);
        } else if (iA < 21 && !zA0) {
            iin.e(this.fragmentActivity.getString(R$string.health_sleep_snore_dialog_battery_message));
            R(false);
        } else if (!zB) {
            s0();
        } else {
            iin.e(this.fragmentActivity.getString(R$string.health_sleep_snore_toast_memory_low_v2));
            R(false);
        }
    }

    public final synchronized void u0() {
        f2b.o("SnoreMonitorCard", "stopRecord code:" + hashCode());
        COUILoadingButton cOUILoadingButton = this.switchSnoreDetectEnd;
        Intrinsics.checkNotNull(cOUILoadingButton);
        cOUILoadingButton.J();
        AudioRecordService2.INSTANCE.e();
    }

    @Override // com.heytap.health.sleep.day.card.b
    public void w(@NotNull SleepDayBean curSleepDayBean) {
        byte osaLevel;
        Intrinsics.checkNotNullParameter(curSleepDayBean, "curSleepDayBean");
        super.w(curSleepDayBean);
        p76 p76Var = this.devicesAbilityUtils;
        if (p76Var == null) {
            return;
        }
        Intrinsics.checkNotNull(p76Var);
        boolean zO = p76Var.o(DevicesAbilityEnum.SNORE);
        OsaResultBean osaResultBean = curSleepDayBean.getOsaResultBean();
        if (osaResultBean != null) {
            osaLevel = osaResultBean.getOsaLevel();
            if (osaResultBean.getRecordTimeInterval() != null) {
                osaResultBean.getRecordTimeInterval().size();
            }
        } else {
            osaLevel = -100;
        }
        f2b.o("SnoreMonitorCard", "refreshView isSupportSnore:" + zO + " ,osaLevel:" + ((int) osaLevel) + " ,date:" + curSleepDayBean.getCurDayEndTime());
        if (zO) {
            D(true);
            k0(curSleepDayBean);
            COUIButton cOUIButton = this.switchSnoreDetectStart;
            Intrinsics.checkNotNull(cOUIButton);
            cOUIButton.setEnabled(true ^ this.watchUninstallSleepApp);
        } else {
            D(false);
        }
        A();
    }
}
