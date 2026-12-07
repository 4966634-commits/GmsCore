package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/jr3;", "", "Ljava/lang/Class;", NotificationCompat.CATEGORY_SERVICE, "Lkotlin/Pair;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Class;)Lkotlin/Pair;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public interface jr3 {

    /* renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/jr3$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/jr3;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/jr3;", "()Lcom/oplus/aiunit/vision/jr3;", "DEFAULT", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.jr3$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion b = new Companion();

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final jr3 DEFAULT = new C0534a();

        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/jr3$a$a", "Lcom/oplus/aiunit/vision/jr3;", "Ljava/lang/Class;", NotificationCompat.CATEGORY_SERVICE, "Lkotlin/Pair;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Class;)Lkotlin/Pair;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
        /* renamed from: com.oplus.aiunit.vision.jr3$a$a, reason: collision with other inner class name */
        public static final class C0534a implements jr3 {
            @Override // com.oplus.aiunit.vision.jr3
            @NotNull
            public Pair<String, Integer> a(@NotNull Class<?> service) {
                Intrinsics.checkParameterIsNotNull(service, "service");
                er3 er3Var = (er3) service.getAnnotation(er3.class);
                if (er3Var == null) {
                    throw new IllegalArgumentException("make sure you have set annotation with Module: " + service);
                }
                if (!StringsKt.isBlank(er3Var.configCode())) {
                    return TuplesKt.to(er3Var.configCode(), Integer.valueOf(er3Var.type()));
                }
                throw new IllegalArgumentException("make sure you have set correct module[" + service + "] id");
            }
        }

        @NotNull
        public final jr3 a() {
            return DEFAULT;
        }
    }

    @NotNull
    Pair<String, Integer> a(@NotNull Class<?> service);
}
