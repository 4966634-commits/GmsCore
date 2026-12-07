package com.heytap.sports.cast.realtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.realtime.c;
import com.oplus.aiunit.vision.SportEndSyncResult;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\bJ#\u0010\u0014\u001a\u00020\u00062\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/sports/cast/realtime/b;", "", "", "timeoutMs", "<init>", "(J)V", "Lcom/oplus/aiunit/vision/w8k;", "c", "()Lcom/oplus/aiunit/vision/w8k;", "f", "", "recordId", "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/w8k;", CmcdData.STREAMING_FORMAT_HLS, "g", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "Lcom/heytap/sports/cast/realtime/c;", "effects", "b", "([Lcom/heytap/sports/cast/realtime/c;)Lcom/oplus/aiunit/vision/w8k;", "J", "", "value", "Z", "d", "()Z", "waitingForSync", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: from kotlin metadata */
    public final long timeoutMs;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean waitingForSync;

    public b(long j) {
        this.timeoutMs = j;
    }

    @NotNull
    public final SportEndSyncResult a() {
        if (!this.waitingForSync) {
            return new SportEndSyncResult(null, 1, null);
        }
        this.waitingForSync = false;
        return b(c.a.a, c.b.a);
    }

    public final SportEndSyncResult b(c... effects) {
        return new SportEndSyncResult(ArraysKt.toList(effects));
    }

    @NotNull
    public final SportEndSyncResult c() {
        if (this.waitingForSync) {
            return new SportEndSyncResult(null, 1, null);
        }
        this.waitingForSync = true;
        return b(c.a.a, c.h.a, new c.ScheduleTimeout(this.timeoutMs));
    }

    /* renamed from: d, reason: from getter */
    public final boolean getWaitingForSync() {
        return this.waitingForSync;
    }

    @NotNull
    public final SportEndSyncResult e(@Nullable String recordId) {
        if (!this.waitingForSync) {
            return new SportEndSyncResult(null, 1, null);
        }
        this.waitingForSync = false;
        return (recordId == null || recordId.length() == 0) ? b(c.a.a, c.b.a, c.d.a) : b(c.a.a, c.b.a, c.g.a, new c.NavigateToRecordDetails(recordId));
    }

    @NotNull
    public final SportEndSyncResult f() {
        return !this.waitingForSync ? new SportEndSyncResult(null, 1, null) : b(c.a.a, c.e.a);
    }

    @NotNull
    public final SportEndSyncResult g() {
        return a();
    }

    @NotNull
    public final SportEndSyncResult h() {
        if (!this.waitingForSync) {
            return new SportEndSyncResult(null, 1, null);
        }
        this.waitingForSync = false;
        return b(c.b.a, c.d.a);
    }
}
