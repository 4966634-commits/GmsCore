package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import com.google.android.libraries.wear.companion.notification.parser.Point;
import com.google.android.libraries.wear.companion.notification.parser.ProgressStyle;
import com.google.android.libraries.wear.companion.notification.parser.Segment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfbq implements ProgressStyle {
    public static final zzfbp zza = new zzfbp(null);
    private final List zzb;
    private final List zzc;
    private final int zzd;
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final Bitmap zzh;
    private final Bitmap zzi;
    private final Bitmap zzj;
    private final CharSequence zzk;

    public zzfbq(List progressSegments, List progressPoints, int i, int i2, boolean z, boolean z2, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(progressSegments, "progressSegments");
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        this.zzb = progressSegments;
        this.zzc = progressPoints;
        this.zzd = i;
        this.zze = i2;
        this.zzf = z;
        this.zzg = z2;
        this.zzh = bitmap;
        this.zzi = bitmap2;
        this.zzj = bitmap3;
        this.zzk = charSequence;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ProgressStyle
    public final CharSequence getBody() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ProgressStyle
    public final int getProgress() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ProgressStyle
    public final Bitmap getProgressEndIconBitmap() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ProgressStyle
    public final int getProgressMax() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ProgressStyle
    public final List<Point> getProgressPoints() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ProgressStyle
    public final List<Segment> getProgressSegments() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ProgressStyle
    public final Bitmap getProgressStartIconBitmap() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ProgressStyle
    public final Bitmap getProgressTrackerIconBitmap() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ProgressStyle
    public final boolean isProgressIndeterminate() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ProgressStyle
    public final boolean isStyledByProgress() {
        return this.zzg;
    }
}
