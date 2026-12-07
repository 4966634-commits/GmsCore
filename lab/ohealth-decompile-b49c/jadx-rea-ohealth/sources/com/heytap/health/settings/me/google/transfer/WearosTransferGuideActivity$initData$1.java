package com.heytap.health.settings.me.google.transfer;

import android.view.View;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.zza;
import com.google.android.libraries.wear.companion.accounts.GetAccountsError;
import com.google.android.libraries.wear.companion.accounts.GoogleAccount;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingAvailability;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.google.transfer.WearosTransferGuideActivity$initData$1;
import com.heytap.health.watchpair.R$drawable;
import com.oplus.aiunit.vision.gp4;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.me.google.transfer.WearosTransferGuideActivity$initData$1", f = "WearosTransferGuideActivity.kt", i = {0}, l = {220}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class WearosTransferGuideActivity$initData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WearosTransferGuideActivity this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.settings.me.google.transfer.WearosTransferGuideActivity$initData$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements FlowCollector {
        public final /* synthetic */ WearosTransferGuideActivity i;
        public final /* synthetic */ CoroutineScope j;

        public AnonymousClass2(WearosTransferGuideActivity wearosTransferGuideActivity, CoroutineScope coroutineScope) {
            this.i = wearosTransferGuideActivity;
            this.j = coroutineScope;
        }

        public static final void d(WearosTransferGuideActivity wearosTransferGuideActivity, View view) {
            wearosTransferGuideActivity.finish();
        }

        public static final void e(WearosTransferGuideActivity wearosTransferGuideActivity, View view) {
            wearosTransferGuideActivity.finish();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(PhoneSwitchingAvailability phoneSwitchingAvailability, Continuation<? super Unit> continuation) {
            WearosTransferGuideActivity$initData$1$2$emit$1 wearosTransferGuideActivity$initData$1$2$emit$1;
            List list;
            if (continuation instanceof WearosTransferGuideActivity$initData$1$2$emit$1) {
                wearosTransferGuideActivity$initData$1$2$emit$1 = (WearosTransferGuideActivity$initData$1$2$emit$1) continuation;
                int i = wearosTransferGuideActivity$initData$1$2$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    wearosTransferGuideActivity$initData$1$2$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    wearosTransferGuideActivity$initData$1$2$emit$1 = new WearosTransferGuideActivity$initData$1$2$emit$1(this, continuation);
                }
            }
            Object objFirst = wearosTransferGuideActivity$initData$1$2$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = wearosTransferGuideActivity$initData$1$2$emit$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objFirst);
                String str = this.i.TAG;
                String strName = phoneSwitchingAvailability.name();
                Watch watch = this.i.currWatch;
                if (watch == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currWatch");
                    watch = null;
                }
                Result<List<GoogleAccount>, GetAccountsError> currentValue = watch.getGoogleAccountsModel().getGoogleAccounts().getCurrentValue();
                if (currentValue != null) {
                    Object zza = currentValue.getZza();
                    if (zza instanceof zza) {
                        zza = null;
                    }
                    list = (List) zza;
                } else {
                    list = null;
                }
                gp4.d(str, "phoneSwitchingAvailability:" + strName + " " + list);
                String strName2 = phoneSwitchingAvailability.name();
                if (Intrinsics.areEqual(strName2, "UNSUPPORTED_PHONE")) {
                    WearosTransferGuideActivity wearosTransferGuideActivity = this.i;
                    int i3 = R$drawable.oobe_fail_error;
                    String string = wearosTransferGuideActivity.getString(R$string.settings_transfer_fail_title);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = this.i.getString(R$string.settings_transfer_phone_unsupport);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = this.i.getString(com.heytap.health.base.R$string.lib_base_dialog_confirm);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    final WearosTransferGuideActivity wearosTransferGuideActivity2 = this.i;
                    WearosTransferGuideActivity.Na(wearosTransferGuideActivity, i3, string, string2, string3, "", new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ubp
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            WearosTransferGuideActivity$initData$1.AnonymousClass2.d(wearosTransferGuideActivity2, view);
                        }
                    }, null, 64, null);
                } else if (Intrinsics.areEqual(strName2, "UNAVAILABLE")) {
                    WearosTransferGuideActivity wearosTransferGuideActivity3 = this.i;
                    int i4 = R$drawable.oobe_fail_error;
                    String string4 = wearosTransferGuideActivity3.getString(R$string.settings_transfer_fail_title);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String string5 = this.i.getString(R$string.settings_transfer_watch_unavailable);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String string6 = this.i.getString(com.heytap.health.base.R$string.lib_base_dialog_confirm);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    final WearosTransferGuideActivity wearosTransferGuideActivity4 = this.i;
                    WearosTransferGuideActivity.Na(wearosTransferGuideActivity3, i4, string4, string5, string6, "", new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vbp
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            WearosTransferGuideActivity$initData$1.AnonymousClass2.e(wearosTransferGuideActivity4, view);
                        }
                    }, null, 64, null);
                } else {
                    Watch watch2 = this.i.currWatch;
                    if (watch2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currWatch");
                        watch2 = null;
                    }
                    Flow<Result<List<GoogleAccount>, GetAccountsError>> flow = watch2.getGoogleAccountsModel().getGoogleAccounts().toFlow();
                    wearosTransferGuideActivity$initData$1$2$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(phoneSwitchingAvailability);
                    wearosTransferGuideActivity$initData$1$2$emit$1.label = 1;
                    objFirst = FlowKt.first(flow, wearosTransferGuideActivity$initData$1$2$emit$1);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                CoroutineScopeKt.cancel$default(this.j, null, 1, null);
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFirst);
            Object zza2 = ((Result) objFirst).getZza();
            if (zza2 instanceof zza) {
                zza2 = null;
            }
            Collection collection = (Collection) zza2;
            if (collection == null || collection.isEmpty()) {
                this.i.Pa();
            } else {
                this.i.Oa();
            }
            CoroutineScopeKt.cancel$default(this.j, null, 1, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WearosTransferGuideActivity$initData$1(WearosTransferGuideActivity wearosTransferGuideActivity, Continuation<? super WearosTransferGuideActivity$initData$1> continuation) {
        super(2, continuation);
        this.this$0 = wearosTransferGuideActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(WearosTransferGuideActivity wearosTransferGuideActivity, PhoneSwitchingAvailability phoneSwitchingAvailability, PhoneSwitchingAvailability phoneSwitchingAvailability2) {
        gp4.d(wearosTransferGuideActivity.TAG, "phoneSwitchingAvailability distinctUntilChanged,old:" + phoneSwitchingAvailability.name() + " new:" + phoneSwitchingAvailability2.name());
        return phoneSwitchingAvailability == phoneSwitchingAvailability2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WearosTransferGuideActivity$initData$1 wearosTransferGuideActivity$initData$1 = new WearosTransferGuideActivity$initData$1(this.this$0, continuation);
        wearosTransferGuideActivity$initData$1.L$0 = obj;
        return wearosTransferGuideActivity$initData$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Watch watch = this.this$0.currWatch;
            if (watch == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currWatch");
                watch = null;
            }
            Flow<PhoneSwitchingAvailability> flow = watch.getPhoneSwitchingModel().getPhoneSwitchingAvailability().toFlow();
            final WearosTransferGuideActivity wearosTransferGuideActivity = this.this$0;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(flow, new Function2() { // from class: com.heytap.health.settings.me.google.transfer.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Boolean.valueOf(WearosTransferGuideActivity$initData$1.invokeSuspend$lambda$0(wearosTransferGuideActivity, (PhoneSwitchingAvailability) obj2, (PhoneSwitchingAvailability) obj3));
                }
            });
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, coroutineScope);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            if (flowDistinctUntilChanged.collect(anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WearosTransferGuideActivity$initData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
