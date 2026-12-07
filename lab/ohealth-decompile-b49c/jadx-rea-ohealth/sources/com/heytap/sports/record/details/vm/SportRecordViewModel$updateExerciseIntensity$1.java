package com.heytap.sports.record.details.vm;

import androidx.core.app.NotificationCompat;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.vm.SportRecordViewModel", f = "SportRecordViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {603, 610}, m = "updateExerciseIntensity", n = {"data", "exerciseList", DBPhysicalMentalAchievement.EXERCISE, "algoInfo", NotificationCompat.CATEGORY_EVENT, "serviceId", "commandId", "data", "exerciseList", DBPhysicalMentalAchievement.EXERCISE, "algoInfo", NotificationCompat.CATEGORY_EVENT, "resResult", "serviceId", "commandId"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"})
/* loaded from: classes7.dex */
public final class SportRecordViewModel$updateExerciseIntensity$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportRecordViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordViewModel$updateExerciseIntensity$1(SportRecordViewModel sportRecordViewModel, Continuation<? super SportRecordViewModel$updateExerciseIntensity$1> continuation) {
        super(continuation);
        this.this$0 = sportRecordViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f0(null, this);
    }
}
