package com.oplus.aiunit.vision;

import android.view.MenuItem;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/view/View;", "Landroid/view/View$OnClickListener;", "listener", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;Landroid/view/View$OnClickListener;)V", "Landroid/view/MenuItem;", "Landroid/view/MenuItem$OnMenuItemClickListener;", "b", "(Landroid/view/MenuItem;Landroid/view/MenuItem$OnMenuItemClickListener;)V", "lib_base_overseasRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class blo {

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"com/oplus/aiunit/vision/blo$a", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "", "onClick", "(Landroid/view/View;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "getMinTime", "()J", "minTime", "j", "getLastTime", "setLastTime", "(J)V", "lastTime", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements View.OnClickListener {

        /* renamed from: i, reason: from kotlin metadata */
        public final long minTime = 1000;

        /* renamed from: j, reason: from kotlin metadata */
        public long lastTime;
        public final /* synthetic */ View.OnClickListener k;

        public a(View.OnClickListener onClickListener) {
            this.k = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastTime > this.minTime) {
                this.lastTime = jCurrentTimeMillis;
                this.k.onClick(v);
            } else {
                f2b.v("ViewExt", "频繁点击 view:" + v);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"com/oplus/aiunit/vision/blo$b", "Landroid/view/MenuItem$OnMenuItemClickListener;", "Landroid/view/MenuItem;", "item", "", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "getMinTime", "()J", "minTime", "j", "getLastTime", "setLastTime", "(J)V", "lastTime", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements MenuItem.OnMenuItemClickListener {

        /* renamed from: i, reason: from kotlin metadata */
        public final long minTime = 1000;

        /* renamed from: j, reason: from kotlin metadata */
        public long lastTime;
        public final /* synthetic */ MenuItem.OnMenuItemClickListener k;

        public b(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.k = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastTime > this.minTime) {
                this.lastTime = jCurrentTimeMillis;
                return this.k.onMenuItemClick(item);
            }
            f2b.v("ViewExt", "频繁点击 item:" + item);
            return false;
        }
    }

    public static final void a(@NotNull View view, @NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        view.setOnClickListener(new a(listener));
    }

    public static final void b(@NotNull MenuItem menuItem, @NotNull MenuItem.OnMenuItemClickListener listener) {
        Intrinsics.checkNotNullParameter(menuItem, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        menuItem.setOnMenuItemClickListener(new b(listener));
    }
}
