package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.HeartRateSettingViewModel$switchHeartRateDetectWithDialog$2", f = "HeartRateSettingUI.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_DTS_HD}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class HeartRateSettingViewModel$switchHeartRateDetectWithDialog$2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ int $type;
    int label;
    final /* synthetic */ HeartRateSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartRateSettingViewModel$switchHeartRateDetectWithDialog$2(HeartRateSettingViewModel heartRateSettingViewModel, boolean z, int i, Continuation<? super HeartRateSettingViewModel$switchHeartRateDetectWithDialog$2> continuation) {
        super(1, continuation);
        this.this$0 = heartRateSettingViewModel;
        this.$enable = z;
        this.$type = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HeartRateSettingViewModel$switchHeartRateDetectWithDialog$2(this.this$0, this.$enable, this.$type, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        HeartRateSettingViewModel heartRateSettingViewModel = this.this$0;
        boolean z = this.$enable;
        int i2 = this.$type;
        this.label = 1;
        Object objJ0 = heartRateSettingViewModel.J0(z, i2, this);
        return objJ0 == coroutine_suspended ? coroutine_suspended : objJ0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((HeartRateSettingViewModel$switchHeartRateDetectWithDialog$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
