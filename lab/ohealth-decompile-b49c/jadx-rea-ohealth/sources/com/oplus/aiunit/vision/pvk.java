package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/pvk;", "Lcom/oplus/aiunit/vision/vjm;", "", DBPhysicalMentalAchievement.LEVEL, "", "text", "Lkotlin/Function0;", "", "onClick", "<init>", "(ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "d", "I", "()I", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class pvk extends vjm {

    /* renamed from: d, reason: from kotlin metadata */
    public final int level;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pvk(int i, @NotNull String text, @NotNull Function0<Unit> onClick) {
        super(text, 4, onClick);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.level = i;
    }

    /* renamed from: d, reason: from getter */
    public final int getLevel() {
        return this.level;
    }
}
