package com.heytap.health.zxing.analyzer;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.b5f;
import com.oplus.aiunit.vision.cqh;
import com.oplus.aiunit.vision.fs2;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.r7a;
import com.oplus.aiunit.vision.tfd;
import com.oplus.aiunit.vision.x21;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.zxing.analyzer.QRCodeAnalyzer$parsePhoto$2", f = "QRCodeAnalyzer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class QRCodeAnalyzer$parsePhoto$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    int label;
    final /* synthetic */ QRCodeAnalyzer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRCodeAnalyzer$parsePhoto$2(Bitmap bitmap, QRCodeAnalyzer qRCodeAnalyzer, Continuation<? super QRCodeAnalyzer$parsePhoto$2> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.this$0 = qRCodeAnalyzer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4$lambda$1(QRCodeAnalyzer qRCodeAnalyzer, List list) {
        String strC;
        if (list.size() <= 0 || (strC = ((x21) list.get(0)).c()) == null || strC.length() == 0) {
            fs2.b(qRCodeAnalyzer.TAG, "result error:" + list);
            qRCodeAnalyzer.qrResultCallback.P0(new cqh());
        } else {
            b5f b5fVar = qRCodeAnalyzer.qrResultCallback;
            cqh cqhVar = new cqh();
            cqhVar.e(((x21) list.get(0)).c());
            b5fVar.P0(cqhVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$4$lambda$3(QRCodeAnalyzer qRCodeAnalyzer, Exception exc) {
        fs2.b(qRCodeAnalyzer.TAG, "parsePhoto error " + exc.getMessage());
        qRCodeAnalyzer.qrResultCallback.P0(new cqh());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QRCodeAnalyzer$parsePhoto$2(this.$bitmap, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        Object objD;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Bitmap bitmap = this.$bitmap;
        final QRCodeAnalyzer qRCodeAnalyzer = this.this$0;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (bitmap == null) {
                objD = Boxing.boxBoolean(qRCodeAnalyzer.qrResultCallback.P0(new cqh()));
            } else {
                r7a r7aVarA = r7a.a(bitmap, 0);
                Intrinsics.checkNotNullExpressionValue(r7aVarA, "fromBitmap(...)");
                nkm<List<x21>> nkmVarE0 = qRCodeAnalyzer.barScanner.e0(r7aVarA);
                final Function1 function1 = new Function1() { // from class: com.heytap.health.zxing.analyzer.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return QRCodeAnalyzer$parsePhoto$2.invokeSuspend$lambda$4$lambda$1(qRCodeAnalyzer, (List) obj2);
                    }
                };
                objD = nkmVarE0.f(new qgd() { // from class: com.heytap.health.zxing.analyzer.b
                    @Override // com.oplus.aiunit.vision.qgd
                    public final void onSuccess(Object obj2) {
                        function1.invoke(obj2);
                    }
                }).d(new tfd() { // from class: com.heytap.health.zxing.analyzer.c
                    @Override // com.oplus.aiunit.vision.tfd
                    public final void onFailure(Exception exc) {
                        QRCodeAnalyzer$parsePhoto$2.invokeSuspend$lambda$4$lambda$3(qRCodeAnalyzer, exc);
                    }
                });
                Intrinsics.checkNotNull(objD);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(objD);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        QRCodeAnalyzer qRCodeAnalyzer2 = this.this$0;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            fs2.b(qRCodeAnalyzer2.TAG, "parsePhoto error " + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((QRCodeAnalyzer$parsePhoto$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
