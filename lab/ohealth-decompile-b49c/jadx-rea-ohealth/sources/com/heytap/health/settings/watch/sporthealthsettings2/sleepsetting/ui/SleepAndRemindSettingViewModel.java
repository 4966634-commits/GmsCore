package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengine.model.SleepModelSettings;
import com.heytap.device.sleep.SleepModeRepository;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.device.entity.DeviceParam;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAndRemindSettingViewModel;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.SleepSettingDataForUI;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.ecj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.pcj;
import com.oplus.aiunit.vision.qj1;
import com.oplus.aiunit.vision.rw9;
import com.oplus.aiunit.vision.sw9;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.xt7;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.LinkedHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0005*\u0001[\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00102\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J3\u0010\"\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017H\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u0018\u0010*\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b.\u0010-J\u0018\u0010/\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b/\u0010-J\u0018\u00100\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b0\u0010-J\u0018\u00101\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b1\u0010-J\u0018\u00102\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b2\u0010-J\u0015\u00104\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0018¢\u0006\u0004\b4\u00105J\u0018\u00106\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b6\u0010-J\u0015\u00107\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0018¢\u0006\u0004\b7\u00105J\u0015\u00108\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0018¢\u0006\u0004\b8\u00105J\u0015\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J!\u0010?\u001a\u00020\n2\b\u0010=\u001a\u0004\u0018\u00010\u00132\u0006\u0010>\u001a\u00020\u0018H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\nH\u0014¢\u0006\u0004\bA\u0010$J\u0017\u0010D\u001a\u00020\n2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\n2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bF\u0010EJ\u001f\u0010H\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020G2\u0006\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel;", "Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "Lcom/oplus/aiunit/vision/qbj;", "Lcom/oplus/aiunit/vision/sw9;", "Lcom/oplus/aiunit/vision/up4$a;", "Lcom/oplus/aiunit/vision/qj1;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "V0", "Lcom/heytap/wsport/data/SleepSettingBean;", "bean", "S0", "(Lcom/heytap/wsport/data/SleepSettingBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "W0", "()Z", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "type", "", "data", "Lkotlin/Function1;", "", Constants.EXTRA_INTENT_ACTION, "G0", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "settingItem", XmlReader.VALUE_ENABLE, "success", "F0", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;ZLkotlin/jvm/functions/Function1;)V", "value", "H0", "e1", "()V", "c1", "(Z)V", "Lcom/heytap/health/device/entity/DeviceParam;", "T0", "(Landroidx/lifecycle/SavedStateHandle;)Lcom/heytap/health/device/entity/DeviceParam;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E0", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z0", "y0", "J0", "A0", "O0", "time", "P0", "(I)V", "K0", "L0", "B0", "Landroid/content/Context;", "context", "U0", "(Landroid/content/Context;)V", "item", "code", "d", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;I)V", "onCleared", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/BedtimeSettingType;", "e", "(Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/BedtimeSettingType;Z)V", TtmlNode.TAG_P, "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/ecj;", "q", "Lcom/oplus/aiunit/vision/ecj;", "sleepSettingMgr", "r", "Lcom/heytap/health/device/entity/DeviceParam;", "deviceParam", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/BedtimeModeHelper;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/BedtimeModeHelper;", "bedtimeModeHelper", "t", "Z", "isReceiverRegistered", "com/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel$sleepSettingChangedReceiver$1", "u", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel$sleepSettingChangedReceiver$1;", "sleepSettingChangedReceiver", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepAndRemindViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAndRemindViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,546:1\n1#2:547\n351#3,11:548\n351#3,11:559\n351#3,11:570\n351#3,11:581\n351#3,11:592\n351#3,11:603\n351#3,11:614\n*S KotlinDebug\n*F\n+ 1 SleepAndRemindViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel\n*L\n194#1:548,11\n208#1:559,11\n222#1:570,11\n258#1:581,11\n282#1:592,11\n301#1:603,11\n336#1:614,11\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepAndRemindSettingViewModel extends BasicStateViewModel<SleepSettingDataForUI> implements sw9, up4.a, qj1 {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: q, reason: from kotlin metadata */
    public ecj sleepSettingMgr;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public DeviceParam deviceParam;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final BedtimeModeHelper bedtimeModeHelper;

    /* renamed from: t, reason: from kotlin metadata */
    public volatile boolean isReceiverRegistered;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final SleepAndRemindSettingViewModel$sleepSettingChangedReceiver$1 sleepSettingChangedReceiver;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BedtimeSettingType.values().length];
            try {
                iArr[BedtimeSettingType.BEDTIME_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BedtimeSettingType.BEDTIME_AUTO_RECOGNIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BedtimeSettingType.BEDTIME_REST_SWITCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<Integer, Unit> {
        public final /* synthetic */ SleepModelSettings j;
        public final /* synthetic */ CancellableContinuation<Boolean> k;
        public final /* synthetic */ boolean l;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSleepAndRemindViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAndRemindViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel$changeAccordRestSwitch$2$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n1#2:547\n*E\n"})
        public static final class a implements Function1<SleepSettingDataForUI, SleepSettingDataForUI> {
            public final /* synthetic */ boolean i;

            public a(boolean z) {
                this.i = z;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SleepSettingDataForUI invoke(SleepSettingDataForUI update) {
                Intrinsics.checkNotNullParameter(update, "$this$update");
                update.v(this.i);
                return update;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(SleepModelSettings sleepModelSettings, CancellableContinuation<? super Boolean> cancellableContinuation, boolean z) {
            this.j = sleepModelSettings;
            this.k = cancellableContinuation;
            this.l = z;
        }

        public final void a(int i) {
            if (i != 0) {
                CancellableContinuation<Boolean> cancellableContinuation = this.k;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
                return;
            }
            ecj ecjVar = SleepAndRemindSettingViewModel.this.sleepSettingMgr;
            ecj ecjVar2 = null;
            if (ecjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
                ecjVar = null;
            }
            ecjVar.n().c().setAccordRestSwitch(this.j.getAccordRestSwitch());
            ecj ecjVar3 = SleepAndRemindSettingViewModel.this.sleepSettingMgr;
            if (ecjVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            } else {
                ecjVar2 = ecjVar3;
            }
            ecjVar2.n().c().setTimestamp(this.j.getTimestamp());
            SleepModeRepository.INSTANCE.n(this.j.getTimestamp());
            SleepAndRemindSettingViewModel.this.Z(new a(this.l));
            CancellableContinuation<Boolean> cancellableContinuation2 = this.k;
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuation2.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function1<Integer, Unit> {
        public final /* synthetic */ CancellableContinuation<Boolean> j;
        public final /* synthetic */ boolean k;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSleepAndRemindViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAndRemindViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel$changeBedRemind$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n1#2:547\n*E\n"})
        public static final class a implements Function1<SleepSettingDataForUI, SleepSettingDataForUI> {
            public final /* synthetic */ boolean i;

            public a(boolean z) {
                this.i = z;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SleepSettingDataForUI invoke(SleepSettingDataForUI update) {
                Intrinsics.checkNotNullParameter(update, "$this$update");
                update.z(this.i);
                return update;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(CancellableContinuation<? super Boolean> cancellableContinuation, boolean z) {
            this.j = cancellableContinuation;
            this.k = z;
        }

        public final void a(int i) {
            f2b.o(SleepAndRemindSettingViewModel.this.TAG, "changeBedRemind ->" + i);
            if (i != 0) {
                CancellableContinuation<Boolean> cancellableContinuation = this.j;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
            } else {
                SleepAndRemindSettingViewModel.this.Z(new a(this.k));
                CancellableContinuation<Boolean> cancellableContinuation2 = this.j;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel$d", "Lcom/oplus/aiunit/vision/sw9;", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "item", "", "code", "", "d", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;I)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements sw9 {
        public final /* synthetic */ Function1<Integer, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super Integer, Unit> function1) {
            this.i = function1;
        }

        @Override // com.oplus.aiunit.vision.sw9
        public void d(SportHealthSetting item, int code) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.i.invoke(Integer.valueOf(code));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Function1<Integer, Unit> {
        public final /* synthetic */ SleepModelSettings j;
        public final /* synthetic */ CancellableContinuation<Boolean> k;
        public final /* synthetic */ boolean l;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Function1<SleepSettingDataForUI, SleepSettingDataForUI> {
            public final /* synthetic */ boolean i;

            public a(boolean z) {
                this.i = z;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SleepSettingDataForUI invoke(SleepSettingDataForUI update) {
                Intrinsics.checkNotNullParameter(update, "$this$update");
                update.D(this.i);
                return update;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e(SleepModelSettings sleepModelSettings, CancellableContinuation<? super Boolean> cancellableContinuation, boolean z) {
            this.j = sleepModelSettings;
            this.k = cancellableContinuation;
            this.l = z;
        }

        public final void a(int i) {
            if (i != 0) {
                CancellableContinuation<Boolean> cancellableContinuation = this.k;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
                return;
            }
            ecj ecjVar = SleepAndRemindSettingViewModel.this.sleepSettingMgr;
            ecj ecjVar2 = null;
            if (ecjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
                ecjVar = null;
            }
            ecjVar.n().c().setStateSync(this.j.getStateSync());
            ecj ecjVar3 = SleepAndRemindSettingViewModel.this.sleepSettingMgr;
            if (ecjVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            } else {
                ecjVar2 = ecjVar3;
            }
            ecjVar2.n().c().setStateSyncUpdateTime(this.j.getStateSyncUpdateTime());
            SleepModeRepository.INSTANCE.o(this.j.getStateSyncUpdateTime());
            SleepAndRemindSettingViewModel.this.Z(new a(this.l));
            CancellableContinuation<Boolean> cancellableContinuation2 = this.k;
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuation2.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f implements Function1<Integer, Unit> {
        public final /* synthetic */ CancellableContinuation<Boolean> j;
        public final /* synthetic */ boolean k;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSleepAndRemindViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAndRemindViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel$changeSleepCloseMusic$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n1#2:547\n*E\n"})
        public static final class a implements Function1<SleepSettingDataForUI, SleepSettingDataForUI> {
            public final /* synthetic */ boolean i;

            public a(boolean z) {
                this.i = z;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SleepSettingDataForUI invoke(SleepSettingDataForUI update) {
                Intrinsics.checkNotNullParameter(update, "$this$update");
                update.N(this.i);
                return update;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(CancellableContinuation<? super Boolean> cancellableContinuation, boolean z) {
            this.j = cancellableContinuation;
            this.k = z;
        }

        public final void a(int i) {
            if (i != 0) {
                CancellableContinuation<Boolean> cancellableContinuation = this.j;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
            } else {
                SleepAndRemindSettingViewModel.this.Z(new a(this.k));
                CancellableContinuation<Boolean> cancellableContinuation2 = this.j;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g implements Function1<Integer, Unit> {
        public final /* synthetic */ boolean j;
        public final /* synthetic */ CancellableContinuation<Boolean> k;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSleepAndRemindViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAndRemindViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel$changeStayUpRemind$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n1#2:547\n*E\n"})
        public static final class a implements Function1<SleepSettingDataForUI, SleepSettingDataForUI> {
            public final /* synthetic */ boolean i;

            public a(boolean z) {
                this.i = z;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SleepSettingDataForUI invoke(SleepSettingDataForUI update) {
                Intrinsics.checkNotNullParameter(update, "$this$update");
                update.P(this.i);
                return update;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(boolean z, CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.j = z;
            this.k = cancellableContinuation;
        }

        public final void a(int i) {
            if (i != 0) {
                CancellableContinuation<Boolean> cancellableContinuation = this.k;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
                return;
            }
            ecj ecjVar = SleepAndRemindSettingViewModel.this.sleepSettingMgr;
            if (ecjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
                ecjVar = null;
            }
            ecjVar.n().e().setRemindSwitch(bbo.g(this.j));
            SleepAndRemindSettingViewModel.this.Z(new a(this.j));
            CancellableContinuation<Boolean> cancellableContinuation2 = this.k;
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuation2.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel$h", "Lcom/oplus/aiunit/vision/rw9;", "", "onLoadComplete", "()V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h implements rw9 {
        public final /* synthetic */ CountDownLatch a;
        public final /* synthetic */ SleepAndRemindSettingViewModel b;

        public h(CountDownLatch countDownLatch, SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel) {
            this.a = countDownLatch;
            this.b = sleepAndRemindSettingViewModel;
        }

        @Override // com.oplus.aiunit.vision.rw9
        public void onLoadComplete() {
            this.a.countDown();
            ecj ecjVar = this.b.sleepSettingMgr;
            if (ecjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
                ecjVar = null;
            }
            ecjVar.z(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.BroadcastReceiver, com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAndRemindSettingViewModel$sleepSettingChangedReceiver$1] */
    public SleepAndRemindSettingViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.TAG = "Sleep-Setting";
        BedtimeModeHelper bedtimeModeHelper = new BedtimeModeHelper();
        this.bedtimeModeHelper = bedtimeModeHelper;
        ?? r1 = new BroadcastReceiver() { // from class: com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAndRemindSettingViewModel$sleepSettingChangedReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String stringExtra;
                if (intent == null || (stringExtra = intent.getStringExtra("type")) == null) {
                    return;
                }
                ecj ecjVar = this.a.sleepSettingMgr;
                if (ecjVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
                    ecjVar = null;
                }
                ecjVar.u(SportHealthSetting.valueOf(stringExtra));
            }
        };
        this.sleepSettingChangedReceiver = r1;
        f2b.o("Sleep-Setting", "SleepAndRemindSettingViewModel init");
        lo4.devicePrimary.nodeApi.h(this);
        bedtimeModeHelper.i(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.health.ACTION_SLEEP_SETTING_CHANGED_FROM_TP");
        orf.a(jf8.a(), r1, intentFilter, 4);
        this.isReceiverRegistered = true;
    }

    public static final Unit C0(SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, final int i, int i2) {
        if (i2 == 0) {
            ecj ecjVar = sleepAndRemindSettingViewModel.sleepSettingMgr;
            if (ecjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
                ecjVar = null;
            }
            ecjVar.n().a().setRemindTime(i);
            sleepAndRemindSettingViewModel.Z(new Function1() { // from class: com.oplus.aiunit.vision.yti
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SleepAndRemindSettingViewModel.D0(i, (SleepSettingDataForUI) obj);
                }
            });
        } else {
            f2b.g(sleepAndRemindSettingViewModel.TAG, "Change bed remind time fail, code=" + i2);
        }
        return Unit.INSTANCE;
    }

    public static final SleepSettingDataForUI D0(int i, SleepSettingDataForUI update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        update.A(i);
        return update;
    }

    public static final void I0(SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, Function1 function1, SportHealthSetting type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        f2b.o(sleepAndRemindSettingViewModel.TAG, "Change setting result, code=" + i + ", type=" + type);
        function1.invoke(Integer.valueOf(i));
    }

    public static final Unit M0(SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, final int i, int i2) {
        if (i2 == 0) {
            ecj ecjVar = sleepAndRemindSettingViewModel.sleepSettingMgr;
            if (ecjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
                ecjVar = null;
            }
            ecjVar.n().b().setSleepGoalTime(i);
            sleepAndRemindSettingViewModel.Z(new Function1() { // from class: com.oplus.aiunit.vision.cui
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SleepAndRemindSettingViewModel.N0(i, (SleepSettingDataForUI) obj);
                }
            });
        } else {
            f2b.g(sleepAndRemindSettingViewModel.TAG, "Change sleep goal time fail, code=" + i2);
        }
        return Unit.INSTANCE;
    }

    public static final SleepSettingDataForUI N0(int i, SleepSettingDataForUI update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        update.O(i);
        return update;
    }

    public static final Unit Q0(SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, final int i, int i2) {
        if (i2 == 0) {
            ecj ecjVar = sleepAndRemindSettingViewModel.sleepSettingMgr;
            if (ecjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
                ecjVar = null;
            }
            ecjVar.n().e().setRemindTime(i);
            sleepAndRemindSettingViewModel.Z(new Function1() { // from class: com.oplus.aiunit.vision.zti
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SleepAndRemindSettingViewModel.R0(i, (SleepSettingDataForUI) obj);
                }
            });
        } else {
            f2b.g(sleepAndRemindSettingViewModel.TAG, "Change stay up time fail, code=" + i2);
        }
        return Unit.INSTANCE;
    }

    public static final SleepSettingDataForUI R0(int i, SleepSettingDataForUI update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        update.Q(i);
        return update;
    }

    public static final boolean X0(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.j8();
    }

    public static final SleepSettingDataForUI Y0(boolean z, SleepSettingDataForUI update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        update.B(z);
        return update;
    }

    public static final SleepSettingDataForUI Z0(boolean z, SleepSettingDataForUI update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        update.x(z);
        return update;
    }

    public static final SleepSettingDataForUI a1(boolean z, SleepSettingDataForUI update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        update.v(z);
        return update;
    }

    public static final SleepSettingDataForUI b1(SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, SleepSettingDataForUI update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        ecj ecjVar = sleepAndRemindSettingViewModel.sleepSettingMgr;
        if (ecjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            ecjVar = null;
        }
        update.D(ecjVar.n().c().isSyncSleepMode());
        return update;
    }

    public static final SleepSettingDataForUI d1(boolean z, SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, SleepSettingDataForUI update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        if (z) {
            update.C(true);
            update.y(true);
            update.w(true);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(sleepAndRemindSettingViewModel), fw8.a.e(), null, new SleepAndRemindSettingViewModel$updateBedtimeModeSetting$1$1$1(sleepAndRemindSettingViewModel, null), 2, null);
            return update;
        }
        update.C(false);
        update.y(false);
        update.w(false);
        update.B(false);
        update.x(false);
        update.v(false);
        return update;
    }

    public static final SleepSettingDataForUI f1(SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, SleepSettingDataForUI update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        ecj ecjVar = sleepAndRemindSettingViewModel.sleepSettingMgr;
        if (ecjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            ecjVar = null;
        }
        update.E(ecjVar.n().d().getSleepRests().size());
        return update;
    }

    @Nullable
    public final Object A0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ecj ecjVar = this.sleepSettingMgr;
        if (ecjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            ecjVar = null;
        }
        if (ecjVar.n().d().getSleepRests().size() == 0) {
            xt7.l(R$string.device_settings_rest_non);
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
        } else {
            F0(SportHealthSetting.BED_TIME_SWITCH, z, new c(cancellableContinuationImpl, z));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void B0(final int time) {
        ecj ecjVar = this.sleepSettingMgr;
        if (ecjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            ecjVar = null;
        }
        if (ecjVar.n().a().getRemindTime() == time) {
            return;
        }
        String strS = bbo.s(time);
        SportHealthSetting sportHealthSetting = SportHealthSetting.BED_TIME;
        Intrinsics.checkNotNull(strS);
        H0(sportHealthSetting, strS, new Function1() { // from class: com.oplus.aiunit.vision.jui
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAndRemindSettingViewModel.C0(this.i, time, ((Integer) obj).intValue());
            }
        });
    }

    @Nullable
    public final Object E0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (pcj.s()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("BedMode"), null, new SleepAndRemindSettingViewModel$changeBedtimeModeSwitch$2$1(cancellableContinuationImpl, this, z, null), 2, null);
        } else {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void F0(SportHealthSetting settingItem, boolean enable, Function1<? super Integer, Unit> success) {
        String strH = bbo.h(enable);
        Intrinsics.checkNotNull(strH);
        H0(settingItem, strH, success);
    }

    public final void G0(SportHealthSetting type, String data, Function1<? super Integer, Unit> action) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(type, data);
        ecj ecjVar = this.sleepSettingMgr;
        if (ecjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            ecjVar = null;
        }
        ecjVar.i(type, linkedHashMap, new d(action));
    }

    public final void H0(SportHealthSetting settingItem, String value, final Function1<? super Integer, Unit> action) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(settingItem, value);
        f2b.o(this.TAG, "Change sleep setting, type=" + settingItem + " value=" + value);
        ecj ecjVar = this.sleepSettingMgr;
        if (ecjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            ecjVar = null;
        }
        ecjVar.y(settingItem, linkedHashMap, new sw9() { // from class: com.oplus.aiunit.vision.wti
            @Override // com.oplus.aiunit.vision.sw9
            public final void d(SportHealthSetting sportHealthSetting, int i) {
                SleepAndRemindSettingViewModel.I0(this.i, action, sportHealthSetting, i);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super SleepSettingDataForUI> continuation) {
        SleepAndRemindSettingViewModel$loadData$1 sleepAndRemindSettingViewModel$loadData$1;
        if (continuation instanceof SleepAndRemindSettingViewModel$loadData$1) {
            sleepAndRemindSettingViewModel$loadData$1 = (SleepAndRemindSettingViewModel$loadData$1) continuation;
            int i = sleepAndRemindSettingViewModel$loadData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepAndRemindSettingViewModel$loadData$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepAndRemindSettingViewModel$loadData$1 = new SleepAndRemindSettingViewModel$loadData$1(this, continuation);
            }
        }
        Object objS0 = sleepAndRemindSettingViewModel$loadData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepAndRemindSettingViewModel$loadData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objS0);
            V0(savedStateHandle);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ecj ecjVar = this.sleepSettingMgr;
            ecj ecjVar2 = null;
            if (ecjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
                ecjVar = null;
            }
            ecjVar.g(new h(countDownLatch, this));
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m4889constructorimpl(Boxing.boxBoolean(countDownLatch.await(5L, TimeUnit.SECONDS)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            ecj ecjVar3 = this.sleepSettingMgr;
            if (ecjVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            } else {
                ecjVar2 = ecjVar3;
            }
            SleepSettingBean sleepSettingBeanN = ecjVar2.n();
            Intrinsics.checkNotNullExpressionValue(sleepSettingBeanN, "getSleepSettingBean(...)");
            sleepAndRemindSettingViewModel$loadData$1.L$0 = SpillingKt.nullOutSpilledVariable(savedStateHandle);
            sleepAndRemindSettingViewModel$loadData$1.L$1 = SpillingKt.nullOutSpilledVariable(countDownLatch);
            sleepAndRemindSettingViewModel$loadData$1.label = 1;
            objS0 = S0(sleepSettingBeanN, sleepAndRemindSettingViewModel$loadData$1);
            if (objS0 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objS0);
        }
        return (SleepSettingDataForUI) objS0;
    }

    @Nullable
    public final Object J0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ecj ecjVar = this.sleepSettingMgr;
        if (ecjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            ecjVar = null;
        }
        SleepModelSettings sleepModelSettingsM4830clone = ecjVar.n().c().m4830clone();
        Intrinsics.checkNotNullExpressionValue(sleepModelSettingsM4830clone, "clone(...)");
        sleepModelSettingsM4830clone.setStateSync(z ? 1 : 0);
        sleepModelSettingsM4830clone.setStateSyncUpdateTime(System.currentTimeMillis() / 1000);
        SportHealthSetting sportHealthSetting = SportHealthSetting.SLEEP_MODEL_SETTINGS;
        String strE = GsonUtil.e(sleepModelSettingsM4830clone);
        Intrinsics.checkNotNull(strE);
        H0(sportHealthSetting, strE, new e(sleepModelSettingsM4830clone, cancellableContinuationImpl, z));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final Object K0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        F0(SportHealthSetting.CLOSE_MUSIC, z, new f(cancellableContinuationImpl, z));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void L0(final int time) {
        String strS = bbo.s(time);
        SportHealthSetting sportHealthSetting = SportHealthSetting.SLEEP_GOAL;
        Intrinsics.checkNotNull(strS);
        H0(sportHealthSetting, strS, new Function1() { // from class: com.oplus.aiunit.vision.aui
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAndRemindSettingViewModel.M0(this.i, time, ((Integer) obj).intValue());
            }
        });
    }

    @Nullable
    public final Object O0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        SportHealthSetting sportHealthSetting = SportHealthSetting.STAY_UP_BED_TIME_SWITCH;
        String strH = bbo.h(z);
        Intrinsics.checkNotNullExpressionValue(strH, "boolToString(...)");
        G0(sportHealthSetting, strH, new g(z, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void P0(final int time) {
        SportHealthSetting sportHealthSetting = SportHealthSetting.STAY_UP_BED_TIME;
        String strS = bbo.s(time);
        Intrinsics.checkNotNullExpressionValue(strS, "intToString(...)");
        G0(sportHealthSetting, strS, new Function1() { // from class: com.oplus.aiunit.vision.xti
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAndRemindSettingViewModel.Q0(this.i, time, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object S0(SleepSettingBean sleepSettingBean, Continuation<? super SleepSettingDataForUI> continuation) {
        SleepAndRemindSettingViewModel$createSleepSettingData$1 sleepAndRemindSettingViewModel$createSleepSettingData$1;
        SleepSettingDataForUI sleepSettingDataForUI;
        boolean zS;
        boolean zC;
        SleepSettingDataForUI sleepSettingDataForUI2;
        SleepSettingDataForUI sleepSettingDataForUI3;
        SleepSettingDataForUI sleepSettingDataForUI4;
        SleepSettingBean sleepSettingBean2;
        SleepSettingDataForUI sleepSettingDataForUI5;
        SleepSettingDataForUI sleepSettingDataForUI6;
        SleepSettingBean sleepSettingBean3;
        if (continuation instanceof SleepAndRemindSettingViewModel$createSleepSettingData$1) {
            sleepAndRemindSettingViewModel$createSleepSettingData$1 = (SleepAndRemindSettingViewModel$createSleepSettingData$1) continuation;
            int i = sleepAndRemindSettingViewModel$createSleepSettingData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepAndRemindSettingViewModel$createSleepSettingData$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepAndRemindSettingViewModel$createSleepSettingData$1 = new SleepAndRemindSettingViewModel$createSleepSettingData$1(this, continuation);
            }
        }
        Object objD = sleepAndRemindSettingViewModel$createSleepSettingData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepAndRemindSettingViewModel$createSleepSettingData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            sleepSettingDataForUI = new SleepSettingDataForUI();
            zS = pcj.s();
            if (zS) {
                zC = this.bedtimeModeHelper.c();
                sleepSettingDataForUI.G(true);
                sleepSettingDataForUI.I(true);
                sleepSettingDataForUI.F(true);
                if (zC) {
                    BedtimeModeHelper bedtimeModeHelper = this.bedtimeModeHelper;
                    sleepAndRemindSettingViewModel$createSleepSettingData$1.L$0 = sleepSettingBean;
                    sleepAndRemindSettingViewModel$createSleepSettingData$1.L$1 = sleepSettingDataForUI;
                    sleepAndRemindSettingViewModel$createSleepSettingData$1.L$2 = sleepSettingDataForUI;
                    sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$0 = zS;
                    sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$1 = zC;
                    sleepAndRemindSettingViewModel$createSleepSettingData$1.label = 1;
                    Object objE = bedtimeModeHelper.e(sleepAndRemindSettingViewModel$createSleepSettingData$1);
                    if (objE != coroutine_suspended) {
                        sleepSettingDataForUI2 = sleepSettingDataForUI;
                        objD = objE;
                        sleepSettingDataForUI3 = sleepSettingDataForUI2;
                    }
                    return coroutine_suspended;
                }
                sleepSettingDataForUI.C(false);
                sleepSettingDataForUI.y(false);
                sleepSettingDataForUI.w(false);
                sleepSettingDataForUI.B(false);
                sleepSettingDataForUI.x(false);
                sleepSettingDataForUI.v(false);
            } else {
                sleepSettingDataForUI.F(pcj.t() && !W0());
                sleepSettingDataForUI.v(sleepSettingBean.c().isRestLinkageSleepMode());
            }
            sleepSettingDataForUI.O(sleepSettingBean.b().getSleepGoalTime());
            sleepSettingDataForUI.A(sleepSettingBean.a().getRemindTime());
            sleepSettingDataForUI.z(sleepSettingBean.a().isEnable());
            sleepSettingDataForUI.E(sleepSettingBean.d().getSleepRests().size());
            sleepSettingDataForUI.H(pcj.r());
            sleepSettingDataForUI.D(sleepSettingBean.c().isSyncSleepMode());
            sleepSettingDataForUI.J(pcj.o());
            sleepSettingDataForUI.L(pcj.v());
            sleepSettingDataForUI.M(sleepSettingDataForUI.getIsShowStayUp());
            sleepSettingDataForUI.P(sleepSettingBean.e().isEnable());
            sleepSettingDataForUI.Q(sleepSettingBean.e().getRemindTime());
            sleepSettingDataForUI.K(pcj.u());
            sleepSettingDataForUI.N(sleepSettingBean.g());
            f2b.o(this.TAG, "UIData=" + sleepSettingDataForUI);
            return sleepSettingDataForUI;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sleepSettingDataForUI5 = (SleepSettingDataForUI) sleepAndRemindSettingViewModel$createSleepSettingData$1.L$2;
                sleepSettingDataForUI6 = (SleepSettingDataForUI) sleepAndRemindSettingViewModel$createSleepSettingData$1.L$1;
                sleepSettingBean3 = (SleepSettingBean) sleepAndRemindSettingViewModel$createSleepSettingData$1.L$0;
                ResultKt.throwOnFailure(objD);
                sleepSettingDataForUI5.v(((Boolean) objD).booleanValue());
                sleepSettingBean = sleepSettingBean3;
                sleepSettingDataForUI = sleepSettingDataForUI6;
                sleepSettingDataForUI.O(sleepSettingBean.b().getSleepGoalTime());
                sleepSettingDataForUI.A(sleepSettingBean.a().getRemindTime());
                sleepSettingDataForUI.z(sleepSettingBean.a().isEnable());
                sleepSettingDataForUI.E(sleepSettingBean.d().getSleepRests().size());
                sleepSettingDataForUI.H(pcj.r());
                sleepSettingDataForUI.D(sleepSettingBean.c().isSyncSleepMode());
                sleepSettingDataForUI.J(pcj.o());
                sleepSettingDataForUI.L(pcj.v());
                sleepSettingDataForUI.M(sleepSettingDataForUI.getIsShowStayUp());
                sleepSettingDataForUI.P(sleepSettingBean.e().isEnable());
                sleepSettingDataForUI.Q(sleepSettingBean.e().getRemindTime());
                sleepSettingDataForUI.K(pcj.u());
                sleepSettingDataForUI.N(sleepSettingBean.g());
                f2b.o(this.TAG, "UIData=" + sleepSettingDataForUI);
                return sleepSettingDataForUI;
            }
            boolean z = sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$1;
            zS = sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$0;
            sleepSettingDataForUI4 = (SleepSettingDataForUI) sleepAndRemindSettingViewModel$createSleepSettingData$1.L$2;
            SleepSettingDataForUI sleepSettingDataForUI7 = (SleepSettingDataForUI) sleepAndRemindSettingViewModel$createSleepSettingData$1.L$1;
            sleepSettingBean2 = (SleepSettingBean) sleepAndRemindSettingViewModel$createSleepSettingData$1.L$0;
            ResultKt.throwOnFailure(objD);
            zC = z;
            sleepSettingDataForUI5 = sleepSettingDataForUI7;
            sleepSettingDataForUI4.x(((Boolean) objD).booleanValue());
            BedtimeModeHelper bedtimeModeHelper2 = this.bedtimeModeHelper;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.L$0 = sleepSettingBean2;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.L$1 = sleepSettingDataForUI5;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.L$2 = sleepSettingDataForUI5;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$0 = zS;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$1 = zC;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.label = 3;
            objD = bedtimeModeHelper2.f(sleepAndRemindSettingViewModel$createSleepSettingData$1);
            if (objD != coroutine_suspended) {
                sleepSettingDataForUI6 = sleepSettingDataForUI5;
                sleepSettingBean3 = sleepSettingBean2;
                sleepSettingDataForUI5.v(((Boolean) objD).booleanValue());
                sleepSettingBean = sleepSettingBean3;
                sleepSettingDataForUI = sleepSettingDataForUI6;
                sleepSettingDataForUI.O(sleepSettingBean.b().getSleepGoalTime());
                sleepSettingDataForUI.A(sleepSettingBean.a().getRemindTime());
                sleepSettingDataForUI.z(sleepSettingBean.a().isEnable());
                sleepSettingDataForUI.E(sleepSettingBean.d().getSleepRests().size());
                sleepSettingDataForUI.H(pcj.r());
                sleepSettingDataForUI.D(sleepSettingBean.c().isSyncSleepMode());
                sleepSettingDataForUI.J(pcj.o());
                sleepSettingDataForUI.L(pcj.v());
                sleepSettingDataForUI.M(sleepSettingDataForUI.getIsShowStayUp());
                sleepSettingDataForUI.P(sleepSettingBean.e().isEnable());
                sleepSettingDataForUI.Q(sleepSettingBean.e().getRemindTime());
                sleepSettingDataForUI.K(pcj.u());
                sleepSettingDataForUI.N(sleepSettingBean.g());
                f2b.o(this.TAG, "UIData=" + sleepSettingDataForUI);
                return sleepSettingDataForUI;
            }
            return coroutine_suspended;
        }
        boolean z2 = sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$1;
        zS = sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$0;
        sleepSettingDataForUI3 = (SleepSettingDataForUI) sleepAndRemindSettingViewModel$createSleepSettingData$1.L$2;
        sleepSettingDataForUI2 = (SleepSettingDataForUI) sleepAndRemindSettingViewModel$createSleepSettingData$1.L$1;
        SleepSettingBean sleepSettingBean4 = (SleepSettingBean) sleepAndRemindSettingViewModel$createSleepSettingData$1.L$0;
        ResultKt.throwOnFailure(objD);
        zC = z2;
        sleepSettingBean = sleepSettingBean4;
        sleepSettingDataForUI3.B(((Boolean) objD).booleanValue());
        BedtimeModeHelper bedtimeModeHelper3 = this.bedtimeModeHelper;
        sleepAndRemindSettingViewModel$createSleepSettingData$1.L$0 = sleepSettingBean;
        sleepAndRemindSettingViewModel$createSleepSettingData$1.L$1 = sleepSettingDataForUI2;
        sleepAndRemindSettingViewModel$createSleepSettingData$1.L$2 = sleepSettingDataForUI2;
        sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$0 = zS;
        sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$1 = zC;
        sleepAndRemindSettingViewModel$createSleepSettingData$1.label = 2;
        objD = bedtimeModeHelper3.d(sleepAndRemindSettingViewModel$createSleepSettingData$1);
        if (objD != coroutine_suspended) {
            sleepSettingDataForUI4 = sleepSettingDataForUI2;
            sleepSettingBean2 = sleepSettingBean;
            sleepSettingDataForUI5 = sleepSettingDataForUI4;
            sleepSettingDataForUI4.x(((Boolean) objD).booleanValue());
            BedtimeModeHelper bedtimeModeHelper22 = this.bedtimeModeHelper;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.L$0 = sleepSettingBean2;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.L$1 = sleepSettingDataForUI5;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.L$2 = sleepSettingDataForUI5;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$0 = zS;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.Z$1 = zC;
            sleepAndRemindSettingViewModel$createSleepSettingData$1.label = 3;
            objD = bedtimeModeHelper22.f(sleepAndRemindSettingViewModel$createSleepSettingData$1);
            if (objD != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @NotNull
    public final DeviceParam T0(@NotNull SavedStateHandle stateHandle) {
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        Bundle bundle = (Bundle) stateHandle.get("sleep_setting_bundle_key");
        if (bundle != null) {
            Object obj = bundle.get("setting_device_params");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.health.device.entity.DeviceParam");
            return (DeviceParam) obj;
        }
        f2b.g(this.TAG, "BaseSleepSetting getDevices  bundle is null ");
        String str = (String) stateHandle.get("currentMac");
        String str2 = (String) stateHandle.get("model");
        String str3 = (String) stateHandle.get("softVersion");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Sleep Setting need bundle and param key is RouterDataKeys.SLEEP_SETTING_BUNDLE_KEY");
        }
        DeviceParam deviceParam = new DeviceParam();
        deviceParam.deviceMac = str;
        deviceParam.deviceModel = str2;
        deviceParam.deviceVersion = str3;
        return deviceParam;
    }

    public final void U0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.deviceParam != null) {
            Intent intent = new Intent(context, (Class<?>) SleepAllRestActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("setting_device_params", this.deviceParam);
            intent.putExtra("sleep_setting_bundle_key", bundle);
            context.startActivity(intent);
        }
    }

    public final void V0(SavedStateHandle stateHandle) {
        DeviceParam deviceParamT0 = T0(stateHandle);
        this.deviceParam = deviceParamT0;
        ecj ecjVarM = ecj.m(deviceParamT0.deviceMac);
        Intrinsics.checkNotNullExpressionValue(ecjVarM, "getDefault(...)");
        this.sleepSettingMgr = ecjVarM;
        ecj ecjVar = null;
        if (ecjVarM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            ecjVarM = null;
        }
        ecjVarM.s();
        ecj ecjVar2 = this.sleepSettingMgr;
        if (ecjVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
        } else {
            ecjVar = ecjVar2;
        }
        ecjVar.h(this);
    }

    public final boolean W0() {
        String strB = pcj.b();
        Intrinsics.checkNotNull(strB);
        if (strB.length() == 0) {
            return false;
        }
        return ((Boolean) ur5.d(strB).a(new Function1() { // from class: com.oplus.aiunit.vision.eui
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SleepAndRemindSettingViewModel.X0((uv5) obj));
            }
        })).booleanValue();
    }

    public final void c1(final boolean enable) {
        f2b.o(this.TAG, "updateBedtimeModeSetting, enable=" + enable);
        Z(new Function1() { // from class: com.oplus.aiunit.vision.bui
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAndRemindSettingViewModel.d1(enable, this, (SleepSettingDataForUI) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.sw9
    public void d(@Nullable SportHealthSetting item, int code) {
        if (item == SportHealthSetting.USER_REST_NEW) {
            f2b.o(this.TAG, "Sleep setting page receive use rest changed");
            e1();
            return;
        }
        if (item == SportHealthSetting.SLEEP_MODEL_SETTINGS) {
            String str = this.TAG;
            ecj ecjVar = this.sleepSettingMgr;
            if (ecjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
                ecjVar = null;
            }
            f2b.o(str, "Update sleep mode sync state=" + ecjVar.n().c().isSyncSleepMode());
            Z(new Function1() { // from class: com.oplus.aiunit.vision.dui
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SleepAndRemindSettingViewModel.b1(this.i, (SleepSettingDataForUI) obj);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.qj1
    public void e(@NotNull BedtimeSettingType type, final boolean value) {
        Intrinsics.checkNotNullParameter(type, "type");
        f2b.o(this.TAG, "On bedtime setting changed, type=" + type + " value=" + value);
        int i = a.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            Z(new Function1() { // from class: com.oplus.aiunit.vision.gui
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SleepAndRemindSettingViewModel.Y0(value, (SleepSettingDataForUI) obj);
                }
            });
        } else if (i == 2) {
            Z(new Function1() { // from class: com.oplus.aiunit.vision.hui
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SleepAndRemindSettingViewModel.Z0(value, (SleepSettingDataForUI) obj);
                }
            });
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Z(new Function1() { // from class: com.oplus.aiunit.vision.iui
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SleepAndRemindSettingViewModel.a1(value, (SleepSettingDataForUI) obj);
                }
            });
        }
    }

    public final void e1() {
        Z(new Function1() { // from class: com.oplus.aiunit.vision.fui
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepAndRemindSettingViewModel.f1(this.i, (SleepSettingDataForUI) obj);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        ecj ecjVar = this.sleepSettingMgr;
        if (ecjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            ecjVar = null;
        }
        ecjVar.A(this);
        if (this.isReceiverRegistered) {
            orf.c(jf8.a(), this.sleepSettingChangedReceiver);
            this.isReceiverRegistered = false;
        }
        this.bedtimeModeHelper.h();
        lo4.devicePrimary.nodeApi.e(this);
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        c1(true);
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        c1(false);
    }

    @Nullable
    public final Object y0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ecj ecjVar = this.sleepSettingMgr;
        ecj ecjVar2 = null;
        if (ecjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            ecjVar = null;
        }
        if (ecjVar.n().d().getSleepRests().isEmpty() && z) {
            xt7.l(R$string.device_settings_rest_non);
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
        } else if (pcj.s()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("BedMode"), null, new SleepAndRemindSettingViewModel$changeAccordRestSwitch$2$1(cancellableContinuationImpl, this, z, null), 2, null);
        } else {
            ecj ecjVar3 = this.sleepSettingMgr;
            if (ecjVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sleepSettingMgr");
            } else {
                ecjVar2 = ecjVar3;
            }
            SleepModelSettings sleepModelSettingsM4830clone = ecjVar2.n().c().m4830clone();
            Intrinsics.checkNotNullExpressionValue(sleepModelSettingsM4830clone, "clone(...)");
            sleepModelSettingsM4830clone.setAccordRestSwitch(bbo.g(z));
            sleepModelSettingsM4830clone.setTimestamp(System.currentTimeMillis() / 1000);
            String dbJSON = sleepModelSettingsM4830clone.toDbJSON();
            SportHealthSetting sportHealthSetting = SportHealthSetting.SLEEP_MODEL_SETTINGS;
            Intrinsics.checkNotNull(dbJSON);
            H0(sportHealthSetting, dbJSON, new b(sleepModelSettingsM4830clone, cancellableContinuationImpl, z));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final Object z0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (pcj.s()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("BedMode"), null, new SleepAndRemindSettingViewModel$changeAutoRecognizeSwitch$2$1(cancellableContinuationImpl, this, z, null), 2, null);
        } else {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
