package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\u000bB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/ski;", "", "", "param", "", "priority", "<init>", "(Ljava/lang/String;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "I", "()I", "Lcom/oplus/aiunit/vision/ski$a;", "Lcom/oplus/aiunit/vision/ski$b;", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class ski {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String param;

    /* renamed from: b, reason: from kotlin metadata */
    public final int priority;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/ski$a;", "Lcom/oplus/aiunit/vision/ski;", "", "cardNum", "<init>", "(I)V", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ski {
        public a(int i) {
            super(String.valueOf(i), 1, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/ski$b;", "Lcom/oplus/aiunit/vision/ski;", "<init>", "()V", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ski {
        public b() {
            super("", 2, null);
        }
    }

    public /* synthetic */ ski(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getParam() {
        return this.param;
    }

    /* renamed from: b, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    public ski(String str, int i) {
        this.param = str;
        this.priority = i;
    }
}
