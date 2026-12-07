package com.heytap.health.watchpair.parentalcontrol.fragment;

import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.preference.HealthGreyPreferenceCategory;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.parentalcontrol.ParentalControlViewModel;
import com.oplus.aiunit.vision.ResultWrapper;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.iin;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.fragment.SettingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1", f = "SettingParentalControlFragment.kt", i = {0}, l = {81}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class SettingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ResultWrapper<Boolean> $resultWrapper;
    final /* synthetic */ boolean $sendStatus;
    final /* synthetic */ COUISwitchLoadingPreference $switchPreference;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SettingParentalControlFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.fragment.SettingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1$1", f = "SettingParentalControlFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchpair.parentalcontrol.fragment.SettingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $result;
        final /* synthetic */ ResultWrapper<Boolean> $resultWrapper;
        final /* synthetic */ boolean $sendStatus;
        final /* synthetic */ COUISwitchLoadingPreference $switchPreference;
        int label;
        final /* synthetic */ SettingParentalControlFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(COUISwitchLoadingPreference cOUISwitchLoadingPreference, boolean z, ResultWrapper<Boolean> resultWrapper, boolean z2, SettingParentalControlFragment settingParentalControlFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$switchPreference = cOUISwitchLoadingPreference;
            this.$result = z;
            this.$resultWrapper = resultWrapper;
            this.$sendStatus = z2;
            this.this$0 = settingParentalControlFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$switchPreference, this.$result, this.$resultWrapper, this.$sendStatus, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$switchPreference.j();
            if (this.$result) {
                this.$resultWrapper.b(Boxing.boxBoolean(this.$sendStatus));
                if (this.$sendStatus) {
                    this.this$0.p0();
                } else {
                    HealthGreyPreferenceCategory healthGreyPreferenceCategory = (HealthGreyPreferenceCategory) this.this$0.getPreferenceScreen().findPreference(this.this$0.getPREFERENCE_APPLIST());
                    if (healthGreyPreferenceCategory != null) {
                        this.this$0.getPreferenceScreen().removePreference(healthGreyPreferenceCategory);
                    }
                }
            } else {
                this.$switchPreference.setChecked(!this.$sendStatus);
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
    public SettingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1(SettingParentalControlFragment settingParentalControlFragment, boolean z, COUISwitchLoadingPreference cOUISwitchLoadingPreference, ResultWrapper<Boolean> resultWrapper, Continuation<? super SettingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1> continuation) {
        super(2, continuation);
        this.this$0 = settingParentalControlFragment;
        this.$sendStatus = z;
        this.$switchPreference = cOUISwitchLoadingPreference;
        this.$resultWrapper = resultWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SettingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1 settingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1 = new SettingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1(this.this$0, this.$sendStatus, this.$switchPreference, this.$resultWrapper, continuation);
        settingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1.L$0 = obj;
        return settingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ParentalControlViewModel parentalControlViewModelN0 = this.this$0.n0();
            boolean z = this.$sendStatus;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = parentalControlViewModelN0.u(z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.$switchPreference, ((Boolean) obj).booleanValue(), this.$resultWrapper, this.$sendStatus, this.this$0, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingParentalControlFragment$onViewCreated$1$3$onStartLoading$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
