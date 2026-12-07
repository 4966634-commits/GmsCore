package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/h2h;", "", "<init>", "()V", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/oplus/aiunit/vision/h2h$a;", "Lcom/oplus/aiunit/vision/h2h$b;", "Lcom/oplus/aiunit/vision/h2h$c;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class h2h {

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/h2h$a;", "Lcom/oplus/aiunit/vision/h2h;", "", "rspCid", "<init>", "(I)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends h2h {

        /* renamed from: a, reason: from kotlin metadata */
        public final int rspCid;

        public a(int i) {
            super(null);
            this.rspCid = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getRspCid() {
            return this.rspCid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof a) && super.equals(other) && this.rspCid == ((a) other).rspCid;
        }

        public int hashCode() {
            return (super.hashCode() * 31) + this.rspCid;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u000e\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/h2h$b;", "Lcom/oplus/aiunit/vision/h2h;", "", "rspSid", "rspCid", "<init>", "(II)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends h2h {

        /* renamed from: a, reason: from kotlin metadata */
        public final int rspSid;

        /* renamed from: b, reason: from kotlin metadata */
        public final int rspCid;

        public b(int i, int i2) {
            super(null);
            this.rspSid = i;
            this.rspCid = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getRspCid() {
            return this.rspCid;
        }

        /* renamed from: b, reason: from getter */
        public final int getRspSid() {
            return this.rspSid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b) || !super.equals(other)) {
                return false;
            }
            b bVar = (b) other;
            return this.rspSid == bVar.rspSid && this.rspCid == bVar.rspCid;
        }

        public int hashCode() {
            return (((super.hashCode() * 31) + this.rspSid) * 31) + this.rspCid;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/h2h$c;", "Lcom/oplus/aiunit/vision/h2h;", "<init>", "()V", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends h2h {

        @NotNull
        public static final c a = new c();

        public c() {
            super(null);
        }
    }

    public /* synthetic */ h2h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public h2h() {
    }
}
