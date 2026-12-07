package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\u0006\n\u000b\f\r\u0006\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/n56;", "", "", "type", "<init>", "(I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "b", "d", "e", "f", "c", "Lcom/oplus/aiunit/vision/n56$a;", "Lcom/oplus/aiunit/vision/n56$c;", "Lcom/oplus/aiunit/vision/n56$d;", "Lcom/oplus/aiunit/vision/n56$e;", "Lcom/oplus/aiunit/vision/n56$f;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class n56 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/n56$a;", "Lcom/oplus/aiunit/vision/n56;", "<init>", "()V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends n56 {

        @NotNull
        public static final a c = new a();

        public a() {
            super(4, null);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/n56$b;", "", "<init>", "()V", "", "type", "Lcom/oplus/aiunit/vision/n56;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/vision/n56;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.n56$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final n56 a(int type) {
            c cVar = c.c;
            if (type == cVar.getType()) {
                return cVar;
            }
            e eVar = e.c;
            if (type == eVar.getType()) {
                return eVar;
            }
            f fVar = f.c;
            if (type == fVar.getType()) {
                return fVar;
            }
            a aVar = a.c;
            return type == aVar.getType() ? aVar : d.c;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/n56$c;", "Lcom/oplus/aiunit/vision/n56;", "<init>", "()V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends n56 {

        @NotNull
        public static final c c = new c();

        public c() {
            super(3, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/n56$d;", "Lcom/oplus/aiunit/vision/n56;", "<init>", "()V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends n56 {

        @NotNull
        public static final d c = new d();

        public d() {
            super(-1, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/n56$e;", "Lcom/oplus/aiunit/vision/n56;", "<init>", "()V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends n56 {

        @NotNull
        public static final e c = new e();

        public e() {
            super(1, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/n56$f;", "Lcom/oplus/aiunit/vision/n56;", "<init>", "()V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f extends n56 {

        @NotNull
        public static final f c = new f();

        public f() {
            super(2, null);
        }
    }

    public /* synthetic */ n56(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* renamed from: a, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public n56(int i) {
        this.type = i;
    }
}
