package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.PackContext;
import com.oplus.aiunit.vision.TemplateSlotPackExportOutcome;
import com.oplus.aiunit.vision.TemplateSlotPackResult;
import com.oplus.aiunit.vision.hnp;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lcom/oplus/aiunit/vision/m1n;", "<anonymous>", "()Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper$buildImageSlotSources$2", f = "TemplateApplyMapper.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {1801, 1819}, m = "invokeSuspend", n = {"slotResults", "jobCheckpoint", "isLinkage", "totalSlots", "useParallelVideoExport", "slotResults", "jobCheckpoint", "$this$mapIndexed$iv", "$this$mapIndexedTo$iv$iv", "destination$iv$iv", "item$iv$iv", "item", "isLinkage", "totalSlots", "useParallelVideoExport", "$i$f$mapIndexed", "$i$f$mapIndexedTo", "index$iv$iv", "index", "$i$a$-mapIndexed-TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$2"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$7", "L$8", "L$10", "L$11", "I$0", "I$1", "I$2", "I$5", "I$6", "I$7", "I$8", "I$9"})
@SourceDebugExtension({"SMAP\nTemplateApplyMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateApplyMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$buildImageSlotSources$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2813:1\n1#2:2814\n1788#3,4:2815\n1573#3:2819\n1604#3,4:2820\n1869#3,2:2824\n1788#3,4:2826\n*S KotlinDebug\n*F\n+ 1 TemplateApplyMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$buildImageSlotSources$2\n*L\n1799#1:2815,4\n1818#1:2819\n1818#1:2820,4\n1834#1:2824,2\n1855#1:2826,4\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateApplyMapper$buildImageSlotSources$2 extends SuspendLambda implements Function1<Continuation<? super List<TemplateSlotPackResult>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ PackContext $ctx;
    final /* synthetic */ List<TemplateImageItem> $imageItems;
    final /* synthetic */ String $packRoot;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    int I$8;
    int I$9;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ TemplateApplyMapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateApplyMapper$buildImageSlotSources$2(TemplateApplyMapper templateApplyMapper, List<TemplateImageItem> list, Context context, PackContext packContext, int i, int i2, String str, Continuation<? super TemplateApplyMapper$buildImageSlotSources$2> continuation) {
        super(1, continuation);
        this.this$0 = templateApplyMapper;
        this.$imageItems = list;
        this.$context = context;
        this.$ctx = packContext;
        this.$screenW = i;
        this.$screenH = i2;
        this.$packRoot = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TemplateApplyMapper$buildImageSlotSources$2(this.this$0, this.$imageItems, this.$context, this.$ctx, this.$screenW, this.$screenH, this.$packRoot, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0391 A[LOOP:2: B:99:0x038b->B:101:0x0391, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0376 A[LOOP:1: B:95:0x0370->B:97:0x0376, LOOP_END] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v21, types: [int] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0241 -> B:54:0x025f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        List arrayList;
        int size;
        TemplateApplyMapper.e eVar;
        int i;
        int i2;
        ?? r2;
        TemplateApplyMapper templateApplyMapper;
        Context context;
        PackContext packContext;
        String str;
        Object obj2;
        Object obj3;
        int i3;
        Object obj4;
        Iterator it;
        int i4;
        int i5;
        List list;
        int i6;
        TemplateApplyMapper.e eVar2;
        ArrayList arrayList2;
        int i7;
        Object objCoroutineScope;
        ImageContentType contentType;
        int i8;
        Iterable<Pair> iterable;
        int i9;
        int i10;
        boolean z;
        Iterator it2;
        Iterator it3;
        int i11;
        Object objM4889constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            arrayList = new ArrayList();
            com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.this$0.imagePalette;
            boolean z2 = (aVar == null || (contentType = aVar.getContentType()) == null || !contentType.isLinkage()) ? false : true;
            size = this.$imageItems.size();
            eVar = new TemplateApplyMapper.e(new File(this.this$0.env.getTemplateTempDirPath(), "pack_seq_" + this.this$0.env.getPkgName() + "_job_state.txt"));
            eVar.d(size);
            List<TemplateImageItem> list2 = this.$imageItems;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i = 0;
            } else {
                Iterator it4 = list2.iterator();
                i = 0;
                while (it4.hasNext()) {
                    if (((TemplateImageItem) it4.next()).isVideoSlot() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i2 = i >= 2 ? 1 : 0;
            if (i2 != 0) {
                TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1 templateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1 = new TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1(this.$imageItems, this.this$0, this.$context, this.$ctx, this.$screenW, this.$screenH, this.$packRoot, z2, null);
                ?? r22 = z2;
                this.L$0 = arrayList;
                this.L$1 = eVar;
                this.I$0 = r22;
                this.I$1 = size;
                this.I$2 = i2;
                this.label = 1;
                objCoroutineScope = CoroutineScopeKt.coroutineScope(templateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1, this);
                i8 = r22;
                if (objCoroutineScope == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                r2 = z2;
                List<TemplateImageItem> list3 = this.$imageItems;
                templateApplyMapper = this.this$0;
                context = this.$context;
                packContext = this.$ctx;
                int i13 = this.$screenW;
                int i14 = this.$screenH;
                str = this.$packRoot;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator it5 = list3.iterator();
                obj2 = list3;
                obj3 = obj2;
                i3 = i13;
                obj4 = coroutine_suspended;
                it = it5;
                i4 = 0;
                i5 = 0;
                list = arrayList;
                i6 = i14;
                eVar2 = eVar;
                arrayList2 = arrayList3;
                i7 = 0;
                if (it.hasNext()) {
                }
            }
        } else if (i12 == 1) {
            i2 = this.I$2;
            size = this.I$1;
            int i15 = this.I$0;
            eVar = (TemplateApplyMapper.e) this.L$1;
            arrayList = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            objCoroutineScope = obj;
            i8 = i15;
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i16 = this.I$7;
            int i17 = this.I$6;
            int i18 = this.I$5;
            int i19 = this.I$4;
            int i20 = this.I$3;
            int i21 = this.I$2;
            int i22 = this.I$1;
            int i23 = this.I$0;
            Collection collection = (Collection) this.L$13;
            Integer num = (Integer) this.L$12;
            Iterator it6 = (Iterator) this.L$9;
            ?? r13 = (Collection) this.L$8;
            Object obj5 = (Iterable) this.L$7;
            String str2 = (String) this.L$6;
            PackContext packContext2 = (PackContext) this.L$5;
            Context context2 = (Context) this.L$4;
            TemplateApplyMapper templateApplyMapper2 = (TemplateApplyMapper) this.L$3;
            Object obj6 = (Iterable) this.L$2;
            TemplateApplyMapper.e eVar3 = (TemplateApplyMapper.e) this.L$1;
            List list4 = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            int i24 = i18;
            int i25 = i23;
            context = context2;
            Object obj7 = obj5;
            eVar2 = eVar3;
            Iterator it7 = it6;
            Integer num2 = num;
            String str3 = str2;
            list = list4;
            i2 = i21;
            i3 = i20;
            Object obj8 = coroutine_suspended;
            i4 = i16;
            int i26 = i17;
            size = i22;
            int i27 = i19;
            Object objK0 = obj;
            ArrayList arrayList4 = r13;
            collection.add(TuplesKt.to(num2, objK0));
            arrayList2 = arrayList4;
            str = str3;
            i7 = i26;
            packContext = packContext2;
            i5 = i24;
            obj2 = obj6;
            obj3 = obj7;
            it = it7;
            obj4 = obj8;
            i6 = i27;
            templateApplyMapper = templateApplyMapper2;
            r2 = i25;
            if (it.hasNext()) {
                Object next = it.next();
                int i28 = i4;
                int i29 = i28 + 1;
                if (i28 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TemplateImageItem templateImageItem = (TemplateImageItem) next;
                Integer numBoxInt = Boxing.boxInt(i28);
                boolean z3 = r2 != 0;
                this.L$0 = list;
                this.L$1 = eVar2;
                List list5 = list;
                this.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                this.L$3 = templateApplyMapper;
                this.L$4 = context;
                this.L$5 = packContext;
                this.L$6 = str;
                this.L$7 = SpillingKt.nullOutSpilledVariable(obj3);
                this.L$8 = arrayList2;
                Iterator it8 = it;
                this.L$9 = it8;
                TemplateApplyMapper templateApplyMapper3 = templateApplyMapper;
                this.L$10 = SpillingKt.nullOutSpilledVariable(next);
                this.L$11 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                this.L$12 = numBoxInt;
                this.L$13 = arrayList2;
                this.I$0 = r2;
                this.I$1 = size;
                this.I$2 = i2;
                this.I$3 = i3;
                this.I$4 = i6;
                this.I$5 = i5;
                this.I$6 = i7;
                this.I$7 = i29;
                int i30 = i2;
                this.I$8 = i28;
                int i31 = size;
                this.I$9 = 0;
                this.label = 2;
                Context context3 = context;
                String str4 = str;
                ArrayList arrayList5 = arrayList2;
                i27 = i6;
                int i32 = r2;
                PackContext packContext3 = packContext;
                objK0 = templateApplyMapper3.k0(context3, packContext3, i28, templateImageItem, i3, i27, str4, z3, this);
                obj8 = obj4;
                if (objK0 == obj8) {
                    return obj8;
                }
                templateApplyMapper2 = templateApplyMapper3;
                i2 = i30;
                packContext2 = packContext3;
                i25 = i32;
                collection = arrayList5;
                i24 = i5;
                obj7 = obj3;
                num2 = numBoxInt;
                i26 = i7;
                i4 = i29;
                str3 = str4;
                it7 = it8;
                list = list5;
                context = context3;
                size = i31;
                obj6 = obj2;
                arrayList4 = arrayList5;
                collection.add(TuplesKt.to(num2, objK0));
                arrayList2 = arrayList4;
                str = str3;
                i7 = i26;
                packContext = packContext2;
                i5 = i24;
                obj2 = obj6;
                obj3 = obj7;
                it = it7;
                obj4 = obj8;
                i6 = i27;
                templateApplyMapper = templateApplyMapper2;
                r2 = i25;
                if (it.hasNext()) {
                    i9 = i2;
                    iterable = arrayList2;
                    eVar = eVar2;
                    arrayList = list;
                    i10 = r2;
                    int i33 = 0;
                    int i34 = 0;
                    for (Pair pair : iterable) {
                        int iIntValue = ((Number) pair.component1()).intValue();
                        TemplateSlotPackExportOutcome templateSlotPackExportOutcome = (TemplateSlotPackExportOutcome) pair.component2();
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            if (templateSlotPackExportOutcome.getRetryCount() > 0) {
                                eVar.g(iIntValue);
                            }
                            arrayList.add(templateSlotPackExportOutcome.getResult());
                            i33++;
                            if (templateSlotPackExportOutcome.getRetryCount() > 0) {
                                i34++;
                            }
                            eVar.i(iIntValue);
                            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                        if (thM4892exceptionOrNullimpl != null) {
                            eVar.e(iIntValue);
                            throw new IllegalStateException("slot=" + iIntValue + " zero-degrade export failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
                        }
                    }
                    if (i9 == 0) {
                        List<TemplateImageItem> list6 = this.$imageItems;
                        if ((list6 instanceof Collection) && list6.isEmpty()) {
                            i11 = 0;
                        } else {
                            Iterator it9 = list6.iterator();
                            i11 = 0;
                            while (it9.hasNext()) {
                                if (((TemplateImageItem) it9.next()).isVideoSlot() && (i11 = i11 + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        z = true;
                        hnp.d("TemplateApplyMapper", "exportParallelVideoSlots count=" + i11);
                    } else {
                        z = true;
                    }
                    TemplateApplyMapper.SlotJobSnapshot slotJobSnapshotM = eVar.m();
                    List list7 = arrayList;
                    it2 = list7.iterator();
                    int size2 = 0;
                    while (it2.hasNext()) {
                        size2 += ((TemplateSlotPackResult) it2.next()).c().size();
                    }
                    it3 = list7.iterator();
                    int size3 = 0;
                    while (it3.hasNext()) {
                        size3 += ((TemplateSlotPackResult) it3.next()).f().size();
                    }
                    hnp.d("TemplateApplyMapper", "exportSummary totalSlots=" + size + " successSlots=" + i33 + " retriedSlots=" + i34 + " fatalSlots=0 pendingSlots=" + slotJobSnapshotM.d().size() + " bg=" + size2 + " fg=" + size3 + " linkage=" + (i10 == 0 ? z : false));
                    return arrayList;
                }
            }
        }
        iterable = (List) objCoroutineScope;
        i9 = i2;
        i10 = i8;
        int i332 = 0;
        int i342 = 0;
        while (r5.hasNext()) {
        }
        if (i9 == 0) {
        }
        TemplateApplyMapper.SlotJobSnapshot slotJobSnapshotM2 = eVar.m();
        List list72 = arrayList;
        it2 = list72.iterator();
        int size22 = 0;
        while (it2.hasNext()) {
        }
        it3 = list72.iterator();
        int size32 = 0;
        while (it3.hasNext()) {
        }
        if (i10 == 0) {
        }
        hnp.d("TemplateApplyMapper", "exportSummary totalSlots=" + size + " successSlots=" + i332 + " retriedSlots=" + i342 + " fatalSlots=0 pendingSlots=" + slotJobSnapshotM2.d().size() + " bg=" + size22 + " fg=" + size32 + " linkage=" + (i10 == 0 ? z : false));
        return arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super List<TemplateSlotPackResult>> continuation) {
        return ((TemplateApplyMapper$buildImageSlotSources$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
