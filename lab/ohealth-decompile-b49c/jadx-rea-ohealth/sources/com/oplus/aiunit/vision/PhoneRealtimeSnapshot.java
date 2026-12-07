package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sports.realtimeui.RealtimeGpsLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001a\b\u0082\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012Jz\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b$\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\b+\u0010.R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b\"\u00100¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/tfe;", "", "", "duration", "distance", "calories", DBTableConstants.DBSportDetailTable.STEPS, RecordCombinedLineChart.KEY_PACE, "", "progress", "Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;", "gps", "", "paused", "locked", "", "countdownToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;ZZLjava/lang/Long;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;ZZLjava/lang/Long;)Lcom/oplus/aiunit/vision/tfe;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "b", "e", "c", "d", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/Float;", "k", "()Ljava/lang/Float;", "g", "Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;", "()Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;", CmcdData.STREAMING_FORMAT_HLS, "Z", "j", "()Z", "Ljava/lang/Long;", "()Ljava/lang/Long;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.tfe, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class PhoneRealtimeSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String duration;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String distance;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String calories;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String steps;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pace;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float progress;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final RealtimeGpsLevel gps;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean paused;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean locked;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long countdownToken;

    public PhoneRealtimeSnapshot() {
        this(null, null, null, null, null, null, null, false, false, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public static /* synthetic */ PhoneRealtimeSnapshot b(PhoneRealtimeSnapshot phoneRealtimeSnapshot, String str, String str2, String str3, String str4, String str5, Float f, RealtimeGpsLevel realtimeGpsLevel, boolean z, boolean z2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = phoneRealtimeSnapshot.duration;
        }
        if ((i & 2) != 0) {
            str2 = phoneRealtimeSnapshot.distance;
        }
        if ((i & 4) != 0) {
            str3 = phoneRealtimeSnapshot.calories;
        }
        if ((i & 8) != 0) {
            str4 = phoneRealtimeSnapshot.steps;
        }
        if ((i & 16) != 0) {
            str5 = phoneRealtimeSnapshot.pace;
        }
        if ((i & 32) != 0) {
            f = phoneRealtimeSnapshot.progress;
        }
        if ((i & 64) != 0) {
            realtimeGpsLevel = phoneRealtimeSnapshot.gps;
        }
        if ((i & 128) != 0) {
            z = phoneRealtimeSnapshot.paused;
        }
        if ((i & 256) != 0) {
            z2 = phoneRealtimeSnapshot.locked;
        }
        if ((i & 512) != 0) {
            l = phoneRealtimeSnapshot.countdownToken;
        }
        boolean z3 = z2;
        Long l2 = l;
        RealtimeGpsLevel realtimeGpsLevel2 = realtimeGpsLevel;
        boolean z4 = z;
        String str6 = str5;
        Float f2 = f;
        return phoneRealtimeSnapshot.a(str, str2, str3, str4, str6, f2, realtimeGpsLevel2, z4, z3, l2);
    }

    @NotNull
    public final PhoneRealtimeSnapshot a(@NotNull String duration, @NotNull String distance, @NotNull String calories, @NotNull String steps, @NotNull String pace, @Nullable Float progress, @Nullable RealtimeGpsLevel gps, boolean paused, boolean locked, @Nullable Long countdownToken) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(calories, "calories");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(pace, "pace");
        return new PhoneRealtimeSnapshot(duration, distance, calories, steps, pace, progress, gps, paused, locked, countdownToken);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getCalories() {
        return this.calories;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Long getCountdownToken() {
        return this.countdownToken;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getDistance() {
        return this.distance;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneRealtimeSnapshot)) {
            return false;
        }
        PhoneRealtimeSnapshot phoneRealtimeSnapshot = (PhoneRealtimeSnapshot) other;
        return Intrinsics.areEqual(this.duration, phoneRealtimeSnapshot.duration) && Intrinsics.areEqual(this.distance, phoneRealtimeSnapshot.distance) && Intrinsics.areEqual(this.calories, phoneRealtimeSnapshot.calories) && Intrinsics.areEqual(this.steps, phoneRealtimeSnapshot.steps) && Intrinsics.areEqual(this.pace, phoneRealtimeSnapshot.pace) && Intrinsics.areEqual((Object) this.progress, (Object) phoneRealtimeSnapshot.progress) && this.gps == phoneRealtimeSnapshot.gps && this.paused == phoneRealtimeSnapshot.paused && this.locked == phoneRealtimeSnapshot.locked && Intrinsics.areEqual(this.countdownToken, phoneRealtimeSnapshot.countdownToken);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final RealtimeGpsLevel getGps() {
        return this.gps;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getLocked() {
        return this.locked;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.duration.hashCode() * 31) + this.distance.hashCode()) * 31) + this.calories.hashCode()) * 31) + this.steps.hashCode()) * 31) + this.pace.hashCode()) * 31;
        Float f = this.progress;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        RealtimeGpsLevel realtimeGpsLevel = this.gps;
        int iHashCode3 = (((((iHashCode2 + (realtimeGpsLevel == null ? 0 : realtimeGpsLevel.hashCode())) * 31) + Boolean.hashCode(this.paused)) * 31) + Boolean.hashCode(this.locked)) * 31;
        Long l = this.countdownToken;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getPace() {
        return this.pace;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getPaused() {
        return this.paused;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final Float getProgress() {
        return this.progress;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getSteps() {
        return this.steps;
    }

    @NotNull
    public String toString() {
        return "PhoneRealtimeSnapshot(duration=" + this.duration + ", distance=" + this.distance + ", calories=" + this.calories + ", steps=" + this.steps + ", pace=" + this.pace + ", progress=" + this.progress + ", gps=" + this.gps + ", paused=" + this.paused + ", locked=" + this.locked + ", countdownToken=" + this.countdownToken + ")";
    }

    public PhoneRealtimeSnapshot(@NotNull String duration, @NotNull String distance, @NotNull String calories, @NotNull String steps, @NotNull String pace, @Nullable Float f, @Nullable RealtimeGpsLevel realtimeGpsLevel, boolean z, boolean z2, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(calories, "calories");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(pace, "pace");
        this.duration = duration;
        this.distance = distance;
        this.calories = calories;
        this.steps = steps;
        this.pace = pace;
        this.progress = f;
        this.gps = realtimeGpsLevel;
        this.paused = z;
        this.locked = z2;
        this.countdownToken = l;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ PhoneRealtimeSnapshot(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.Float r8, com.heytap.sports.realtimeui.RealtimeGpsLevel r9, boolean r10, boolean r11, java.lang.Long r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
        /*
            r2 = this;
            r14 = r13 & 1
            if (r14 == 0) goto L6
            java.lang.String r3 = "00:00"
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Lc
            java.lang.String r4 = "0.00"
        Lc:
            r14 = r13 & 4
            java.lang.String r0 = "0"
            if (r14 == 0) goto L13
            r5 = r0
        L13:
            r14 = r13 & 8
            if (r14 == 0) goto L18
            r6 = r0
        L18:
            r14 = r13 & 16
            if (r14 == 0) goto L1e
            java.lang.String r7 = "--'--\""
        L1e:
            r14 = r13 & 32
            r0 = 0
            if (r14 == 0) goto L24
            r8 = r0
        L24:
            r14 = r13 & 64
            if (r14 == 0) goto L2a
            com.heytap.sports.realtimeui.RealtimeGpsLevel r9 = com.heytap.sports.realtimeui.RealtimeGpsLevel.UNAVAILABLE
        L2a:
            r14 = r13 & 128(0x80, float:1.8E-43)
            r1 = 0
            if (r14 == 0) goto L30
            r10 = r1
        L30:
            r14 = r13 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L35
            r11 = r1
        L35:
            r13 = r13 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L45
            r14 = r0
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            goto L50
        L45:
            r14 = r12
            r13 = r11
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r4 = r2
        L50:
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.PhoneRealtimeSnapshot.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Float, com.heytap.sports.realtimeui.RealtimeGpsLevel, boolean, boolean, java.lang.Long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
