package com.heytap.health.watchface.business.creation.category.template.util;

import android.content.Context;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.util.TemplateLaunchGuider$navigateFromCreationRecord$2", f = "TemplateLaunchGuider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateLaunchGuider$navigateFromCreationRecord$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Proto.DeviceInfo $deviceInfo;
    final /* synthetic */ String $packageName;
    final /* synthetic */ String $templateId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateLaunchGuider$navigateFromCreationRecord$2(Proto.DeviceInfo deviceInfo, String str, String str2, Context context, Continuation<? super TemplateLaunchGuider$navigateFromCreationRecord$2> continuation) {
        super(2, continuation);
        this.$deviceInfo = deviceInfo;
        this.$templateId = str;
        this.$packageName = str2;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateLaunchGuider$navigateFromCreationRecord$2(this.$deviceInfo, this.$templateId, this.$packageName, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return TemplateLaunchGuider.e(TemplateLaunchGuider.a, this.$deviceInfo, this.$templateId, this.$packageName, null, 8, null).navigation(this.$context);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((TemplateLaunchGuider$navigateFromCreationRecord$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
