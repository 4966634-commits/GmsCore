package com.oplus.aiunit.livephotomatting.data;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class ProcessRspData {
    private final float process;

    @NotNull
    private final String type;

    public ProcessRspData(@NotNull String type, float f) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.process = f;
    }

    public static /* synthetic */ ProcessRspData copy$default(ProcessRspData processRspData, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = processRspData.type;
        }
        if ((i & 2) != 0) {
            f = processRspData.process;
        }
        return processRspData.copy(str, f);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    public final float component2() {
        return this.process;
    }

    @NotNull
    public final ProcessRspData copy(@NotNull String type, float f) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ProcessRspData(type, f);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessRspData)) {
            return false;
        }
        ProcessRspData processRspData = (ProcessRspData) obj;
        return Intrinsics.areEqual(this.type, processRspData.type) && Float.compare(this.process, processRspData.process) == 0;
    }

    public final float getProcess() {
        return this.process;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return Float.hashCode(this.process) + (this.type.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "ProcessRspData(type=" + this.type + ", process=" + this.process + ")";
    }
}
