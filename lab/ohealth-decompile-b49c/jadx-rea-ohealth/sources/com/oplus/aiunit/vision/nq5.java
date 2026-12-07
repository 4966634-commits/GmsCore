package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \n2\u00020\u0001:\u0004\n\u000f\u0010\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/nq5;", "", "", "status", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "", "b", "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "c", "d", "Lcom/oplus/aiunit/vision/nq5$b;", "Lcom/oplus/aiunit/vision/nq5$c;", "Lcom/oplus/aiunit/vision/nq5$d;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class nq5 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int status;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/nq5$a;", "", "<init>", "()V", "", "status", "Lcom/oplus/aiunit/vision/nq5;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/vision/nq5;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nq5$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final nq5 a(int status) {
            return status != 1 ? status != 2 ? d.c : c.c : b.c;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/nq5$b;", "Lcom/oplus/aiunit/vision/nq5;", "<init>", "()V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends nq5 {

        @NotNull
        public static final b c = new b();

        public b() {
            super(1, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/nq5$c;", "Lcom/oplus/aiunit/vision/nq5;", "<init>", "()V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends nq5 {

        @NotNull
        public static final c c = new c();

        public c() {
            super(2, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/nq5$d;", "Lcom/oplus/aiunit/vision/nq5;", "<init>", "()V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends nq5 {

        @NotNull
        public static final d c = new d();

        public d() {
            super(-1, null);
        }
    }

    public /* synthetic */ nq5(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* renamed from: a, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final boolean b() {
        return this instanceof b;
    }

    @NotNull
    public String toString() {
        if (Intrinsics.areEqual(this, b.c)) {
            return "DeviceAppIsInstall";
        }
        if (Intrinsics.areEqual(this, c.c)) {
            return "DeviceAppIsNotInstall";
        }
        if (Intrinsics.areEqual(this, d.c)) {
            return "UnKnown";
        }
        throw new NoWhenBranchMatchedException();
    }

    public nq5(int i) {
        this.status = i;
    }
}
