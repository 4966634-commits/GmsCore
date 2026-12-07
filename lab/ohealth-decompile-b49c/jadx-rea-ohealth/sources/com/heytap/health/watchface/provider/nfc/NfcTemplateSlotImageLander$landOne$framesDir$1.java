package com.heytap.health.watchface.provider.nfc;

import android.content.Context;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.rsc;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.provider.nfc.NfcTemplateSlotImageLander$landOne$framesDir$1", f = "NfcTemplateSlotImageLander.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class NfcTemplateSlotImageLander$landOne$framesDir$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ int $screenHeight;
    final /* synthetic */ int $screenWidth;
    final /* synthetic */ File $trimFile;
    final /* synthetic */ File $videoDir;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NfcTemplateSlotImageLander$landOne$framesDir$1(File file, File file2, int i, int i2, Continuation<? super NfcTemplateSlotImageLander$landOne$framesDir$1> continuation) {
        super(2, continuation);
        this.$trimFile = file;
        this.$videoDir = file2;
        this.$screenWidth = i;
        this.$screenHeight = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NfcTemplateSlotImageLander$landOne$framesDir$1(this.$trimFile, this.$videoDir, this.$screenWidth, this.$screenHeight, continuation);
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
        rsc rscVar = rsc.a;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        File file = this.$trimFile;
        File file2 = this.$videoDir;
        int i2 = this.$screenWidth;
        int i3 = this.$screenHeight;
        this.label = 1;
        Object objA = rscVar.a(contextA, file, file2, i2, i3, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((NfcTemplateSlotImageLander$landOne$framesDir$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
