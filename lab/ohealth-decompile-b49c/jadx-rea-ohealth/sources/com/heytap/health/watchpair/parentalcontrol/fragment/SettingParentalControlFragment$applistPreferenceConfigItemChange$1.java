package com.heytap.health.watchpair.parentalcontrol.fragment;

import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.parentalcontrol.ParentalControlViewModel;
import com.oplus.aiunit.vision.ParentalControlsItemBean;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.iin;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.fragment.SettingParentalControlFragment$applistPreferenceConfigItemChange$1", f = "SettingParentalControlFragment.kt", i = {0, 0, 0}, l = {FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE}, m = "invokeSuspend", n = {"$this$launch", "mutableListOf", "cloneItem"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class SettingParentalControlFragment$applistPreferenceConfigItemChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ParentalControlsItemBean $itemBean;
    final /* synthetic */ COUISwitchLoadingPreference $itemPreference;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SettingParentalControlFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.fragment.SettingParentalControlFragment$applistPreferenceConfigItemChange$1$1", f = "SettingParentalControlFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchpair.parentalcontrol.fragment.SettingParentalControlFragment$applistPreferenceConfigItemChange$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ParentalControlsItemBean $cloneItem;
        final /* synthetic */ ParentalControlsItemBean $itemBean;
        final /* synthetic */ COUISwitchLoadingPreference $itemPreference;
        final /* synthetic */ boolean $result;
        int label;
        final /* synthetic */ SettingParentalControlFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(COUISwitchLoadingPreference cOUISwitchLoadingPreference, boolean z, ParentalControlsItemBean parentalControlsItemBean, ParentalControlsItemBean parentalControlsItemBean2, SettingParentalControlFragment settingParentalControlFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$itemPreference = cOUISwitchLoadingPreference;
            this.$result = z;
            this.$itemBean = parentalControlsItemBean;
            this.$cloneItem = parentalControlsItemBean2;
            this.this$0 = settingParentalControlFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$itemPreference, this.$result, this.$itemBean, this.$cloneItem, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$itemPreference.j();
            if (this.$result) {
                this.$itemBean.g(this.$cloneItem.getEnable());
            } else {
                this.$itemPreference.setChecked(!this.$cloneItem.getEnable());
                int iC = f46.a(this.this$0.getCom.heytap.accessory.pair.seeker.IDeviceEvent.FLAG_MAC java.lang.String()).C(true);
                if (iC == -1) {
                    iin.e(this.this$0.getString(R$string.settings_operation_failed));
                } else {
                    iin.e(this.this$0.getString(iC));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingParentalControlFragment$applistPreferenceConfigItemChange$1(ParentalControlsItemBean parentalControlsItemBean, SettingParentalControlFragment settingParentalControlFragment, COUISwitchLoadingPreference cOUISwitchLoadingPreference, Continuation<? super SettingParentalControlFragment$applistPreferenceConfigItemChange$1> continuation) {
        super(2, continuation);
        this.$itemBean = parentalControlsItemBean;
        this.this$0 = settingParentalControlFragment;
        this.$itemPreference = cOUISwitchLoadingPreference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SettingParentalControlFragment$applistPreferenceConfigItemChange$1 settingParentalControlFragment$applistPreferenceConfigItemChange$1 = new SettingParentalControlFragment$applistPreferenceConfigItemChange$1(this.$itemBean, this.this$0, this.$itemPreference, continuation);
        settingParentalControlFragment$applistPreferenceConfigItemChange$1.L$0 = obj;
        return settingParentalControlFragment$applistPreferenceConfigItemChange$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ParentalControlsItemBean parentalControlsItemBean;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            ParentalControlsItemBean parentalControlsItemBeanB = ParentalControlsItemBean.b(this.$itemBean, null, null, false, false, 15, null);
            parentalControlsItemBeanB.g(!parentalControlsItemBeanB.getEnable());
            arrayList.add(parentalControlsItemBeanB);
            ParentalControlViewModel parentalControlViewModelN0 = this.this$0.n0();
            this.L$0 = coroutineScope;
            this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
            this.L$2 = parentalControlsItemBeanB;
            this.label = 1;
            obj = parentalControlViewModelN0.t(arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            parentalControlsItemBean = parentalControlsItemBeanB;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ParentalControlsItemBean parentalControlsItemBean2 = (ParentalControlsItemBean) this.L$2;
            ResultKt.throwOnFailure(obj);
            parentalControlsItemBean = parentalControlsItemBean2;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.$itemPreference, ((Boolean) obj).booleanValue(), this.$itemBean, parentalControlsItemBean, this.this$0, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingParentalControlFragment$applistPreferenceConfigItemChange$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
