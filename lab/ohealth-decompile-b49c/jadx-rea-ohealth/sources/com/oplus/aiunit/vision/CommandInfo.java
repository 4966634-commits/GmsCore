package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/th3;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "cmd", "", "b", "J", "()J", "version", "", "c", "Ljava/util/List;", "getArgs", "()Ljava/util/List;", "args", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.th3, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CommandInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int cmd;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long version;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final List<String> args;

    /* renamed from: a, reason: from getter */
    public final int getCmd() {
        return this.cmd;
    }

    /* renamed from: b, reason: from getter */
    public final long getVersion() {
        return this.version;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommandInfo)) {
            return false;
        }
        CommandInfo commandInfo = (CommandInfo) other;
        return this.cmd == commandInfo.cmd && this.version == commandInfo.version && Intrinsics.areEqual(this.args, commandInfo.args);
    }

    public int hashCode() {
        int i = this.cmd * 31;
        long j = this.version;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.args;
        return i2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommandInfo(cmd=" + this.cmd + ", version=" + this.version + ", args=" + this.args + ")";
    }
}
