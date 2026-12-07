package com.heytap.health.settings.watch.display;

import com.heytap.health.protocol.dm.DMProto$AodSetting;
import com.oplus.aiunit.vision.f2b;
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
@DebugMetadata(c = "com.heytap.health.settings.watch.display.DisplaySettingViewModel$changeAodSetting$1", f = "DisplaySettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class DisplaySettingViewModel$changeAodSetting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $mac;
    final /* synthetic */ DMProto$AodSetting $setting;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DisplaySettingViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.settings.watch.display.DisplaySettingViewModel$changeAodSetting$1$1", f = "DisplaySettingViewModel.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.settings.watch.display.DisplaySettingViewModel$changeAodSetting$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        final /* synthetic */ DMProto$AodSetting $setting;
        int label;
        final /* synthetic */ DisplaySettingViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, DMProto$AodSetting dMProto$AodSetting, DisplaySettingViewModel displaySettingViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mac = str;
            this.$setting = dMProto$AodSetting;
            this.this$0 = displaySettingViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$mac, this.$setting, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$mac;
                DMProto$AodSetting dMProto$AodSetting = this.$setting;
                this.label = 1;
                obj = DisplaySettingRepositoryKt.e(str, dMProto$AodSetting, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 100000) {
                this.this$0.B(this.$mac, this.$setting);
                f2b.o(this.this$0.TAG, "Post aod setting");
                this.this$0.u().postValue(this.$setting);
            } else {
                DMProto$AodSetting value = this.this$0.u().getValue();
                if (value != null) {
                    this.this$0.u().postValue(value);
                }
                this.this$0.v().postValue(Boxing.boxInt(iIntValue));
                f2b.g(this.this$0.TAG, "Send aod setting to device fail " + iIntValue);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplaySettingViewModel$changeAodSetting$1(String str, DMProto$AodSetting dMProto$AodSetting, DisplaySettingViewModel displaySettingViewModel, Continuation<? super DisplaySettingViewModel$changeAodSetting$1> continuation) {
        super(2, continuation);
        this.$mac = str;
        this.$setting = dMProto$AodSetting;
        this.this$0 = displaySettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DisplaySettingViewModel$changeAodSetting$1 displaySettingViewModel$changeAodSetting$1 = new DisplaySettingViewModel$changeAodSetting$1(this.$mac, this.$setting, this.this$0, continuation);
        displaySettingViewModel$changeAodSetting$1.L$0 = obj;
        return displaySettingViewModel$changeAodSetting$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new AnonymousClass1(this.$mac, this.$setting, this.this$0, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DisplaySettingViewModel$changeAodSetting$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
