package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/fs;", "", "", "packageName", "activityName", "", "timeStamp", "", DownloadService.KEY_FOREGROUND, "<init>", "(Ljava/lang/String;Ljava/lang/String;JI)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "J", "d", "()J", "I", "e", "(I)V", "usagecalculate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class fs {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String packageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activityName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long timeStamp;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public int foreground;

    public fs(@NotNull String packageName, @NotNull String activityName, long j, int i) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.packageName = packageName;
        this.activityName = activityName;
        this.timeStamp = j;
        this.foreground = i;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActivityName() {
        return this.activityName;
    }

    /* renamed from: b, reason: from getter */
    public final int getForeground() {
        return this.foreground;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: d, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final void e(int i) {
        this.foreground = i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof fs)) {
            return false;
        }
        fs fsVar = (fs) other;
        return Intrinsics.areEqual(this.packageName, fsVar.packageName) && Intrinsics.areEqual(this.activityName, fsVar.activityName) && this.timeStamp == fsVar.timeStamp && this.foreground == fsVar.foreground;
    }

    public int hashCode() {
        return (((((this.packageName.hashCode() * 31) + this.activityName.hashCode()) * 31) + Long.hashCode(this.timeStamp)) * 31) + Integer.hashCode(this.foreground);
    }

    @NotNull
    public String toString() {
        return "ActivityEventInfo{packageName='" + ((Object) e4e.f(this.packageName)) + "', activityName='" + ((Object) e4e.f(this.activityName)) + "', timeStamp=" + this.timeStamp + ", foreground=" + this.foreground + AbstractJsonLexerKt.END_OBJ;
    }
}
