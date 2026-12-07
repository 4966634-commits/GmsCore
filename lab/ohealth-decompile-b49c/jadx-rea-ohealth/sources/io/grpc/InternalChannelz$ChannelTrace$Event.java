package io.grpc;

import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.pfa;

/* loaded from: classes12.dex */
public final class InternalChannelz$ChannelTrace$Event {
    public final String a;
    public final Severity b;
    public final long c;
    public final pfa d;
    public final pfa e;

    public enum Severity {
        CT_UNKNOWN,
        CT_INFO,
        CT_WARNING,
        CT_ERROR
    }

    public static final class a {
        public String a;
        public Severity b;
        public Long c;
        public pfa d;
        public pfa e;

        public InternalChannelz$ChannelTrace$Event a() {
            jse.t(this.a, "description");
            jse.t(this.b, "severity");
            jse.t(this.c, "timestampNanos");
            jse.z(this.d == null || this.e == null, "at least one of channelRef and subchannelRef must be null");
            return new InternalChannelz$ChannelTrace$Event(this.a, this.b, this.c.longValue(), this.d, this.e);
        }

        public a b(String str) {
            this.a = str;
            return this;
        }

        public a c(Severity severity) {
            this.b = severity;
            return this;
        }

        public a d(pfa pfaVar) {
            this.e = pfaVar;
            return this;
        }

        public a e(long j) {
            this.c = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof InternalChannelz$ChannelTrace$Event) {
            InternalChannelz$ChannelTrace$Event internalChannelz$ChannelTrace$Event = (InternalChannelz$ChannelTrace$Event) obj;
            if (jcd.a(this.a, internalChannelz$ChannelTrace$Event.a) && jcd.a(this.b, internalChannelz$ChannelTrace$Event.b) && this.c == internalChannelz$ChannelTrace$Event.c && jcd.a(this.d, internalChannelz$ChannelTrace$Event.d) && jcd.a(this.e, internalChannelz$ChannelTrace$Event.e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return jcd.b(this.a, this.b, Long.valueOf(this.c), this.d, this.e);
    }

    public String toString() {
        return com.google.common.base.a.c(this).d("description", this.a).d("severity", this.b).c("timestampNanos", this.c).d("channelRef", this.d).d("subchannelRef", this.e).toString();
    }

    public InternalChannelz$ChannelTrace$Event(String str, Severity severity, long j, pfa pfaVar, pfa pfaVar2) {
        this.a = str;
        this.b = (Severity) jse.t(severity, "severity");
        this.c = j;
        this.d = pfaVar;
        this.e = pfaVar2;
    }
}
