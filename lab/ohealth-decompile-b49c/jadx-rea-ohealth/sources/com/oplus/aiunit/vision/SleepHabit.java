package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.wsport.data.SleepSettingBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/t3j;", "", "", "editMode", "", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "sleepRests", "<init>", "(ZLjava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLjava/util/List;)Lcom/oplus/aiunit/vision/t3j;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.t3j, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class SleepHabit {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean editMode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SleepSettingBean.SleepRest> sleepRests;

    /* JADX WARN: Multi-variable type inference failed */
    public SleepHabit(boolean z, @NotNull List<? extends SleepSettingBean.SleepRest> sleepRests) {
        Intrinsics.checkNotNullParameter(sleepRests, "sleepRests");
        this.editMode = z;
        this.sleepRests = sleepRests;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SleepHabit b(SleepHabit sleepHabit, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = sleepHabit.editMode;
        }
        if ((i & 2) != 0) {
            list = sleepHabit.sleepRests;
        }
        return sleepHabit.a(z, list);
    }

    @NotNull
    public final SleepHabit a(boolean editMode, @NotNull List<? extends SleepSettingBean.SleepRest> sleepRests) {
        Intrinsics.checkNotNullParameter(sleepRests, "sleepRests");
        return new SleepHabit(editMode, sleepRests);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getEditMode() {
        return this.editMode;
    }

    @NotNull
    public final List<SleepSettingBean.SleepRest> d() {
        return this.sleepRests;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SleepHabit)) {
            return false;
        }
        SleepHabit sleepHabit = (SleepHabit) other;
        return this.editMode == sleepHabit.editMode && Intrinsics.areEqual(this.sleepRests, sleepHabit.sleepRests);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.editMode) * 31) + this.sleepRests.hashCode();
    }

    @NotNull
    public String toString() {
        return "SleepHabit(editMode=" + this.editMode + ", sleepRests=" + this.sleepRests + ")";
    }
}
