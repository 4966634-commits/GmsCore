package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \n2\u00020\u0001:\u0003\n\u000b\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/h3o;", "", "", "type", "<init>", "(I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getType", "()I", "b", "c", "Lcom/oplus/aiunit/vision/h3o$a;", "Lcom/oplus/aiunit/vision/h3o$c;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class h3o {

    /* renamed from: a, reason: from kotlin metadata */
    public final int type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/h3o$a;", "Lcom/oplus/aiunit/vision/h3o;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends h3o {

        @NotNull
        public static final a c = new a();

        public a() {
            super(2, null);
        }

        @NotNull
        public String toString() {
            return "Cloud";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/h3o$c;", "Lcom/oplus/aiunit/vision/h3o;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends h3o {

        @NotNull
        public static final c c = new c();

        public c() {
            super(1, null);
        }

        @NotNull
        public String toString() {
            return "Local";
        }
    }

    public /* synthetic */ h3o(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    public h3o(int i) {
        this.type = i;
    }
}
