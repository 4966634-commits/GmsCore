package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00102\u0006\u0010\u0012\u001a\u00020\rH&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000bH&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u000b2\u001a\u0010\u001d\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0010\u0012\u0004\u0012\u00020\r0\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010 \u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u000b2\u001a\u0010\u001d\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0010\u0012\u0004\u0012\u00020\r0\u001cH&¢\u0006\u0004\b \u0010\u001fJ%\u0010$\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H&¢\u0006\u0004\b$\u0010%¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/lw7;", "", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroidx/recyclerview/widget/RecyclerView;", "j", "()Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "", "type", "", CmcdData.OBJECT_TYPE_MANIFEST, "(I)Z", "Lcom/oplus/aiunit/vision/ow7;", "itemView", "remove", "", "f", "(Lcom/oplus/aiunit/vision/ow7;Z)V", "position", "o", "(I)V", CmcdData.STREAMING_FORMAT_SS, "(I)I", "dataType", "Lkotlin/Function1;", "filter", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ILkotlin/jvm/functions/Function1;)Z", "u", "R", "Ljava/lang/Class;", "clazz", "k", "(Ljava/lang/Class;)Ljava/lang/Object;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface lw7 {
    void f(@NotNull ow7<?, ?> itemView, boolean remove);

    @NotNull
    FragmentActivity getActivity();

    @NotNull
    Context getContext();

    boolean i(int dataType, @NotNull Function1<? super ow7<?, ?>, Boolean> filter);

    @NotNull
    RecyclerView j();

    @Nullable
    <R> R k(@NotNull Class<R> clazz);

    boolean m(int type);

    void o(int position);

    int s(int type);

    boolean u(int dataType, @NotNull Function1<? super ow7<?, ?>, Boolean> filter);
}
