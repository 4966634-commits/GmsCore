package com.oplus.aiunit.vision;

import android.net.http.SslError;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/mz6;", "Lcom/oplus/aiunit/vision/pr9;", "<init>", "()V", "handler", "", "c", "(Lcom/oplus/aiunit/vision/pr9;)Z", "Lcom/oplus/aiunit/vision/ls9;", "fragment", "", "errorCode", "", "description", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ls9;ILjava/lang/String;)V", "Landroid/net/http/SslError;", StravaActivity.ERROR, "b", "(Lcom/oplus/aiunit/vision/ls9;Landroid/net/http/SslError;)V", "", "Ljava/util/List;", "errorHandlers", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\ngroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 group.kt\ncom/heytap/webview/extension/ErrorHandlerGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1855#2,2:85\n1855#2,2:87\n*S KotlinDebug\n*F\n+ 1 group.kt\ncom/heytap/webview/extension/ErrorHandlerGroup\n*L\n35#1:85,2\n41#1:87,2\n*E\n"})
/* loaded from: classes7.dex */
public final class mz6 implements pr9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<pr9> errorHandlers = new ArrayList();

    @Override // com.oplus.aiunit.vision.pr9
    public void a(@NotNull ls9 fragment, int errorCode, @NotNull String description) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(description, "description");
        List<pr9> list = this.errorHandlers;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((pr9) it.next()).a(fragment, errorCode, description);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pr9
    public void b(@NotNull ls9 fragment, @NotNull SslError error) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(error, "error");
        List<pr9> list = this.errorHandlers;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((pr9) it.next()).b(fragment, error);
            }
        }
    }

    public final boolean c(@NotNull pr9 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return this.errorHandlers.add(handler);
    }
}
