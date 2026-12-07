package com.heytap.health.watchface.business.creation.category.template.preview.session;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue$flush$1", f = "PreviewCommandQueue.kt", i = {0, 0, 0, 0}, l = {58}, m = "invokeSuspend", n = {"$this$launch", "cmd", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-PreviewCommandQueue$flush$1$1"}, s = {"L$0", "L$1", "L$2", "I$0"})
@SourceDebugExtension({"SMAP\nPreviewCommandQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewCommandQueue.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/PreviewCommandQueue$flush$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
/* loaded from: classes2.dex */
public final class PreviewCommandQueue$flush$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PreviewCommandQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewCommandQueue$flush$1(PreviewCommandQueue previewCommandQueue, Continuation<? super PreviewCommandQueue$flush$1> continuation) {
        super(2, continuation);
        this.this$0 = previewCommandQueue;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PreviewCommandQueue$flush$1 previewCommandQueue$flush$1 = new PreviewCommandQueue$flush$1(this.this$0, continuation);
        previewCommandQueue$flush$1.L$0 = obj;
        return previewCommandQueue$flush$1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x0032
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0085 -> B:22:0x0088). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 1
            if (r2 == 0) goto L25
            if (r2 != r3) goto L1d
            java.lang.Object r2 = r5.L$2
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            java.lang.Object r2 = r5.L$1
            com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue$a r2 = (com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue.Command) r2
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L1b
            goto L88
        L1b:
            r6 = move-exception
            goto L8e
        L1d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L25:
            kotlin.ResultKt.throwOnFailure(r6)
        L28:
            com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue r6 = r5.this$0
            kotlin.collections.ArrayDeque r6 = com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue.b(r6)
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L98
            com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue r6 = r5.this$0
            kotlin.jvm.functions.Function0 r6 = com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue.c(r6)
            java.lang.Object r6 = r6.invoke()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L98
            com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue r6 = r5.this$0
            kotlin.collections.ArrayDeque r6 = com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue.b(r6)
            java.lang.Object r6 = r6.removeFirst()
            com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue$a r6 = (com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue.Command) r6
            int r2 = r6.getGeneration()
            com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue r4 = r5.this$0
            kotlin.jvm.functions.Function0 r4 = com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue.a(r4)
            java.lang.Object r4 = r4.invoke()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r2 != r4) goto L28
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L1b
            kotlin.jvm.functions.Function1 r2 = r6.a()     // Catch: java.lang.Throwable -> L1b
            r5.L$0 = r0     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Throwable -> L1b
            r5.L$1 = r6     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L1b
            r5.L$2 = r6     // Catch: java.lang.Throwable -> L1b
            r6 = 0
            r5.I$0 = r6     // Catch: java.lang.Throwable -> L1b
            r5.label = r3     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r6 = r2.invoke(r5)     // Catch: java.lang.Throwable -> L1b
            if (r6 != r1) goto L88
            return r1
        L88:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1b
            kotlin.Result.m4889constructorimpl(r6)     // Catch: java.lang.Throwable -> L1b
            goto L28
        L8e:
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m4889constructorimpl(r6)
            goto L28
        L98:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watchface.business.creation.category.template.preview.session.PreviewCommandQueue$flush$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PreviewCommandQueue$flush$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
