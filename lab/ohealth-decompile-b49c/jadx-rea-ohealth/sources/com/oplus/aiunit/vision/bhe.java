package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/bhe;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qfc;", "presenter", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qfc;)V", "b", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainHandler", "Ljava/lang/ref/WeakReference;", "c", "Ljava/lang/ref/WeakReference;", "presenterRef", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportLegacyController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportLegacyController.kt\ncom/heytap/sports/move/moving/PhoneSportLegacyController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
/* loaded from: classes7.dex */
public final class bhe {

    @NotNull
    public static final bhe a = new bhe();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static volatile WeakReference<qfc> presenterRef = new WeakReference<>(null);
    public static final int d = 8;

    public final void a(@NotNull qfc presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        presenterRef = new WeakReference<>(presenter);
    }

    public final void b(@NotNull qfc presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        if (presenterRef.get() == presenter) {
            presenterRef.clear();
        }
    }
}
