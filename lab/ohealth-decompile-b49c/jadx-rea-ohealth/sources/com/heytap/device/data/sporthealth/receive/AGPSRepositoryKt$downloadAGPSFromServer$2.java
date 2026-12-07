package com.heytap.device.data.sporthealth.receive;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.device.data.api.AGPSFileResponse;
import com.oplus.aiunit.vision.f2b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.AGPSRepositoryKt$downloadAGPSFromServer$2", f = "AGPSRepository.kt", i = {0, 0, 0, 0, 0, 0}, l = {105}, m = "invokeSuspend", n = {"$this$runBlocking", "tasks", "$i$f$measureTimeMillis", "start$iv", "$i$a$-measureTimeMillis-AGPSRepositoryKt$downloadAGPSFromServer$2$cost$1", CmcdData.OBJECT_TYPE_INIT_SEGMENT}, s = {"L$0", "L$3", "I$0", "J$0", "I$1", "I$2"})
@SourceDebugExtension({"SMAP\nAGPSRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AGPSRepository.kt\ncom/heytap/device/data/sporthealth/receive/AGPSRepositoryKt$downloadAGPSFromServer$2\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,220:1\n29#2,2:221\n31#2:225\n1869#3,2:223\n*S KotlinDebug\n*F\n+ 1 AGPSRepository.kt\ncom/heytap/device/data/sporthealth/receive/AGPSRepositoryKt$downloadAGPSFromServer$2\n*L\n99#1:221,2\n99#1:225\n101#1:223,2\n*E\n"})
/* loaded from: classes8.dex */
public final class AGPSRepositoryKt$downloadAGPSFromServer$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<AGPSFileResponse.AGPSFileItem> $fileUrls;
    final /* synthetic */ Ref.BooleanRef $isAllDownloadSuccess;
    final /* synthetic */ File $saveDIR;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AGPSRepositoryKt$downloadAGPSFromServer$2(List<? extends AGPSFileResponse.AGPSFileItem> list, Ref.BooleanRef booleanRef, File file, Continuation<? super AGPSRepositoryKt$downloadAGPSFromServer$2> continuation) {
        super(2, continuation);
        this.$fileUrls = list;
        this.$isAllDownloadSuccess = booleanRef;
        this.$saveDIR = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AGPSRepositoryKt$downloadAGPSFromServer$2 aGPSRepositoryKt$downloadAGPSFromServer$2 = new AGPSRepositoryKt$downloadAGPSFromServer$2(this.$fileUrls, this.$isAllDownloadSuccess, this.$saveDIR, continuation);
        aGPSRepositoryKt$downloadAGPSFromServer$2.L$0 = obj;
        return aGPSRepositoryKt$downloadAGPSFromServer$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x00ab -> B:17:0x00ae). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int size;
        Ref.BooleanRef booleanRef;
        long j;
        int i;
        int i2;
        List list;
        List<AGPSFileResponse.AGPSFileItem> list2;
        int i3;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("AGPSDownload", "Download agps files start");
            List<AGPSFileResponse.AGPSFileItem> list3 = this.$fileUrls;
            Ref.BooleanRef booleanRef2 = this.$isAllDownloadSuccess;
            File file = this.$saveDIR;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AGPSRepositoryKt$downloadAGPSFromServer$2$cost$1$1$1((AGPSFileResponse.AGPSFileItem) it.next(), file, null), 3, null));
                arrayList = arrayList2;
            }
            ArrayList arrayList3 = arrayList;
            size = arrayList3.size();
            booleanRef = booleanRef2;
            j = jCurrentTimeMillis;
            i = 0;
            i2 = 0;
            list = arrayList3;
            list2 = list3;
            i3 = 0;
            if (i < size) {
            }
            f2b.o("AGPSDownload", "Download agps files end, cost=" + (System.currentTimeMillis() - j));
            return Unit.INSTANCE;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        size = this.I$3;
        i = this.I$2;
        i2 = this.I$1;
        j = this.J$0;
        i3 = this.I$0;
        list = (List) this.L$3;
        booleanRef = (Ref.BooleanRef) this.L$2;
        list2 = (List) this.L$1;
        ResultKt.throwOnFailure(obj);
        Object objAwait = obj;
        if (((Boolean) objAwait).booleanValue()) {
            f2b.g("AGPSDownload", "Download AGPS fail, url=" + list2.get(i).ephemerisFileUrl);
            booleanRef.element = false;
            f2b.o("AGPSDownload", "Download agps files end, cost=" + (System.currentTimeMillis() - j));
            return Unit.INSTANCE;
        }
        i++;
        if (i < size) {
            Deferred deferred = (Deferred) list.get(i);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = list2;
            this.L$2 = booleanRef;
            this.L$3 = list;
            this.I$0 = i3;
            this.J$0 = j;
            this.I$1 = i2;
            this.I$2 = i;
            this.I$3 = size;
            this.label = 1;
            objAwait = deferred.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objAwait).booleanValue()) {
            }
        }
        f2b.o("AGPSDownload", "Download agps files end, cost=" + (System.currentTimeMillis() - j));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AGPSRepositoryKt$downloadAGPSFromServer$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
