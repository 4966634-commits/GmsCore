package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.os.SystemClock;
import com.oplus.aiunit.vision.hnp;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageMultiTabFragment$refreshDisplayItems$2", f = "ImageMultiTabFragment.kt", i = {0}, l = {304}, m = "invokeSuspend", n = {"genStart"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class ImageMultiTabFragment$refreshDisplayItems$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $cacheDir;
    final /* synthetic */ int $fallbackH;
    final /* synthetic */ int $fallbackW;
    final /* synthetic */ List<Integer> $pendingIndices;
    long J$0;
    int label;
    final /* synthetic */ ImageMultiTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageMultiTabFragment$refreshDisplayItems$2(ImageMultiTabFragment imageMultiTabFragment, List<Integer> list, File file, int i, int i2, Continuation<? super ImageMultiTabFragment$refreshDisplayItems$2> continuation) {
        super(2, continuation);
        this.this$0 = imageMultiTabFragment;
        this.$pendingIndices = list;
        this.$cacheDir = file;
        this.$fallbackW = i;
        this.$fallbackH = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageMultiTabFragment$refreshDisplayItems$2(this.this$0, this.$pendingIndices, this.$cacheDir, this.$fallbackW, this.$fallbackH, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            ImageMultiTabFragment$refreshDisplayItems$2$generated$1 imageMultiTabFragment$refreshDisplayItems$2$generated$1 = new ImageMultiTabFragment$refreshDisplayItems$2$generated$1(this.$pendingIndices, this.this$0, this.$cacheDir, this.$fallbackW, this.$fallbackH, null);
            this.J$0 = jElapsedRealtime;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcher, imageMultiTabFragment$refreshDisplayItems$2$generated$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jElapsedRealtime;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            return Unit.INSTANCE;
        }
        hnp.a("ImageMultiTabFragment", "imageTab thumbnailGen count=" + list.size() + " cost=" + (SystemClock.elapsedRealtime() - j) + "ms");
        this.this$0.B1(true, "thumbnailReady");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageMultiTabFragment$refreshDisplayItems$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
