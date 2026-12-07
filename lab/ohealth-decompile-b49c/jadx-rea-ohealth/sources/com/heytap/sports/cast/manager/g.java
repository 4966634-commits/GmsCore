package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0012\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0082\u0001\u0012\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/heytap/sports/cast/manager/g;", "", "o", TtmlNode.TAG_P, "q", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "n", CmcdData.OBJECT_TYPE_MANIFEST, "k", "j", "g", "d", "b", "c", "f", "r", "Lcom/heytap/sports/cast/manager/g$a;", "Lcom/heytap/sports/cast/manager/g$b;", "Lcom/heytap/sports/cast/manager/g$c;", "Lcom/heytap/sports/cast/manager/g$d;", "Lcom/heytap/sports/cast/manager/g$e;", "Lcom/heytap/sports/cast/manager/g$f;", "Lcom/heytap/sports/cast/manager/g$g;", "Lcom/heytap/sports/cast/manager/g$h;", "Lcom/heytap/sports/cast/manager/g$i;", "Lcom/heytap/sports/cast/manager/g$j;", "Lcom/heytap/sports/cast/manager/g$k;", "Lcom/heytap/sports/cast/manager/g$l;", "Lcom/heytap/sports/cast/manager/g$m;", "Lcom/heytap/sports/cast/manager/g$n;", "Lcom/heytap/sports/cast/manager/g$o;", "Lcom/heytap/sports/cast/manager/g$p;", "Lcom/heytap/sports/cast/manager/g$q;", "Lcom/heytap/sports/cast/manager/g$r;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface g {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/sports/cast/manager/g$a;", "Lcom/heytap/sports/cast/manager/g;", "", "realtimeActionToken", "sessionId", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Long;", "()Ljava/lang/Long;", "b", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$a, reason: from toString */
    public static final /* data */ class CancelEndConfirmation implements g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long realtimeActionToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long sessionId;

        public CancelEndConfirmation(@Nullable Long l, @Nullable Long l2) {
            this.realtimeActionToken = l;
            this.sessionId = l2;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Long getRealtimeActionToken() {
            return this.realtimeActionToken;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Long getSessionId() {
            return this.sessionId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CancelEndConfirmation)) {
                return false;
            }
            CancelEndConfirmation cancelEndConfirmation = (CancelEndConfirmation) other;
            return Intrinsics.areEqual(this.realtimeActionToken, cancelEndConfirmation.realtimeActionToken) && Intrinsics.areEqual(this.sessionId, cancelEndConfirmation.sessionId);
        }

        public int hashCode() {
            Long l = this.realtimeActionToken;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            Long l2 = this.sessionId;
            return iHashCode + (l2 != null ? l2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CancelEndConfirmation(realtimeActionToken=" + this.realtimeActionToken + ", sessionId=" + this.sessionId + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/g$b;", "Lcom/heytap/sports/cast/manager/g;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements g {

        @NotNull
        public static final b a = new b();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/g$c;", "Lcom/heytap/sports/cast/manager/g;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements g {

        @NotNull
        public static final c a = new c();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/g$d;", "Lcom/heytap/sports/cast/manager/g;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements g {

        @NotNull
        public static final d a = new d();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/sports/cast/manager/g$e;", "Lcom/heytap/sports/cast/manager/g;", "", "realtimeActionToken", "sessionId", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Long;", "()Ljava/lang/Long;", "b", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$e, reason: from toString */
    public static final /* data */ class EndWithoutSave implements g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long realtimeActionToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long sessionId;

        public EndWithoutSave(@Nullable Long l, @Nullable Long l2) {
            this.realtimeActionToken = l;
            this.sessionId = l2;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Long getRealtimeActionToken() {
            return this.realtimeActionToken;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Long getSessionId() {
            return this.sessionId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EndWithoutSave)) {
                return false;
            }
            EndWithoutSave endWithoutSave = (EndWithoutSave) other;
            return Intrinsics.areEqual(this.realtimeActionToken, endWithoutSave.realtimeActionToken) && Intrinsics.areEqual(this.sessionId, endWithoutSave.sessionId);
        }

        public int hashCode() {
            Long l = this.realtimeActionToken;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            Long l2 = this.sessionId;
            return iHashCode + (l2 != null ? l2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EndWithoutSave(realtimeActionToken=" + this.realtimeActionToken + ", sessionId=" + this.sessionId + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/cast/manager/g$f;", "Lcom/heytap/sports/cast/manager/g;", "", DownloadService.KEY_FOREGROUND, "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$f, reason: from toString */
    public static final /* data */ class MainAppForegroundChanged implements g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean foreground;

        public MainAppForegroundChanged(boolean z) {
            this.foreground = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getForeground() {
            return this.foreground;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MainAppForegroundChanged) && this.foreground == ((MainAppForegroundChanged) other).foreground;
        }

        public int hashCode() {
            return Boolean.hashCode(this.foreground);
        }

        @NotNull
        public String toString() {
            return "MainAppForegroundChanged(foreground=" + this.foreground + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/g$g;", "Lcom/heytap/sports/cast/manager/g;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$g, reason: collision with other inner class name */
    public static final class C0476g implements g {

        @NotNull
        public static final C0476g a = new C0476g();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/cast/manager/g$h;", "Lcom/heytap/sports/cast/manager/g;", "", "source", "", "realtimeActionToken", "requestedAction", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$h, reason: from toString */
    public static final /* data */ class PauseResume implements g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String source;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long realtimeActionToken;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String requestedAction;

        public PauseResume(@Nullable String str, @Nullable Long l, @Nullable String str2) {
            this.source = str;
            this.realtimeActionToken = l;
            this.requestedAction = str2;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Long getRealtimeActionToken() {
            return this.realtimeActionToken;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final String getRequestedAction() {
            return this.requestedAction;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PauseResume)) {
                return false;
            }
            PauseResume pauseResume = (PauseResume) other;
            return Intrinsics.areEqual(this.source, pauseResume.source) && Intrinsics.areEqual(this.realtimeActionToken, pauseResume.realtimeActionToken) && Intrinsics.areEqual(this.requestedAction, pauseResume.requestedAction);
        }

        public int hashCode() {
            String str = this.source;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Long l = this.realtimeActionToken;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            String str2 = this.requestedAction;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PauseResume(source=" + this.source + ", realtimeActionToken=" + this.realtimeActionToken + ", requestedAction=" + this.requestedAction + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/manager/g$i;", "Lcom/heytap/sports/cast/manager/g;", "", "realtimeActionToken", "<init>", "(Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Long;", "()Ljava/lang/Long;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$i, reason: from toString */
    public static final /* data */ class PreEndCalibration implements g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long realtimeActionToken;

        public PreEndCalibration(@Nullable Long l) {
            this.realtimeActionToken = l;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Long getRealtimeActionToken() {
            return this.realtimeActionToken;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PreEndCalibration) && Intrinsics.areEqual(this.realtimeActionToken, ((PreEndCalibration) other).realtimeActionToken);
        }

        public int hashCode() {
            Long l = this.realtimeActionToken;
            if (l == null) {
                return 0;
            }
            return l.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreEndCalibration(realtimeActionToken=" + this.realtimeActionToken + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/cast/manager/g$j;", "Lcom/heytap/sports/cast/manager/g;", "", "recordId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$j, reason: from toString */
    public static final /* data */ class RecordReadyClicked implements g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String recordId;

        /* JADX WARN: Multi-variable type inference failed */
        public RecordReadyClicked() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getRecordId() {
            return this.recordId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecordReadyClicked) && Intrinsics.areEqual(this.recordId, ((RecordReadyClicked) other).recordId);
        }

        public int hashCode() {
            String str = this.recordId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecordReadyClicked(recordId=" + this.recordId + ")";
        }

        public RecordReadyClicked(@Nullable String str) {
            this.recordId = str;
        }

        public /* synthetic */ RecordReadyClicked(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/g$k;", "Lcom/heytap/sports/cast/manager/g;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class k implements g {

        @NotNull
        public static final k a = new k();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/manager/g$l;", "Lcom/heytap/sports/cast/manager/g;", "", "realtimeActionToken", "<init>", "(Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Long;", "()Ljava/lang/Long;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$l, reason: from toString */
    public static final /* data */ class Stop implements g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long realtimeActionToken;

        public Stop(@Nullable Long l) {
            this.realtimeActionToken = l;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Long getRealtimeActionToken() {
            return this.realtimeActionToken;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Stop) && Intrinsics.areEqual(this.realtimeActionToken, ((Stop) other).realtimeActionToken);
        }

        public int hashCode() {
            Long l = this.realtimeActionToken;
            if (l == null) {
                return 0;
            }
            return l.hashCode();
        }

        @NotNull
        public String toString() {
            return "Stop(realtimeActionToken=" + this.realtimeActionToken + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/g$m;", "Lcom/heytap/sports/cast/manager/g;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class m implements g {

        @NotNull
        public static final m a = new m();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/sports/cast/manager/g$n;", "Lcom/heytap/sports/cast/manager/g;", "", "calibrationType", "", "calibrationValue", "", "realtimeActionToken", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$n, reason: from toString */
    public static final /* data */ class StopWithCalibration implements g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String calibrationType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer calibrationValue;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long realtimeActionToken;

        public StopWithCalibration(@Nullable String str, @Nullable Integer num, @Nullable Long l) {
            this.calibrationType = str;
            this.calibrationValue = num;
            this.realtimeActionToken = l;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getCalibrationType() {
            return this.calibrationType;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Integer getCalibrationValue() {
            return this.calibrationValue;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final Long getRealtimeActionToken() {
            return this.realtimeActionToken;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StopWithCalibration)) {
                return false;
            }
            StopWithCalibration stopWithCalibration = (StopWithCalibration) other;
            return Intrinsics.areEqual(this.calibrationType, stopWithCalibration.calibrationType) && Intrinsics.areEqual(this.calibrationValue, stopWithCalibration.calibrationValue) && Intrinsics.areEqual(this.realtimeActionToken, stopWithCalibration.realtimeActionToken);
        }

        public int hashCode() {
            String str = this.calibrationType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.calibrationValue;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Long l = this.realtimeActionToken;
            return iHashCode2 + (l != null ? l.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StopWithCalibration(calibrationType=" + this.calibrationType + ", calibrationValue=" + this.calibrationValue + ", realtimeActionToken=" + this.realtimeActionToken + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/cast/manager/g$o;", "Lcom/heytap/sports/cast/manager/g;", "", "source", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$o, reason: from toString */
    public static final /* data */ class SwitchToFloat implements g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String source;

        public SwitchToFloat(@Nullable String str) {
            this.source = str;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SwitchToFloat) && Intrinsics.areEqual(this.source, ((SwitchToFloat) other).source);
        }

        public int hashCode() {
            String str = this.source;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "SwitchToFloat(source=" + this.source + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/g$p;", "Lcom/heytap/sports/cast/manager/g;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class p implements g {

        @NotNull
        public static final p a = new p();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/cast/manager/g$q;", "Lcom/heytap/sports/cast/manager/g;", "", "source", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.g$q, reason: from toString */
    public static final /* data */ class SwitchToRealTime implements g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String source;

        public SwitchToRealTime(@Nullable String str) {
            this.source = str;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SwitchToRealTime) && Intrinsics.areEqual(this.source, ((SwitchToRealTime) other).source);
        }

        public int hashCode() {
            String str = this.source;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "SwitchToRealTime(source=" + this.source + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/g$r;", "Lcom/heytap/sports/cast/manager/g;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class r implements g {

        @NotNull
        public static final r a = new r();
    }
}
