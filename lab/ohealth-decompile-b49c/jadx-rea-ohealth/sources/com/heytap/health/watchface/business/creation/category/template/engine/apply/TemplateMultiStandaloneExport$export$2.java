package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.video.api.VideoExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateMultiStandaloneExport;
import com.oplus.aiunit.vision.ExportFramesResult;
import com.oplus.aiunit.vision.ExportTrackOutput;
import com.oplus.aiunit.vision.SegmentRequest;
import com.oplus.aiunit.vision.eb7;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ib7;
import com.oplus.aiunit.vision.jho;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$c;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$c;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateMultiStandaloneExport$export$2", f = "TemplateMultiStandaloneExport.kt", i = {0}, l = {95}, m = "invokeSuspend", n = {"request"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nTemplateMultiStandaloneExport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateMultiStandaloneExport.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$export$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,467:1\n1563#2:468\n1634#2,3:469\n*S KotlinDebug\n*F\n+ 1 TemplateMultiStandaloneExport.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateMultiStandaloneExport$export$2\n*L\n102#1:468\n102#1:469,3\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateMultiStandaloneExport$export$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateMultiStandaloneExport.Result>, Object> {
    final /* synthetic */ TemplateMultiStandaloneExport.Params $params;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateMultiStandaloneExport$export$2(TemplateMultiStandaloneExport.Params params, Continuation<? super TemplateMultiStandaloneExport$export$2> continuation) {
        super(2, continuation);
        this.$params = params;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$0(SegmentRequest segmentRequest) {
        return segmentRequest.getTrack() + zzfjs.zzaO + segmentRequest.getMaxFrames();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$1(SegmentRequest segmentRequest) {
        return segmentRequest.getTrack() + zzfjs.zzaO + segmentRequest.getCropHeightPx();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateMultiStandaloneExport$export$2(this.$params, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        eb7.a.b.Sequence sequence;
        Object objA;
        ExportFramesResult value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            eb7.a.b.Sequence sequenceC = TemplateMultiStandaloneExport.a.c(this.$params);
            hnp.d("TemplateMultiStandaloneExport", "export start slots=" + this.$params.d().size() + " video=" + sequenceC.getVideoUri() + " segments=" + sequenceC.B().size() + " singleFrame=" + this.$params.getSingleFrameExport() + " endMs=" + sequenceC.getTimeRange().getEndMs() + " fps=" + sequenceC.getTimeRange().getFps() + " maxFrames=" + CollectionsKt.joinToString$default(sequenceC.B(), null, null, null, 0, null, new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.engine.apply.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TemplateMultiStandaloneExport$export$2.invokeSuspend$lambda$0((SegmentRequest) obj2);
                }
            }, 31, null) + " cropH=" + CollectionsKt.joinToString$default(sequenceC.B(), null, null, null, 0, null, new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.engine.apply.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TemplateMultiStandaloneExport$export$2.invokeSuspend$lambda$1((SegmentRequest) obj2);
                }
            }, 31, null) + " out=" + this.$params.getOutputRoot().getAbsolutePath());
            VideoExporter videoExporterA = jho.a.a(this.$params.getContext());
            this.L$0 = sequenceC;
            this.label = 1;
            sequence = sequenceC;
            objA = VideoExporter.a(videoExporterA, sequence, null, this, 2, null);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eb7.a.b.Sequence sequence2 = (eb7.a.b.Sequence) this.L$0;
            ResultKt.throwOnFailure(obj);
            sequence = sequence2;
            objA = obj;
        }
        ib7.DepthSequence depthSequence = (ib7.DepthSequence) objA;
        if (depthSequence == null) {
            depthSequence = null;
        }
        if (depthSequence == null || (value = depthSequence.getValue()) == null) {
            throw new IllegalStateException("multi standalone depth sequence failed");
        }
        File bgDir = value.getBgDir();
        File portraitDir = value.getPortraitDir();
        List<ExportTrackOutput> listB = value.b();
        List<SegmentRequest> listB2 = sequence.B();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB2, 10));
        Iterator<T> it = listB2.iterator();
        while (it.hasNext()) {
            arrayList.add(((SegmentRequest) it.next()).getTrack());
        }
        return new TemplateMultiStandaloneExport.Result(bgDir, portraitDir, listB, arrayList);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateMultiStandaloneExport.Result> continuation) {
        return ((TemplateMultiStandaloneExport$export$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
