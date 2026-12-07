package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \u00102\u00020\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/spn;", "", "Landroid/content/Context;", "context", "", "version", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "d", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class spn {

    @Nullable
    public static volatile spn c;

    /* renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String version;

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/oplus/aiunit/vision/spn$a", "Lcom/oplus/aiunit/vision/rr9;", "Ljava/lang/Thread;", "p0", "", "p1", "", "c", "(Ljava/lang/Thread;Ljava/lang/Throwable;)Z", "", "b", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/mrn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/mrn;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class a implements rr9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.rr9
        @Nullable
        public mrn a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.rr9
        @NotNull
        public String b() {
            return spn.this.getVersion();
        }

        @Override // com.oplus.aiunit.vision.rr9
        public boolean c(@Nullable Thread p0, @Nullable Throwable p1) {
            if (p1 != null) {
                StackTraceElement[] stackTrace = p1.getStackTrace();
                Intrinsics.checkExpressionValueIsNotNull(stackTrace, "it.stackTrace");
                for (StackTraceElement stack : stackTrace) {
                    Intrinsics.checkExpressionValueIsNotNull(stack, "stack");
                    String className = stack.getClassName();
                    Intrinsics.checkExpressionValueIsNotNull(className, "stack.className");
                    if (StringsKt.contains$default((CharSequence) className, (CharSequence) "cloudconfig", false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/spn$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "version", "", "b", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/spn;", "instance", "Lcom/oplus/aiunit/vision/spn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/spn;", "c", "(Lcom/oplus/aiunit/vision/spn;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.spn$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @Nullable
        public final spn a() {
            return spn.c;
        }

        public final void b(@NotNull Context context, @NotNull String version) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(version, "version");
            if (a() == null) {
                synchronized (Reflection.getOrCreateKotlinClass(spn.class)) {
                    try {
                        Companion companion = spn.INSTANCE;
                        if (companion.a() == null) {
                            companion.c(new spn(context, version, null));
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final void c(@Nullable spn spnVar) {
            spn.c = spnVar;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public spn(Context context, String str) {
        this.context = context;
        this.version = str;
        rpn.a(context, 20246).c(new a());
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public /* synthetic */ spn(Context context, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str);
    }
}
