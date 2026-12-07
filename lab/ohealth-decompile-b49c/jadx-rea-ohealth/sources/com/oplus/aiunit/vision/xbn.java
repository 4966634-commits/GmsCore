package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/xbn;", "", "<init>", "()V", "", "delayMillis", "Lkotlin/Function0;", "", "work", "b", "(JLkotlin/jvm/functions/Function0;)V", "Landroid/os/Handler;", "Landroid/os/Handler;", "uiHandler", "lib_webtheme_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class xbn {

    @NotNull
    public static final xbn a = new xbn();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Handler uiHandler = new Handler(Looper.getMainLooper());

    public static /* synthetic */ void c(xbn xbnVar, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        xbnVar.b(j, function0);
    }

    public static final void d(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public final void b(long delayMillis, @NotNull final Function0<Unit> work) {
        Intrinsics.checkNotNullParameter(work, "work");
        uiHandler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.rbn
            @Override // java.lang.Runnable
            public final void run() {
                xbn.d(work);
            }
        }, delayMillis);
    }
}
