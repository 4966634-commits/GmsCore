package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/hrh;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroidx/viewpager2/widget/ViewPager2;", "viewPage", "", "c", "(Landroid/content/Intent;Landroidx/viewpager2/widget/ViewPager2;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Intent;)Ljava/lang/Long;", "Landroid/os/Bundle;", "argument", "b", "(Landroid/os/Bundle;)Ljava/lang/Long;", "operations_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class hrh {

    @NotNull
    public static final hrh a = new hrh();

    @Nullable
    public final Long a(@Nullable Intent intent) {
        if ((intent != null ? intent.getStringExtra("date") : null) != null) {
            return Long.valueOf(i55.d(intent.getStringExtra("date")));
        }
        return null;
    }

    @Nullable
    public final Long b(@Nullable Bundle argument) {
        if ((argument != null ? argument.getString("date") : null) != null) {
            return Long.valueOf(i55.d(argument.getString("date")));
        }
        return null;
    }

    public final void c(@NotNull Intent intent, @Nullable ViewPager2 viewPage) {
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            if (intent.hasExtra("tab")) {
                String stringExtra = intent.getStringExtra("tab");
                int i = stringExtra != null ? Integer.parseInt(stringExtra) : 0;
                if (i >= ((viewPage == null || (adapter = viewPage.getAdapter()) == null) ? 0 : adapter.getItemCount()) || viewPage == null) {
                    return;
                }
                viewPage.setCurrentItem(i, false);
            }
        } catch (Exception e) {
            f2b.h("SchemePageExtra", "exception: " + e.getMessage(), e);
        }
    }
}
