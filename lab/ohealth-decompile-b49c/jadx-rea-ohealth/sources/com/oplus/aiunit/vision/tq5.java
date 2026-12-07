package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \b2\u00020\u0001:\u0003\b\n\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/tq5;", "", "", "value", "<init>", "(I)V", "role", "", "b", "(Lcom/oplus/aiunit/vision/tq5;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "c", "Lcom/oplus/aiunit/vision/tq5$a;", "Lcom/oplus/aiunit/vision/tq5$c;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class tq5 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int value;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/tq5$a;", "Lcom/oplus/aiunit/vision/tq5;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends tq5 {

        @NotNull
        public static final a c = new a();

        public a() {
            super(3, null);
        }

        @NotNull
        public String toString() {
            return "AllRole";
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/tq5$b;", "", "<init>", "()V", "", "roleValue", "Lcom/oplus/aiunit/vision/tq5$c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/vision/tq5$c;", "NONE", "I", "PRIMARY", "SECONDARY", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.tq5$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c a(int roleValue) {
            return roleValue == 2 ? c.C0566c.d : c.b.d;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00072\u00020\u0001:\u0003\n\u000b\u0007B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\b\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/tq5$c;", "Lcom/oplus/aiunit/vision/tq5;", "", "value", "<init>", "(I)V", "", "c", "()Z", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/oplus/aiunit/vision/tq5$c$b;", "Lcom/oplus/aiunit/vision/tq5$c$c;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class c extends tq5 {

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/tq5$c$b;", "Lcom/oplus/aiunit/vision/tq5$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends c {

            @NotNull
            public static final b d = new b();

            public b() {
                super(1, null);
            }

            @NotNull
            public String toString() {
                return "PrimaryRole";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/tq5$c$c;", "Lcom/oplus/aiunit/vision/tq5$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.tq5$c$c, reason: collision with other inner class name */
        public static final class C0566c extends c {

            @NotNull
            public static final C0566c d = new C0566c();

            public C0566c() {
                super(2, null);
            }

            @NotNull
            public String toString() {
                return "SecondaryRole";
            }
        }

        public /* synthetic */ c(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        public final boolean c() {
            return Intrinsics.areEqual(this, b.d);
        }

        public final boolean d() {
            return Intrinsics.areEqual(this, C0566c.d);
        }

        public c(int i) {
            super(i, null);
        }
    }

    public /* synthetic */ tq5(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* renamed from: a, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    public final boolean b(@NotNull tq5 role) {
        Intrinsics.checkNotNullParameter(role, "role");
        return uq5.a(this.value, role);
    }

    public tq5(int i) {
        this.value = i;
    }
}
