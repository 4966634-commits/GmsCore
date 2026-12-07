package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.SportCastOperateSource;
import com.heytap.sports.cast.watch.protocol.SportSessionSource;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ¤\u0001\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b5\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r8\u0006¢\u0006\f\n\u0004\b5\u0010:\u001a\u0004\b,\u0010;R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b'\u0010@\u001a\u0004\b4\u0010AR\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b0\u0010\"R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b2\u0010B\u001a\u0004\b<\u0010CR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bD\u0010 ¨\u0006F"}, d2 = {"Lcom/oplus/aiunit/vision/wok;", "", "", "sessionId", "", "sportType", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "sessionOwner", "Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "sessionSource", "messageTimestampMs", "Lcom/oplus/aiunit/vision/g1k;", "goal", "", "Lcom/oplus/aiunit/vision/h1k;", "heartRateZones", "Lcom/oplus/aiunit/vision/u0k;", "fatBurnZones", "", "isFatBurnMode", "Lcom/oplus/aiunit/vision/v0k;", "featureConfig", "fatMax", "Lcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;", "operateSource", "", "sportName", "<init>", "(JILcom/heytap/sports/cast/watch/routing/CastEndpoint;Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;JLcom/oplus/aiunit/vision/g1k;Ljava/util/List;Ljava/util/List;ZLcom/oplus/aiunit/vision/v0k;ILcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JILcom/heytap/sports/cast/watch/routing/CastEndpoint;Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;JLcom/oplus/aiunit/vision/g1k;Ljava/util/List;Ljava/util/List;ZLcom/oplus/aiunit/vision/v0k;ILcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;Ljava/lang/String;)Lcom/oplus/aiunit/vision/wok;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "J", "j", "()J", "b", "I", "n", "c", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "k", "()Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "d", "Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "e", CmcdData.STREAMING_FORMAT_HLS, "f", "Lcom/oplus/aiunit/vision/g1k;", "()Lcom/oplus/aiunit/vision/g1k;", "g", "Ljava/util/List;", "()Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "o", "()Z", "Lcom/oplus/aiunit/vision/v0k;", "()Lcom/oplus/aiunit/vision/v0k;", "Lcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;", "()Lcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.wok, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportSessionStartSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long sessionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int sportType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final CastEndpoint sessionOwner;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportSessionSource sessionSource;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long messageTimestampMs;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final SportCastGoal goal;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SportCastHeartRateZone> heartRateZones;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SportCastFatBurnZone> fatBurnZones;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean isFatBurnMode;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final SportCastFeatureConfig featureConfig;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int fatMax;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastOperateSource operateSource;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final String sportName;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.wok$a */
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CastEndpoint.values().length];
            try {
                iArr[CastEndpoint.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CastEndpoint.TABLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CastEndpoint.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SportSessionStartSnapshot(long j, int i, @NotNull CastEndpoint sessionOwner, @NotNull SportSessionSource sessionSource, long j2, @Nullable SportCastGoal sportCastGoal, @NotNull List<SportCastHeartRateZone> heartRateZones, @NotNull List<SportCastFatBurnZone> fatBurnZones, boolean z, @Nullable SportCastFeatureConfig sportCastFeatureConfig, int i2, @NotNull SportCastOperateSource operateSource, @Nullable String str) {
        Intrinsics.checkNotNullParameter(sessionOwner, "sessionOwner");
        Intrinsics.checkNotNullParameter(sessionSource, "sessionSource");
        Intrinsics.checkNotNullParameter(heartRateZones, "heartRateZones");
        Intrinsics.checkNotNullParameter(fatBurnZones, "fatBurnZones");
        Intrinsics.checkNotNullParameter(operateSource, "operateSource");
        this.sessionId = j;
        this.sportType = i;
        this.sessionOwner = sessionOwner;
        this.sessionSource = sessionSource;
        this.messageTimestampMs = j2;
        this.goal = sportCastGoal;
        this.heartRateZones = heartRateZones;
        this.fatBurnZones = fatBurnZones;
        this.isFatBurnMode = z;
        this.featureConfig = sportCastFeatureConfig;
        this.fatMax = i2;
        this.operateSource = operateSource;
        this.sportName = str;
    }

    @NotNull
    public final SportSessionStartSnapshot a(long sessionId, int sportType, @NotNull CastEndpoint sessionOwner, @NotNull SportSessionSource sessionSource, long messageTimestampMs, @Nullable SportCastGoal goal, @NotNull List<SportCastHeartRateZone> heartRateZones, @NotNull List<SportCastFatBurnZone> fatBurnZones, boolean isFatBurnMode, @Nullable SportCastFeatureConfig featureConfig, int fatMax, @NotNull SportCastOperateSource operateSource, @Nullable String sportName) {
        Intrinsics.checkNotNullParameter(sessionOwner, "sessionOwner");
        Intrinsics.checkNotNullParameter(sessionSource, "sessionSource");
        Intrinsics.checkNotNullParameter(heartRateZones, "heartRateZones");
        Intrinsics.checkNotNullParameter(fatBurnZones, "fatBurnZones");
        Intrinsics.checkNotNullParameter(operateSource, "operateSource");
        return new SportSessionStartSnapshot(sessionId, sportType, sessionOwner, sessionSource, messageTimestampMs, goal, heartRateZones, fatBurnZones, isFatBurnMode, featureConfig, fatMax, operateSource, sportName);
    }

    @NotNull
    public final List<SportCastFatBurnZone> c() {
        return this.fatBurnZones;
    }

    /* renamed from: d, reason: from getter */
    public final int getFatMax() {
        return this.fatMax;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final SportCastFeatureConfig getFeatureConfig() {
        return this.featureConfig;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportSessionStartSnapshot)) {
            return false;
        }
        SportSessionStartSnapshot sportSessionStartSnapshot = (SportSessionStartSnapshot) other;
        return this.sessionId == sportSessionStartSnapshot.sessionId && this.sportType == sportSessionStartSnapshot.sportType && this.sessionOwner == sportSessionStartSnapshot.sessionOwner && this.sessionSource == sportSessionStartSnapshot.sessionSource && this.messageTimestampMs == sportSessionStartSnapshot.messageTimestampMs && Intrinsics.areEqual(this.goal, sportSessionStartSnapshot.goal) && Intrinsics.areEqual(this.heartRateZones, sportSessionStartSnapshot.heartRateZones) && Intrinsics.areEqual(this.fatBurnZones, sportSessionStartSnapshot.fatBurnZones) && this.isFatBurnMode == sportSessionStartSnapshot.isFatBurnMode && Intrinsics.areEqual(this.featureConfig, sportSessionStartSnapshot.featureConfig) && this.fatMax == sportSessionStartSnapshot.fatMax && this.operateSource == sportSessionStartSnapshot.operateSource && Intrinsics.areEqual(this.sportName, sportSessionStartSnapshot.sportName);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final SportCastGoal getGoal() {
        return this.goal;
    }

    @NotNull
    public final List<SportCastHeartRateZone> g() {
        return this.heartRateZones;
    }

    /* renamed from: h, reason: from getter */
    public final long getMessageTimestampMs() {
        return this.messageTimestampMs;
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.sessionId) * 31) + Integer.hashCode(this.sportType)) * 31) + this.sessionOwner.hashCode()) * 31) + this.sessionSource.hashCode()) * 31) + Long.hashCode(this.messageTimestampMs)) * 31;
        SportCastGoal sportCastGoal = this.goal;
        int iHashCode2 = (((((((iHashCode + (sportCastGoal == null ? 0 : sportCastGoal.hashCode())) * 31) + this.heartRateZones.hashCode()) * 31) + this.fatBurnZones.hashCode()) * 31) + Boolean.hashCode(this.isFatBurnMode)) * 31;
        SportCastFeatureConfig sportCastFeatureConfig = this.featureConfig;
        int iHashCode3 = (((((iHashCode2 + (sportCastFeatureConfig == null ? 0 : sportCastFeatureConfig.hashCode())) * 31) + Integer.hashCode(this.fatMax)) * 31) + this.operateSource.hashCode()) * 31;
        String str = this.sportName;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final SportCastOperateSource getOperateSource() {
        return this.operateSource;
    }

    /* renamed from: j, reason: from getter */
    public final long getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final CastEndpoint getSessionOwner() {
        return this.sessionOwner;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final SportSessionSource getSessionSource() {
        return this.sessionSource;
    }

    @Nullable
    /* renamed from: m, reason: from getter */
    public final String getSportName() {
        return this.sportName;
    }

    /* renamed from: n, reason: from getter */
    public final int getSportType() {
        return this.sportType;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getIsFatBurnMode() {
        return this.isFatBurnMode;
    }

    @NotNull
    public String toString() {
        return "SportSessionStartSnapshot(sessionId=" + this.sessionId + ", sportType=" + this.sportType + ", sessionOwner=" + this.sessionOwner + ", sessionSource=" + this.sessionSource + ", messageTimestampMs=" + this.messageTimestampMs + ", goal=" + this.goal + ", heartRateZones=" + this.heartRateZones + ", fatBurnZones=" + this.fatBurnZones + ", isFatBurnMode=" + this.isFatBurnMode + ", featureConfig=" + this.featureConfig + ", fatMax=" + this.fatMax + ", operateSource=" + this.operateSource + ", sportName=" + this.sportName + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ SportSessionStartSnapshot(long r19, int r21, com.heytap.sports.cast.watch.routing.CastEndpoint r22, com.heytap.sports.cast.watch.protocol.SportSessionSource r23, long r24, com.oplus.aiunit.vision.SportCastGoal r26, java.util.List r27, java.util.List r28, boolean r29, com.oplus.aiunit.vision.SportCastFeatureConfig r30, int r31, com.heytap.sports.cast.watch.protocol.SportCastOperateSource r32, java.lang.String r33, int r34, kotlin.jvm.internal.DefaultConstructorMarker r35) {
        /*
            r18 = this;
            r0 = r34
            r1 = r0 & 8
            if (r1 == 0) goto L27
            int[] r1 = com.oplus.aiunit.vision.SportSessionStartSnapshot.a.$EnumSwitchMapping$0
            int r2 = r22.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L23
            r2 = 2
            if (r1 == r2) goto L20
            r2 = 3
            if (r1 != r2) goto L1a
            com.heytap.sports.cast.watch.protocol.SportSessionSource r1 = com.heytap.sports.cast.watch.protocol.SportSessionSource.UNKNOWN
            goto L25
        L1a:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L20:
            com.heytap.sports.cast.watch.protocol.SportSessionSource r1 = com.heytap.sports.cast.watch.protocol.SportSessionSource.TABLET
            goto L25
        L23:
            com.heytap.sports.cast.watch.protocol.SportSessionSource r1 = com.heytap.sports.cast.watch.protocol.SportSessionSource.PHONE
        L25:
            r7 = r1
            goto L29
        L27:
            r7 = r23
        L29:
            r1 = r0 & 512(0x200, float:7.17E-43)
            r2 = 0
            if (r1 == 0) goto L30
            r14 = r2
            goto L32
        L30:
            r14 = r30
        L32:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L39
            r1 = 0
            r15 = r1
            goto L3b
        L39:
            r15 = r31
        L3b:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L44
            com.heytap.sports.cast.watch.protocol.SportCastOperateSource r1 = com.heytap.sports.cast.watch.protocol.SportCastOperateSource.UNKNOWN
            r16 = r1
            goto L46
        L44:
            r16 = r32
        L46:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L5f
            r17 = r2
            r3 = r19
            r5 = r21
            r6 = r22
            r8 = r24
            r10 = r26
            r11 = r27
            r12 = r28
            r13 = r29
            r2 = r18
            goto L73
        L5f:
            r17 = r33
            r2 = r18
            r3 = r19
            r5 = r21
            r6 = r22
            r8 = r24
            r10 = r26
            r11 = r27
            r12 = r28
            r13 = r29
        L73:
            r2.<init>(r3, r5, r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.SportSessionStartSnapshot.<init>(long, int, com.heytap.sports.cast.watch.routing.CastEndpoint, com.heytap.sports.cast.watch.protocol.SportSessionSource, long, com.oplus.aiunit.vision.g1k, java.util.List, java.util.List, boolean, com.oplus.aiunit.vision.v0k, int, com.heytap.sports.cast.watch.protocol.SportCastOperateSource, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
