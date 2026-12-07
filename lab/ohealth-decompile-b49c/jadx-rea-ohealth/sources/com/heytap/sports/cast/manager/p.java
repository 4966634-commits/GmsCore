package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.cast.manager.q;
import com.heytap.sports.cast.watch.protocol.SportSessionSource;
import com.oplus.aiunit.vision.CastSessionResolution;
import com.oplus.aiunit.vision.SportCastFatBurnZone;
import com.oplus.aiunit.vision.SportCastFeatureConfig;
import com.oplus.aiunit.vision.SportCastHeartRateZone;
import com.oplus.aiunit.vision.SportCastSessionStartResult;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import com.oplus.aiunit.vision.i2k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010!J\u001f\u0010#\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010\u0013J!\u0010%\u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010$\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010&R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R(\u00101\u001a\u0004\u0018\u00010\n2\b\u0010.\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010/\u001a\u0004\b+\u00100R$\u00107\u001a\u0002022\u0006\u0010.\u001a\u0002028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0013\u00108\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b)\u0010\u0019R\u0011\u00109\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b3\u0010\u0016¨\u0006:"}, d2 = {"Lcom/heytap/sports/cast/manager/p;", "", "Lcom/oplus/aiunit/vision/i2k;", "registrationPolicy", "Lcom/heytap/sports/cast/manager/c;", "tokenResolver", "", "persistedTerminalSessionId", "<init>", "(Lcom/oplus/aiunit/vision/i2k;Lcom/heytap/sports/cast/manager/c;Ljava/lang/Long;)V", "Lcom/oplus/aiunit/vision/wok;", "snapshot", "Lcom/oplus/aiunit/vision/z2k;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/wok;)Lcom/oplus/aiunit/vision/z2k;", "j", "", "resumeLocallyStoppedSession", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/wok;Z)Lcom/oplus/aiunit/vision/z2k;", CmcdData.STREAM_TYPE_LIVE, "b", "()Z", "Lcom/heytap/sports/cast/manager/b;", "g", "()Lcom/heytap/sports/cast/manager/b;", "sessionId", "e", "(J)Z", "o", "(J)Lcom/heytap/sports/cast/manager/b;", "", "k", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "n", "preserveExistingPayload", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/wok;Z)V", "Lcom/oplus/aiunit/vision/i2k;", "Lcom/heytap/sports/cast/manager/c;", "c", "Ljava/lang/Long;", "d", "Lcom/heytap/sports/cast/manager/b;", "pendingRegisterToken", "value", "Lcom/oplus/aiunit/vision/wok;", "()Lcom/oplus/aiunit/vision/wok;", "staticSnapshot", "", "f", "I", "getCurrentTrackSportMode", "()I", "currentTrackSportMode", "activeSessionToken", "isTerminalGeneration", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastSessionCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastSessionCoordinator.kt\ncom/heytap/sports/cast/manager/SportCastSessionCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,251:1\n1#2:252\n*E\n"})
/* loaded from: classes7.dex */
public final class p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public i2k registrationPolicy;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final c tokenResolver;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Long persistedTerminalSessionId;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public CastSessionToken pendingRegisterToken;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public SportSessionStartSnapshot staticSnapshot;

    /* renamed from: f, reason: from kotlin metadata */
    public int currentTrackSportMode;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportCastRegistrationDecision.values().length];
            try {
                iArr[SportCastRegistrationDecision.REGISTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportCastRegistrationDecision.SKIP_ALREADY_REGISTERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportCastRegistrationDecision.SKIP_LOCALLY_STOPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public p() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SportCastSessionStartResult i(p pVar, SportSessionStartSnapshot sportSessionStartSnapshot, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return pVar.h(sportSessionStartSnapshot, z);
    }

    public final void a() {
        this.registrationPolicy = new i2k();
        this.tokenResolver.a();
        this.staticSnapshot = null;
        this.currentTrackSportMode = 0;
        this.pendingRegisterToken = null;
    }

    public final boolean b() {
        CastSessionToken castSessionTokenC = c();
        if (castSessionTokenC == null) {
            return false;
        }
        int i = a.$EnumSwitchMapping$0[this.registrationPolicy.d(castSessionTokenC).ordinal()];
        if (i == 1) {
            this.pendingRegisterToken = null;
            return true;
        }
        if (i == 2) {
            this.pendingRegisterToken = null;
            return false;
        }
        if (i == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public final CastSessionToken c() {
        return this.tokenResolver.b();
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final SportSessionStartSnapshot getStaticSnapshot() {
        return this.staticSnapshot;
    }

    public final boolean e(long sessionId) {
        return this.tokenResolver.c(sessionId);
    }

    public final boolean f() {
        return this.tokenResolver.d();
    }

    @Nullable
    public final CastSessionToken g() {
        this.staticSnapshot = null;
        return this.tokenResolver.e();
    }

    @NotNull
    public final SportCastSessionStartResult h(@NotNull SportSessionStartSnapshot snapshot, boolean resumeLocallyStoppedSession) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        long sessionId = snapshot.getSessionId();
        Long l = this.persistedTerminalSessionId;
        if ((l != null && sessionId == l.longValue()) || (this.tokenResolver.d() && this.tokenResolver.c(snapshot.getSessionId()))) {
            this.persistedTerminalSessionId = null;
            this.tokenResolver.a();
            this.registrationPolicy = new i2k();
            this.pendingRegisterToken = null;
        }
        return n(snapshot, resumeLocallyStoppedSession);
    }

    @NotNull
    public final SportCastSessionStartResult j(@NotNull SportSessionStartSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        return n(snapshot, true);
    }

    public final void k() {
        this.registrationPolicy.c(c());
        this.pendingRegisterToken = null;
    }

    @NotNull
    public final SportCastSessionStartResult l(@NotNull SportSessionStartSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        return i(this, snapshot, false, 2, null);
    }

    @NotNull
    public final SportCastSessionStartResult m(@NotNull SportSessionStartSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        return n(snapshot, false);
    }

    public final SportCastSessionStartResult n(SportSessionStartSnapshot snapshot, boolean resumeLocallyStoppedSession) {
        long sessionId = snapshot.getSessionId();
        Long l = this.persistedTerminalSessionId;
        if (l != null && sessionId == l.longValue()) {
            return new SportCastSessionStartResult(CollectionsKt.listOf(q.j.a));
        }
        CastSessionResolution castSessionResolutionF = this.tokenResolver.f(snapshot);
        if (castSessionResolutionF == null) {
            return new SportCastSessionStartResult(CollectionsKt.listOf(q.h.a));
        }
        if (castSessionResolutionF.getIsTerminalGeneration()) {
            return new SportCastSessionStartResult(CollectionsKt.listOf(q.j.a));
        }
        ArrayList arrayList = new ArrayList();
        if (castSessionResolutionF.getIsNewGeneration()) {
            this.pendingRegisterToken = null;
            arrayList.add(new q.NewGeneration(castSessionResolutionF.getToken()));
        } else if (resumeLocallyStoppedSession && this.registrationPolicy.e(castSessionResolutionF.getToken())) {
            arrayList.add(new q.ResumeLocalDisplay(castSessionResolutionF.getToken()));
        }
        if (snapshot.getSessionSource() != SportSessionSource.WATCH) {
            int i = a.$EnumSwitchMapping$0[this.registrationPolicy.d(castSessionResolutionF.getToken()).ordinal()];
            if (i == 1) {
                arrayList.add(q.d.a);
            } else if (i != 2) {
                if (i == 3) {
                    return new SportCastSessionStartResult(CollectionsKt.listOf(q.i.a));
                }
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (this.registrationPolicy.a(castSessionResolutionF.getToken())) {
                return new SportCastSessionStartResult(CollectionsKt.listOf(q.i.a));
            }
            if (!this.registrationPolicy.b(castSessionResolutionF.getToken()) && !Intrinsics.areEqual(this.pendingRegisterToken, castSessionResolutionF.getToken())) {
                arrayList.add(new q.PendingRegister(castSessionResolutionF.getToken()));
                this.pendingRegisterToken = castSessionResolutionF.getToken();
            }
        }
        if (castSessionResolutionF.getIsNewGeneration()) {
            arrayList.add(new q.ResetTrack(castSessionResolutionF.getToken()));
            if (snapshot.getSessionSource() == SportSessionSource.PHONE) {
                arrayList.add(new q.RequestStartCountdown(castSessionResolutionF.getToken()));
            }
        }
        p(snapshot, !castSessionResolutionF.getIsNewGeneration());
        arrayList.add(new q.ApplyStaticSnapshot(snapshot));
        return new SportCastSessionStartResult(arrayList);
    }

    @Nullable
    public final CastSessionToken o(long sessionId) {
        return this.tokenResolver.g(sessionId);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(SportSessionStartSnapshot snapshot, boolean preserveExistingPayload) {
        SportSessionStartSnapshot sportSessionStartSnapshotA;
        String sportName;
        String sportName2;
        boolean z;
        SportCastFeatureConfig featureConfig;
        int fatMax;
        String sportName3;
        SportSessionStartSnapshot sportSessionStartSnapshot = this.staticSnapshot;
        boolean z2 = snapshot.getSportType() == 9;
        if (preserveExistingPayload && sportSessionStartSnapshot != null && ((snapshot.g().isEmpty() && !sportSessionStartSnapshot.g().isEmpty()) || ((snapshot.c().isEmpty() && !sportSessionStartSnapshot.c().isEmpty()) || ((!z2 && !snapshot.getIsFatBurnMode() && sportSessionStartSnapshot.getIsFatBurnMode()) || ((snapshot.getFeatureConfig() == null && sportSessionStartSnapshot.getFeatureConfig() != null) || ((snapshot.getFatMax() <= 0 && sportSessionStartSnapshot.getFatMax() > 0) || (((sportName = snapshot.getSportName()) == null || StringsKt.isBlank(sportName)) && (sportName2 = sportSessionStartSnapshot.getSportName()) != null && !StringsKt.isBlank(sportName2)))))))) {
            List<SportCastHeartRateZone> listG = snapshot.g();
            if (listG.isEmpty()) {
                Intrinsics.checkNotNull(sportSessionStartSnapshot);
                listG = sportSessionStartSnapshot.g();
            }
            List<SportCastHeartRateZone> list = listG;
            List<SportCastFatBurnZone> listC = snapshot.c();
            if (listC.isEmpty()) {
                Intrinsics.checkNotNull(sportSessionStartSnapshot);
                listC = sportSessionStartSnapshot.c();
            }
            List<SportCastFatBurnZone> list2 = listC;
            if (!z2) {
                if (!snapshot.getIsFatBurnMode()) {
                    Intrinsics.checkNotNull(sportSessionStartSnapshot);
                    if (!sportSessionStartSnapshot.getIsFatBurnMode()) {
                        z = false;
                    }
                    featureConfig = snapshot.getFeatureConfig();
                    if (featureConfig == null) {
                        Intrinsics.checkNotNull(sportSessionStartSnapshot);
                        featureConfig = sportSessionStartSnapshot.getFeatureConfig();
                    }
                    SportCastFeatureConfig sportCastFeatureConfig = featureConfig;
                    if (snapshot.getFatMax() <= 0) {
                        fatMax = snapshot.getFatMax();
                    } else {
                        Intrinsics.checkNotNull(sportSessionStartSnapshot);
                        fatMax = sportSessionStartSnapshot.getFatMax();
                    }
                    int i = fatMax;
                    sportName3 = snapshot.getSportName();
                    if (sportName3 == null) {
                        Intrinsics.checkNotNull(sportSessionStartSnapshot);
                        sportName = sportSessionStartSnapshot.getSportName();
                        sportSessionStartSnapshotA = snapshot.a((8181 & 1) != 0 ? snapshot.sessionId : 0L, (8181 & 2) != 0 ? snapshot.sportType : 0, (8181 & 4) != 0 ? snapshot.sessionOwner : null, (8181 & 8) != 0 ? snapshot.sessionSource : null, (8181 & 16) != 0 ? snapshot.messageTimestampMs : 0L, (8181 & 32) != 0 ? snapshot.goal : null, (8181 & 64) != 0 ? snapshot.heartRateZones : list, (8181 & 128) != 0 ? snapshot.fatBurnZones : list2, (8181 & 256) != 0 ? snapshot.isFatBurnMode : z, (8181 & 512) != 0 ? snapshot.featureConfig : sportCastFeatureConfig, (8181 & 1024) != 0 ? snapshot.fatMax : i, (8181 & 2048) != 0 ? snapshot.operateSource : null, (8181 & 4096) != 0 ? snapshot.sportName : sportName);
                    } else {
                        sportName = StringsKt.isBlank(sportName3) ? null : sportName3;
                        if (sportName == null) {
                        }
                        sportSessionStartSnapshotA = snapshot.a((8181 & 1) != 0 ? snapshot.sessionId : 0L, (8181 & 2) != 0 ? snapshot.sportType : 0, (8181 & 4) != 0 ? snapshot.sessionOwner : null, (8181 & 8) != 0 ? snapshot.sessionSource : null, (8181 & 16) != 0 ? snapshot.messageTimestampMs : 0L, (8181 & 32) != 0 ? snapshot.goal : null, (8181 & 64) != 0 ? snapshot.heartRateZones : list, (8181 & 128) != 0 ? snapshot.fatBurnZones : list2, (8181 & 256) != 0 ? snapshot.isFatBurnMode : z, (8181 & 512) != 0 ? snapshot.featureConfig : sportCastFeatureConfig, (8181 & 1024) != 0 ? snapshot.fatMax : i, (8181 & 2048) != 0 ? snapshot.operateSource : null, (8181 & 4096) != 0 ? snapshot.sportName : sportName);
                    }
                }
                z = true;
                featureConfig = snapshot.getFeatureConfig();
                if (featureConfig == null) {
                }
                SportCastFeatureConfig sportCastFeatureConfig2 = featureConfig;
                if (snapshot.getFatMax() <= 0) {
                }
                int i2 = fatMax;
                sportName3 = snapshot.getSportName();
                if (sportName3 == null) {
                }
            }
        } else if (z2) {
            String sportName4 = snapshot.getSportName();
            sportSessionStartSnapshotA = snapshot.a((8181 & 1) != 0 ? snapshot.sessionId : 0L, (8181 & 2) != 0 ? snapshot.sportType : 0, (8181 & 4) != 0 ? snapshot.sessionOwner : null, (8181 & 8) != 0 ? snapshot.sessionSource : null, (8181 & 16) != 0 ? snapshot.messageTimestampMs : 0L, (8181 & 32) != 0 ? snapshot.goal : null, (8181 & 64) != 0 ? snapshot.heartRateZones : null, (8181 & 128) != 0 ? snapshot.fatBurnZones : null, (8181 & 256) != 0 ? snapshot.isFatBurnMode : false, (8181 & 512) != 0 ? snapshot.featureConfig : null, (8181 & 1024) != 0 ? snapshot.fatMax : 0, (8181 & 2048) != 0 ? snapshot.operateSource : null, (8181 & 4096) != 0 ? snapshot.sportName : (sportName4 == null || StringsKt.isBlank(sportName4)) ? null : sportName4);
        } else {
            String sportName5 = snapshot.getSportName();
            if (sportName5 != null && !StringsKt.isBlank(sportName5)) {
                sportName = sportName5;
            }
            sportSessionStartSnapshotA = Intrinsics.areEqual(sportName, snapshot.getSportName()) ? snapshot : snapshot.a((8181 & 1) != 0 ? snapshot.sessionId : 0L, (8181 & 2) != 0 ? snapshot.sportType : 0, (8181 & 4) != 0 ? snapshot.sessionOwner : null, (8181 & 8) != 0 ? snapshot.sessionSource : null, (8181 & 16) != 0 ? snapshot.messageTimestampMs : 0L, (8181 & 32) != 0 ? snapshot.goal : null, (8181 & 64) != 0 ? snapshot.heartRateZones : null, (8181 & 128) != 0 ? snapshot.fatBurnZones : null, (8181 & 256) != 0 ? snapshot.isFatBurnMode : false, (8181 & 512) != 0 ? snapshot.featureConfig : null, (8181 & 1024) != 0 ? snapshot.fatMax : 0, (8181 & 2048) != 0 ? snapshot.operateSource : null, (8181 & 4096) != 0 ? snapshot.sportName : sportName);
        }
        this.staticSnapshot = sportSessionStartSnapshotA;
        this.currentTrackSportMode = snapshot.getSportType();
    }

    public p(@NotNull i2k registrationPolicy, @NotNull c tokenResolver, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(registrationPolicy, "registrationPolicy");
        Intrinsics.checkNotNullParameter(tokenResolver, "tokenResolver");
        this.registrationPolicy = registrationPolicy;
        this.tokenResolver = tokenResolver;
        this.persistedTerminalSessionId = (l == null || !CastSessionToken.INSTANCE.b(l.longValue())) ? null : l;
    }

    public /* synthetic */ p(i2k i2kVar, c cVar, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new i2k() : i2kVar, (i & 2) != 0 ? new c() : cVar, (i & 4) != 0 ? null : l);
    }
}
