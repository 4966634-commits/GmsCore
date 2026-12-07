package com.oplus.aiunit.vision;

import android.webkit.ConsoleMessage;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/cz3;", "Lcom/oplus/aiunit/vision/iq9;", "<init>", "()V", "messager", "", "b", "(Lcom/oplus/aiunit/vision/iq9;)Z", "Landroid/webkit/ConsoleMessage;", "message", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/webkit/ConsoleMessage;)V", "", "Ljava/util/List;", "messagers", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\ngroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 group.kt\ncom/heytap/webview/extension/ConsoleMessagerGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1855#2,2:85\n*S KotlinDebug\n*F\n+ 1 group.kt\ncom/heytap/webview/extension/ConsoleMessagerGroup\n*L\n19#1:85,2\n*E\n"})
/* loaded from: classes7.dex */
public final class cz3 implements iq9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<iq9> messagers = new ArrayList();

    @Override // com.oplus.aiunit.vision.iq9
    public void a(@NotNull ConsoleMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        List<iq9> list = this.messagers;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((iq9) it.next()).a(message);
            }
        }
    }

    public final boolean b(@NotNull iq9 messager) {
        Intrinsics.checkNotNullParameter(messager, "messager");
        return this.messagers.add(messager);
    }
}
