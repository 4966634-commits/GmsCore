package com.heytap.health.base.ui;

import android.content.res.Configuration;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.ui.ViewPager2Helper;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ilo;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\"\u0010#\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\u00020\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/base/ui/ViewPager2Helper;", "", "Landroidx/viewpager2/widget/ViewPager2;", "vp2", "<init>", "(Landroidx/viewpager2/widget/ViewPager2;)V", "Landroidx/fragment/app/FragmentActivity;", "activity", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "c", "(Landroidx/fragment/app/FragmentActivity;Landroidx/lifecycle/LifecycleOwner;)V", "Landroid/content/res/Configuration;", "newConfig", "e", "(Landroid/content/res/Configuration;)V", "f", "()V", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineScope;", "mainScope", "Lcom/heytap/health/base/resposiveui/config/NearUIConfig$Status;", "b", "Lcom/heytap/health/base/resposiveui/config/NearUIConfig$Status;", "foldStat", "", "I", "orientation", "d", "smallestScreenWidthDp", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "viewPager2", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ViewPager2Helper {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mainScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public NearUIConfig.Status foldStat;

    /* renamed from: c, reason: from kotlin metadata */
    public int orientation;

    /* renamed from: d, reason: from kotlin metadata */
    public int smallestScreenWidthDp;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<ViewPager2> viewPager2;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NearUIConfig.Status.values().length];
            try {
                iArr[NearUIConfig.Status.FOLD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NearUIConfig.Status.UNFOLD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ViewPager2Helper(@NotNull ViewPager2 vp2) {
        Intrinsics.checkNotNullParameter(vp2, "vp2");
        this.mainScope = CoroutineScopeKt.MainScope();
        this.foldStat = NearUIConfig.Status.UNKNOWN;
        this.orientation = -1;
        this.smallestScreenWidthDp = -1;
        this.viewPager2 = new WeakReference<>(vp2);
    }

    public static final Unit d(ViewPager2Helper viewPager2Helper, NearUIConfig.Status status) {
        f2b.o("ViewPager2Helper", "current ui config status:" + status);
        NearUIConfig.Status status2 = viewPager2Helper.foldStat;
        if (status2 == NearUIConfig.Status.UNKNOWN) {
            Intrinsics.checkNotNull(status);
            viewPager2Helper.foldStat = status;
        } else if (status2 != status) {
            int i = status == null ? -1 : a.$EnumSwitchMapping$0[status.ordinal()];
            if (i == 1 || i == 2) {
                viewPager2Helper.f();
            } else {
                f2b.o("ViewPager2Helper", "onChanged: other");
            }
            Intrinsics.checkNotNull(status);
            viewPager2Helper.foldStat = status;
        }
        return Unit.INSTANCE;
    }

    public final void c(@NotNull FragmentActivity activity, @NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(owner, "owner");
        com.heytap.health.base.resposiveui.config.a.m(activity).p().observe(owner, new ilo(new Function1() { // from class: com.oplus.aiunit.vision.hlo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewPager2Helper.d(this.i, (NearUIConfig.Status) obj);
            }
        }));
    }

    public final void e(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (this.orientation == newConfig.orientation && this.smallestScreenWidthDp == newConfig.smallestScreenWidthDp) {
            return;
        }
        f();
        this.orientation = newConfig.orientation;
        this.smallestScreenWidthDp = newConfig.smallestScreenWidthDp;
    }

    public final void f() {
        BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new ViewPager2Helper$relayout$1(this, null), 3, null);
    }
}
