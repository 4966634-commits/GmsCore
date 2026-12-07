package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u000b\b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/hz6;", "", "", NotificationCompat.CATEGORY_MESSAGE, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getMsg", "c", "b", "Lcom/oplus/aiunit/vision/hz6$a;", "Lcom/oplus/aiunit/vision/hz6$b;", "Lcom/oplus/aiunit/vision/hz6$c;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class hz6 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String msg;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/hz6$a;", "Lcom/oplus/aiunit/vision/hz6;", "<init>", "()V", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends hz6 {

        @NotNull
        public static final a b = new a();

        public a() {
            super("Disconnect", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/hz6$b;", "Lcom/oplus/aiunit/vision/hz6;", "<init>", "()V", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends hz6 {

        @NotNull
        public static final b b = new b();

        public b() {
            super("SendError", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/hz6$c;", "Lcom/oplus/aiunit/vision/hz6;", "<init>", "()V", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends hz6 {

        @NotNull
        public static final c b = new c();

        public c() {
            super("TimeOut", null);
        }
    }

    public /* synthetic */ hz6(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    /* renamed from: toString, reason: from getter */
    public String getMsg() {
        return this.msg;
    }

    public hz6(String str) {
        this.msg = str;
    }
}
