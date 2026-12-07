package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.h2h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0007\u0005\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/kq4;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/h2h;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/h2h;", "c", "b", "Lcom/oplus/aiunit/vision/kq4$a;", "Lcom/oplus/aiunit/vision/kq4$b;", "Lcom/oplus/aiunit/vision/kq4$c;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class kq4 {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/kq4$a;", "Lcom/oplus/aiunit/vision/kq4;", "", "rspCid", "<init>", "(I)V", "Lcom/oplus/aiunit/vision/h2h$a;", "b", "()Lcom/oplus/aiunit/vision/h2h$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends kq4 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int rspCid;

        public a(int i) {
            super(null);
            this.rspCid = i;
        }

        @Override // com.oplus.aiunit.vision.kq4
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public h2h.a a() {
            return new h2h.a(this.rspCid);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/kq4$b;", "Lcom/oplus/aiunit/vision/kq4;", "", "rspSid", "rspCid", "<init>", "(II)V", "Lcom/oplus/aiunit/vision/h2h$b;", "b", "()Lcom/oplus/aiunit/vision/h2h$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends kq4 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int rspSid;

        /* renamed from: b, reason: from kotlin metadata */
        public final int rspCid;

        public b(int i, int i2) {
            super(null);
            this.rspSid = i;
            this.rspCid = i2;
        }

        @Override // com.oplus.aiunit.vision.kq4
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public h2h.b a() {
            return new h2h.b(this.rspSid, this.rspCid);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/kq4$c;", "Lcom/oplus/aiunit/vision/kq4;", "<init>", "()V", "Lcom/oplus/aiunit/vision/h2h$c;", "b", "()Lcom/oplus/aiunit/vision/h2h$c;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends kq4 {

        @NotNull
        public static final c a = new c();

        public c() {
            super(null);
        }

        @Override // com.oplus.aiunit.vision.kq4
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public h2h.c a() {
            return h2h.c.a;
        }
    }

    public /* synthetic */ kq4(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract h2h a();

    public kq4() {
    }
}
