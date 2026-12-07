package com.heytap.sporthealth.blib.weiget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager.widget.ViewPager;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.sporthealth.blib.weiget.PhoneViewPager;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.xt7;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0012\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/PhoneViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "getMaxwidth", "()I", "maxwidth", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneLinearlayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneLinearlayout.kt\ncom/heytap/sporthealth/blib/weiget/PhoneViewPager\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,60:1\n200#2:61\n*S KotlinDebug\n*F\n+ 1 PhoneLinearlayout.kt\ncom/heytap/sporthealth/blib/weiget/PhoneViewPager\n*L\n47#1:61\n*E\n"})
/* loaded from: classes10.dex */
public final class PhoneViewPager extends ViewPager {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy maxwidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PhoneViewPager(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit c(PhoneViewPager phoneViewPager, NearUIConfig.Status status) {
        phoneViewPager.requestLayout();
        return Unit.INSTANCE;
    }

    public static final int d() {
        return oth.e(xt7.i()) / 2;
    }

    public final int getMaxwidth() {
        return ((Number) this.maxwidth.getValue()).intValue();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) throws Resources.NotFoundException {
        if (NearUIConfig.Status.FOLD == a.m(getContext()).p().getValue()) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMaxwidth(), 1073741824), heightMeasureSpec);
        }
    }

    public /* synthetic */ PhoneViewPager(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhoneViewPager(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.maxwidth = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qie
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PhoneViewPager.d());
            }
        });
        LiveData<NearUIConfig.Status> liveDataP = a.m(context).p();
        LifecycleOwner lifecycleOwner = (LifecycleOwner) (context instanceof LifecycleOwner ? context : null);
        Intrinsics.checkNotNull(lifecycleOwner);
        liveDataP.observe(lifecycleOwner, new PhoneViewPager$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.oplus.aiunit.vision.rie
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneViewPager.c(this.i, (NearUIConfig.Status) obj);
            }
        }));
    }
}
