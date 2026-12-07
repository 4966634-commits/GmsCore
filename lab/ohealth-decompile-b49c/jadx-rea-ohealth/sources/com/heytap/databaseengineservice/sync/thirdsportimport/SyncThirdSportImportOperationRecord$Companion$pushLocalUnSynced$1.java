package com.heytap.databaseengineservice.sync.thirdsportimport;

import com.oplus.aiunit.vision.wm4;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.thirdsportimport.SyncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1", f = "SyncThirdSportImportOperationRecord.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class SyncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $ssoid;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1(String str, Continuation<? super SyncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1> continuation) {
        super(2, continuation);
        this.$ssoid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SyncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1 syncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1 = new SyncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1(this.$ssoid, continuation);
        syncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1.L$0 = obj;
        return syncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$ssoid;
        try {
            Result.Companion companion = Result.INSTANCE;
            SyncThirdSportImportOperationRecord.INSTANCE.c(str);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            wm4.a("syncThirdSportImportOperationRecord", "pushLocalUnSynced finished");
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            wm4.b("syncThirdSportImportOperationRecord", "pushLocalUnSynced error: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SyncThirdSportImportOperationRecord$Companion$pushLocalUnSynced$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
