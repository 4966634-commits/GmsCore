package com.google.android.libraries.wear.companion.bugreport;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/google/android/libraries/wear/companion/bugreport/BugReport;", "", "name", "", "bugReport", "Ljava/io/File;", "screenshot", "<init>", "(Ljava/lang/String;Ljava/io/File;Ljava/io/File;)V", "getName", "()Ljava/lang/String;", "getBugReport", "()Ljava/io/File;", "getScreenshot", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.bugreport_bugreport"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BugReport {

    /* renamed from: zza, reason: from toString */
    private final String name;

    /* renamed from: zzb, reason: from toString */
    private final File bugReport;

    /* renamed from: zzc, reason: from toString */
    private final File screenshot;

    public BugReport(String name, File bugReport, File screenshot) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bugReport, "bugReport");
        Intrinsics.checkNotNullParameter(screenshot, "screenshot");
        this.name = name;
        this.bugReport = bugReport;
        this.screenshot = screenshot;
    }

    public static /* synthetic */ BugReport copy$default(BugReport bugReport, String str, File file, File file2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bugReport.name;
        }
        if ((i & 2) != 0) {
            file = bugReport.bugReport;
        }
        if ((i & 4) != 0) {
            file2 = bugReport.screenshot;
        }
        return bugReport.copy(str, file, file2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final File getBugReport() {
        return this.bugReport;
    }

    /* renamed from: component3, reason: from getter */
    public final File getScreenshot() {
        return this.screenshot;
    }

    public final BugReport copy(String name, File bugReport, File screenshot) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bugReport, "bugReport");
        Intrinsics.checkNotNullParameter(screenshot, "screenshot");
        return new BugReport(name, bugReport, screenshot);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BugReport)) {
            return false;
        }
        BugReport bugReport = (BugReport) other;
        return Intrinsics.areEqual(this.name, bugReport.name) && Intrinsics.areEqual(this.bugReport, bugReport.bugReport) && Intrinsics.areEqual(this.screenshot, bugReport.screenshot);
    }

    public final File getBugReport() {
        return this.bugReport;
    }

    public final String getName() {
        return this.name;
    }

    public final File getScreenshot() {
        return this.screenshot;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.bugReport.hashCode()) * 31) + this.screenshot.hashCode();
    }

    public String toString() {
        String str = this.name;
        int length = String.valueOf(str).length();
        File file = this.bugReport;
        int length2 = String.valueOf(file).length();
        File file2 = this.screenshot;
        StringBuilder sb = new StringBuilder(length + 27 + length2 + 13 + String.valueOf(file2).length() + 1);
        sb.append("BugReport(name=");
        sb.append(str);
        sb.append(", bugReport=");
        sb.append(file);
        sb.append(", screenshot=");
        sb.append(file2);
        sb.append(")");
        return sb.toString();
    }
}
