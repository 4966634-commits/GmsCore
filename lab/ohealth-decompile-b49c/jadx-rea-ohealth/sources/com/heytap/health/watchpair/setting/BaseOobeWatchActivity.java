package com.heytap.health.watchpair.setting;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.setting.BaseOobeWatchActivity;
import com.heytap.health.watchpair.view.WatchView;
import com.oplus.aiunit.vision.e68;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.nsa;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchpair/setting/BaseOobeWatchActivity;", "Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;", "<init>", "()V", "", "ub", "Lcom/heytap/health/watchpair/view/WatchView;", "yb", "()Lcom/heytap/health/watchpair/view/WatchView;", "", "Cb", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "Ta", "(Landroid/os/Bundle;)V", "watchView", "Bb", "(Lcom/heytap/health/watchpair/view/WatchView;)V", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseOobeWatchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseOobeWatchActivity.kt\ncom/heytap/health/watchpair/setting/BaseOobeWatchActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1#2:97\n1869#3,2:98\n*S KotlinDebug\n*F\n+ 1 BaseOobeWatchActivity.kt\ncom/heytap/health/watchpair/setting/BaseOobeWatchActivity\n*L\n48#1:98,2\n*E\n"})
/* loaded from: classes2.dex */
public abstract class BaseOobeWatchActivity extends BaseOobeCompatActivity {

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watchpair/setting/BaseOobeWatchActivity$a;", "", "<init>", "()V", "Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;", "activity", "Lcom/oplus/aiunit/vision/nsa;", "b", "(Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;)Lcom/oplus/aiunit/vision/nsa;", "Lcom/heytap/health/watchpair/view/WatchView;", "watchView", "Lkotlin/Function1;", "", "block", "d", "(Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;Lcom/heytap/health/watchpair/view/WatchView;Lkotlin/jvm/functions/Function1;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchpair.setting.BaseOobeWatchActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit c(BaseOobeCompatActivity baseOobeCompatActivity, ConstraintLayout.LayoutParams it) {
            Intrinsics.checkNotNullParameter(it, "it");
            baseOobeCompatActivity.Ma().setWatchCenterLayoutParams(it);
            return Unit.INSTANCE;
        }

        @NotNull
        public final nsa b(@NotNull final BaseOobeCompatActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return new nsa(R$layout.include_watchview, new Function1() { // from class: com.oplus.aiunit.vision.pc1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseOobeWatchActivity.Companion.c(activity, (ConstraintLayout.LayoutParams) obj);
                }
            });
        }

        public final void d(@NotNull BaseOobeCompatActivity activity, @NotNull WatchView watchView, @Nullable Function1<? super WatchView, Unit> block) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(watchView, "watchView");
            watchView.E(activity.k, activity.l);
            if (block != null) {
                block.invoke(watchView);
            }
        }

        public Companion() {
        }
    }

    public static final Unit Ab(BaseOobeWatchActivity baseOobeWatchActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseOobeWatchActivity.Ma().setWatchCenterLayoutParams(it);
        return Unit.INSTANCE;
    }

    private final void ub() throws Resources.NotFoundException {
        WatchView watchViewYb = yb();
        if (watchViewYb != null) {
            INSTANCE.d(this, watchViewYb, new Function1() { // from class: com.oplus.aiunit.vision.mc1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseOobeWatchActivity.vb(this.i, (WatchView) obj);
                }
            });
        } else {
            Ma().getContentFragmentContainer().post(new Runnable() { // from class: com.oplus.aiunit.vision.nc1
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    BaseOobeWatchActivity.wb(this.i);
                }
            });
        }
    }

    public static final Unit vb(BaseOobeWatchActivity baseOobeWatchActivity, WatchView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseOobeWatchActivity.Bb(it);
        return Unit.INSTANCE;
    }

    public static final void wb(final BaseOobeWatchActivity baseOobeWatchActivity) throws Resources.NotFoundException {
        WatchView watchViewYb = baseOobeWatchActivity.yb();
        if (watchViewYb == null) {
            return;
        }
        INSTANCE.d(baseOobeWatchActivity, watchViewYb, new Function1() { // from class: com.oplus.aiunit.vision.oc1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseOobeWatchActivity.xb(this.i, (WatchView) obj);
            }
        });
    }

    public static final Unit xb(BaseOobeWatchActivity baseOobeWatchActivity, WatchView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseOobeWatchActivity.Bb(it);
        return Unit.INSTANCE;
    }

    private final WatchView yb() {
        WatchView watchView;
        WatchView watchView2 = (WatchView) findViewById(R$id.watchview);
        if (watchView2 != null) {
            return watchView2;
        }
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            View view = ((Fragment) it.next()).getView();
            if (view != null && (watchView = (WatchView) view.findViewById(R$id.watchview)) != null) {
                return watchView;
            }
        }
        return (WatchView) Ma().getContentFragmentContainer().findViewById(R$id.watchview);
    }

    public static final Fragment zb() {
        return OobeContentFragment.INSTANCE.a(R$layout.include_watchview);
    }

    public abstract void Bb(@NotNull WatchView watchView);

    public boolean Cb() {
        return false;
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return !Cb() ? INSTANCE.b(this) : new e68(new Function0() { // from class: com.oplus.aiunit.vision.kc1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseOobeWatchActivity.zb();
            }
        }, "oobe_watch_content", new Function1() { // from class: com.oplus.aiunit.vision.lc1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseOobeWatchActivity.Ab(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) {
        ub();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }
}
