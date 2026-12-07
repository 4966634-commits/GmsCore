package com.heytap.health.data_migration.connect;

import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.o6b;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.data_migration.connect.SocketHandler$readFile$2", f = "SocketHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SocketHandler$readFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $hasMd5;
    final /* synthetic */ String $md5;
    final /* synthetic */ File $outputFile;
    int label;
    final /* synthetic */ SocketHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketHandler$readFile$2(boolean z, SocketHandler socketHandler, File file, String str, Continuation<? super SocketHandler$readFile$2> continuation) {
        super(2, continuation);
        this.$hasMd5 = z;
        this.this$0 = socketHandler;
        this.$outputFile = file;
        this.$md5 = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocketHandler$readFile$2(this.$hasMd5, this.this$0, this.$outputFile, this.$md5, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$hasMd5) {
            String strC = o6b.c(this.$outputFile);
            boolean zEquals = Objects.equals(strC, this.$md5);
            f2b.c("SocketHandler", "readFile receiveFileMd5 = " + strC + ", same = " + zEquals);
            if (zEquals) {
                this.this$0.listener.a(this.$outputFile);
            } else {
                this.this$0.listener.d(this.$outputFile);
                Boxing.boxBoolean(this.$outputFile.delete());
            }
        } else {
            this.this$0.listener.a(this.$outputFile);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SocketHandler$readFile$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
