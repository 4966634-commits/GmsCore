package com.heytap.health.wallet.repository;

import androidx.core.app.NotificationCompat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wallet.repository.OperateCardRepositoryKt", f = "OperateCardRepository.kt", i = {0, 0, 0, 0, 0, 0}, l = {175}, m = "editDoorCard", n = {"cardUid", "cardName", "request", DBTableConstants.BreathRateTable.CONFIG, NotificationCompat.CATEGORY_EVENT, "startMil"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
/* loaded from: classes10.dex */
public final class OperateCardRepositoryKt$editDoorCard$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    public OperateCardRepositoryKt$editDoorCard$1(Continuation<? super OperateCardRepositoryKt$editDoorCard$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return OperateCardRepositoryKt.d(null, null, this);
    }
}
