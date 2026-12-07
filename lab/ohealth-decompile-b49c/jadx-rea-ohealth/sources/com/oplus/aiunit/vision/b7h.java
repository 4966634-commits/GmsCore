package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/b7h;", "Lcom/oplus/aiunit/vision/zv9;", "<init>", "()V", "routerInterceptor", "", "b", "(Lcom/oplus/aiunit/vision/zv9;)V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/a7h;", "router", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/a7h;)Z", "", "Ljava/util/List;", "routerInterceptors", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\ngroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 group.kt\ncom/heytap/webview/extension/RouterInterceptorGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1855#2,2:85\n*S KotlinDebug\n*F\n+ 1 group.kt\ncom/heytap/webview/extension/RouterInterceptorGroup\n*L\n76#1:85,2\n*E\n"})
/* loaded from: classes7.dex */
public final class b7h implements zv9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<zv9> routerInterceptors = new ArrayList();

    @Override // com.oplus.aiunit.vision.zv9
    public boolean a(@NotNull Context context, @NotNull RouterData router) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(router, "router");
        List<zv9> list = this.routerInterceptors;
        if (list == null) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((zv9) it.next()).a(context, router)) {
                return true;
            }
        }
        return false;
    }

    public final void b(@NotNull zv9 routerInterceptor) {
        Intrinsics.checkNotNullParameter(routerInterceptor, "routerInterceptor");
        this.routerInterceptors.add(0, routerInterceptor);
    }
}
