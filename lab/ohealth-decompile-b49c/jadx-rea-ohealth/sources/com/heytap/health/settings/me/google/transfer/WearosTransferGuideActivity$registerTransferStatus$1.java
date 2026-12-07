package com.heytap.health.settings.me.google.transfer;

import android.view.View;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingStatus;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$string;
import com.heytap.health.watchpair.R$drawable;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/google/android/libraries/wear/companion/phoneswitching/PhoneSwitchingStatus;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.me.google.transfer.WearosTransferGuideActivity$registerTransferStatus$1", f = "WearosTransferGuideActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WearosTransferGuideActivity$registerTransferStatus$1 extends SuspendLambda implements Function2<PhoneSwitchingStatus, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WearosTransferGuideActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WearosTransferGuideActivity$registerTransferStatus$1(WearosTransferGuideActivity wearosTransferGuideActivity, Continuation<? super WearosTransferGuideActivity$registerTransferStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = wearosTransferGuideActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(View view) {
        u1.c().a("/app/MainActivity").withBoolean("from_oobe", true).withFlags(335544320).navigation();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WearosTransferGuideActivity$registerTransferStatus$1 wearosTransferGuideActivity$registerTransferStatus$1 = new WearosTransferGuideActivity$registerTransferStatus$1(this.this$0, continuation);
        wearosTransferGuideActivity$registerTransferStatus$1.L$0 = obj;
        return wearosTransferGuideActivity$registerTransferStatus$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PhoneSwitchingStatus phoneSwitchingStatus, Continuation<? super Unit> continuation) {
        return ((WearosTransferGuideActivity$registerTransferStatus$1) create(phoneSwitchingStatus, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PhoneSwitchingStatus phoneSwitchingStatus = (PhoneSwitchingStatus) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        gp4.d(this.this$0.TAG, "phoneSwitchingStatus " + phoneSwitchingStatus.name());
        String strName = phoneSwitchingStatus.name();
        if (Intrinsics.areEqual(strName, "ABORTED")) {
            ip4 ip4Var = lo4.managerApi;
            UserDeviceInfo userDeviceInfo = this.this$0.currActiveDevice;
            if (userDeviceInfo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currActiveDevice");
                userDeviceInfo = null;
            }
            ip4Var.connectDeviceByMac(new ConnectParams(userDeviceInfo.getMac(), "transfer aborted"));
            ip4Var.disableTryConnect(false, "transfer aborted");
            WearosTransferGuideActivity wearosTransferGuideActivity = this.this$0;
            int i = R$drawable.oobe_fail_error;
            String string = wearosTransferGuideActivity.getString(R$string.settings_transfer_cancel);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = this.this$0.getString(R$string.settings_transfer_cancel_tips);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = this.this$0.getString(com.heytap.health.base.R$string.lib_base_dialog_confirm);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            final WearosTransferGuideActivity wearosTransferGuideActivity2 = this.this$0;
            WearosTransferGuideActivity.Na(wearosTransferGuideActivity, i, string, string2, string3, "", new View.OnClickListener() { // from class: com.heytap.health.settings.me.google.transfer.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wearosTransferGuideActivity2.finish();
                }
            }, null, 64, null);
        } else if (Intrinsics.areEqual(strName, "COMPLETED")) {
            WearosTransferGuideActivity wearosTransferGuideActivity3 = this.this$0;
            int i2 = R$drawable.oobe_img_done;
            String string4 = wearosTransferGuideActivity3.getString(R$string.settings_transfer_done_title);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String string5 = this.this$0.getString(R$string.settings_transfer_done_tips);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String string6 = this.this$0.getString(com.heytap.health.watchpair.R$string.oobe_setting_weight_done);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            WearosTransferGuideActivity.Na(wearosTransferGuideActivity3, i2, string4, string5, string6, "", new View.OnClickListener() { // from class: com.heytap.health.settings.me.google.transfer.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WearosTransferGuideActivity$registerTransferStatus$1.invokeSuspend$lambda$1(view);
                }
            }, null, 64, null);
        }
        return Unit.INSTANCE;
    }
}
