package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.common.ntp.TimeStamp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001B7\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB#\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR(\u0010\"\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R(\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/wdn;", "", "Lcom/oplus/aiunit/vision/u2d;", "message", "", "returnTime", "", "", "comments", "", "doComputeDetails", "<init>", "(Lcom/oplus/aiunit/vision/u2d;JLjava/util/List;Z)V", "msgPacket", "(Lcom/oplus/aiunit/vision/u2d;JZ)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "obj", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lcom/oplus/aiunit/vision/u2d;", "b", "()Lcom/oplus/aiunit/vision/u2d;", "Ljava/util/List;", "_comments", "<set-?>", "c", "Ljava/lang/Long;", "getDelay", "()Ljava/lang/Long;", "delay", "d", "getOffset", TypedValues.CycleType.S_WAVE_OFFSET, "e", "J", "getReturnTime", "()J", "f", "Z", "_detailsComputed", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class wdn {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final u2d message;

    /* renamed from: b, reason: from kotlin metadata */
    public List<String> _comments;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Long delay;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Long offset;

    /* renamed from: e, reason: from kotlin metadata */
    public final long returnTime;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean _detailsComputed;

    @JvmOverloads
    public wdn(@Nullable u2d u2dVar, long j, @Nullable List<String> list, boolean z) {
        if (u2dVar == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.returnTime = j;
        this.message = u2dVar;
        this._comments = list;
        if (z) {
            a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        if (this._detailsComputed) {
            return;
        }
        this._detailsComputed = true;
        if (this._comments == null) {
            this._comments = new ArrayList();
        }
        TimeStamp timeStampB = this.message.b();
        if (timeStampB == null) {
            Intrinsics.throwNpe();
        }
        long time = timeStampB.getTime();
        TimeStamp timeStampE = this.message.e();
        if (timeStampE == null) {
            Intrinsics.throwNpe();
        }
        long time2 = timeStampE.getTime();
        TimeStamp timeStampF = this.message.f();
        if (timeStampF == null) {
            Intrinsics.throwNpe();
        }
        long time3 = timeStampF.getTime();
        long j = 0;
        if (timeStampB.getNtpTime() == 0) {
            if (timeStampF.getNtpTime() == 0) {
                List<String> list = this._comments;
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                list.add("Error: zero orig time -- cannot compute delay/offset");
                return;
            }
            this.offset = Long.valueOf(time3 - this.returnTime);
            List<String> list2 = this._comments;
            if (list2 == null) {
                Intrinsics.throwNpe();
            }
            list2.add("Error: zero orig time -- cannot compute delay");
            return;
        }
        if (timeStampE.getNtpTime() == 0 || timeStampF.getNtpTime() == 0) {
            List<String> list3 = this._comments;
            if (list3 == null) {
                Intrinsics.throwNpe();
            }
            list3.add("Warning: zero rcvNtpTime or xmitNtpTime");
            long j2 = this.returnTime;
            if (time > j2) {
                List<String> list4 = this._comments;
                if (list4 == null) {
                    Intrinsics.throwNpe();
                }
                list4.add("Error: OrigTime > DestRcvTime");
            } else {
                this.delay = Long.valueOf(j2 - time);
            }
            if (timeStampE.getNtpTime() != 0) {
                this.offset = Long.valueOf(time2 - time);
                return;
            } else {
                if (timeStampF.getNtpTime() != 0) {
                    this.offset = Long.valueOf(time3 - this.returnTime);
                    return;
                }
                return;
            }
        }
        long j3 = this.returnTime - time;
        if (time3 >= time2) {
            long j4 = time3 - time2;
            if (j4 <= j3) {
                j = j3 - j4;
            } else if (j4 - j3 != 1) {
                List<String> list5 = this._comments;
                if (list5 == null) {
                    Intrinsics.throwNpe();
                }
                list5.add("Warning: processing time > total network time");
            } else if (j3 != 0) {
                List<String> list6 = this._comments;
                if (list6 == null) {
                    Intrinsics.throwNpe();
                }
                list6.add("Info: processing time > total network time by 1 ms -> assume zero delay");
            }
            this.delay = Long.valueOf(j);
            if (time > this.returnTime) {
                List<String> list7 = this._comments;
                if (list7 == null) {
                    Intrinsics.throwNpe();
                }
                list7.add("Error: OrigTime > DestRcvTime");
            }
            this.offset = Long.valueOf(((time2 - time) + (time3 - this.returnTime)) / 2);
        }
        List<String> list8 = this._comments;
        if (list8 == null) {
            Intrinsics.throwNpe();
        }
        list8.add("Error: xmitTime < rcvTime");
        j = j3;
        this.delay = Long.valueOf(j);
        if (time > this.returnTime) {
        }
        this.offset = Long.valueOf(((time2 - time) + (time3 - this.returnTime)) / 2);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final u2d getMessage() {
        return this.message;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(wdn.class, obj.getClass())) {
            wdn wdnVar = (wdn) obj;
            if (this.returnTime == wdnVar.returnTime && Intrinsics.areEqual(this.message, wdnVar.message)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.returnTime) * 31) + this.message.hashCode();
    }

    public wdn(@Nullable u2d u2dVar, long j, boolean z) {
        this(u2dVar, j, null, z);
    }
}
