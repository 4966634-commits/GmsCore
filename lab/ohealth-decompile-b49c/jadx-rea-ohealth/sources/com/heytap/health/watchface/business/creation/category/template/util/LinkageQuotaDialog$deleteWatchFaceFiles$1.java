package com.heytap.health.watchface.business.creation.category.template.util;

import com.heytap.health.watchface.business.creation.category.template.util.LinkageQuotaDialog;
import com.oplus.aiunit.vision.ufl;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.util.LinkageQuotaDialog$deleteWatchFaceFiles$1", f = "LinkageQuotaDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nLinkageQuotaDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkageQuotaDialog.kt\ncom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$deleteWatchFaceFiles$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,396:1\n1869#2,2:397\n*S KotlinDebug\n*F\n+ 1 LinkageQuotaDialog.kt\ncom/heytap/health/watchface/business/creation/category/template/util/LinkageQuotaDialog$deleteWatchFaceFiles$1\n*L\n226#1:397,2\n*E\n"})
/* loaded from: classes2.dex */
public final class LinkageQuotaDialog$deleteWatchFaceFiles$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<LinkageQuotaDialog.LinkageQuotaRow> $selectedRows;
    int label;
    final /* synthetic */ LinkageQuotaDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkageQuotaDialog$deleteWatchFaceFiles$1(LinkageQuotaDialog linkageQuotaDialog, List<LinkageQuotaDialog.LinkageQuotaRow> list, Continuation<? super LinkageQuotaDialog$deleteWatchFaceFiles$1> continuation) {
        super(2, continuation);
        this.this$0 = linkageQuotaDialog;
        this.$selectedRows = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LinkageQuotaDialog$deleteWatchFaceFiles$1(this.this$0, this.$selectedRows, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.this$0.deviceMac;
        if (str != null) {
            LinkageQuotaDialog linkageQuotaDialog = this.this$0;
            List<LinkageQuotaDialog.LinkageQuotaRow> list = this.$selectedRows;
            ufl uflVarE = linkageQuotaDialog.E(str);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkageQuotaDialog.q(((LinkageQuotaDialog.LinkageQuotaRow) it.next()).getRecord(), str, uflVarE);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LinkageQuotaDialog$deleteWatchFaceFiles$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
