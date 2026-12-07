package com.oplus.aiunit.vision;

import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportContext;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportSnapshot;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\"\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/kym;", "", "", "slotIndex", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "d8", "(I)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", "w7", "(I)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/g;", "", "timeoutMs", "R9", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a4", "()V", "", "videoSlotIndices", "k7", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface kym {
    static /* synthetic */ Object l3(kym kymVar, List<Integer> list, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object s3(kym kymVar, int i, long j, Continuation<? super TemplatePackExportContext> continuation) {
        return kymVar.w7(i);
    }

    @Nullable
    default Object R9(int i, long j, @NotNull Continuation<? super TemplatePackExportContext> continuation) {
        return s3(this, i, j, continuation);
    }

    void a4();

    @Nullable
    default TemplatePackExportSnapshot d8(int slotIndex) {
        return null;
    }

    @Nullable
    default Object k7(@NotNull List<Integer> list, @NotNull Continuation<? super Unit> continuation) {
        return l3(this, list, continuation);
    }

    @Nullable
    default TemplatePackExportContext w7(int slotIndex) {
        return null;
    }
}
