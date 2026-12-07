package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.frg;
import com.oplus.aiunit.vision.lw7;
import com.oplus.aiunit.vision.w07;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00000\u0004:\u0001XB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001eH$¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010#\u001a\u00028\u0000H&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0011H\u0017¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0011H\u0017¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u0011H\u0017¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\u0011H\u0017¢\u0006\u0004\b*\u0010'J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0011¢\u0006\u0004\b.\u0010'J\r\u0010/\u001a\u00020\u0011¢\u0006\u0004\b/\u0010'J\u0015\u00100\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b0\u0010!J\u000f\u00102\u001a\u000201H\u0004¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0004¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u001aH\u0004¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u001aH\u0004¢\u0006\u0004\b:\u0010;J3\u0010?\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u001a2\u001a\u0010>\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\n0=H\u0004¢\u0006\u0004\b?\u0010@J3\u0010A\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u001a2\u001a\u0010>\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\n0=H\u0004¢\u0006\u0004\bA\u0010@R\u001a\u0010\u0007\u001a\u00028\u00018\u0004X\u0084\u0004¢\u0006\f\n\u0004\b&\u0010B\u001a\u0004\bC\u0010DR$\u0010K\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010LR\u0016\u0010O\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010NR$\u0010#\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bN\u0010%R\"\u0010\u001f\u001a\u00020\u001e8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b5\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010!¨\u0006Y"}, d2 = {"Lcom/oplus/aiunit/vision/ow7;", "D", "Lcom/oplus/aiunit/vision/lw7;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "", "tag", "controller", "<init>", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/lw7;)V", "", "L", "()Z", "H", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/w07;", "type", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/w07;)V", "K", "(Lcom/oplus/aiunit/vision/w07;)Z", "Lcom/oplus/aiunit/vision/frg;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/oplus/aiunit/vision/w07;)Lcom/oplus/aiunit/vision/frg;", "toString", "", UserInfo.SEX_OTHER, "()I", "r", "Landroid/view/View;", "itemView", "U", "(Landroid/view/View;)V", "J", "data", "I", "(Ljava/lang/Object;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "j", "X", ExifInterface.LONGITUDE_WEST, "Landroid/graphics/Rect;", "P", "()Landroid/graphics/Rect;", "k", "Q", "R", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "Landroidx/fragment/app/FragmentActivity;", "n", "()Landroidx/fragment/app/FragmentActivity;", "position", "Y", "(I)V", "C", "(I)I", "dataType", "Lkotlin/Function1;", "filter", "M", "(ILkotlin/jvm/functions/Function1;)Z", "N", "Lcom/oplus/aiunit/vision/lw7;", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/lw7;", "Lcom/oplus/aiunit/vision/ow7$a;", "Lcom/oplus/aiunit/vision/ow7$a;", "B", "()Lcom/oplus/aiunit/vision/ow7$a;", "b0", "(Lcom/oplus/aiunit/vision/ow7$a;)V", "metadata", "Ljava/lang/String;", "mTag", "Z", "activate", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/Object;", "q", "()Ljava/lang/Object;", "Landroid/view/View;", "u", "()Landroid/view/View;", "a0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class ow7<D, A extends lw7> implements Comparable<ow7<?, ?>> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final A controller;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public FlexItemMetadata metadata;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String mTag;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean activate;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public D data;

    /* renamed from: n, reason: from kotlin metadata */
    public View itemView;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/ow7$a;", "", "", "group", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ow7$a, reason: from toString */
    public static final /* data */ class FlexItemMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String group;

        public FlexItemMetadata(@NotNull String group) {
            Intrinsics.checkNotNullParameter(group, "group");
            this.group = group;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getGroup() {
            return this.group;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlexItemMetadata) && Intrinsics.areEqual(this.group, ((FlexItemMetadata) other).group);
        }

        public int hashCode() {
            return this.group.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexItemMetadata(group=" + this.group + ")";
        }
    }

    public ow7(@NotNull String tag, @NotNull A controller) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.controller = controller;
        this.mTag = "tab_" + tag;
    }

    public static final void S(ow7 ow7Var) {
        ow7Var.k();
    }

    public static final void T(ow7 ow7Var) {
        ow7Var.k();
    }

    public static /* synthetic */ void m(ow7 ow7Var, w07 w07Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchEvent");
        }
        if ((i & 1) != 0) {
            w07Var = w07.b.a;
        }
        ow7Var.l(w07Var);
    }

    @Nullable
    /* renamed from: B, reason: from getter */
    public final FlexItemMetadata getMetadata() {
        return this.metadata;
    }

    public final int C(int type) {
        return this.controller.s(type);
    }

    @NotNull
    /* renamed from: H, reason: from getter */
    public final String getMTag() {
        return this.mTag;
    }

    public abstract void I(D data);

    public abstract void J(@NotNull View itemView);

    public boolean K(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return false;
    }

    /* renamed from: L, reason: from getter */
    public final boolean getActivate() {
        return this.activate;
    }

    public final boolean M(int dataType, @NotNull Function1<? super ow7<?, ?>, Boolean> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return this.controller.i(dataType, filter);
    }

    public final boolean N(int dataType, @NotNull Function1<? super ow7<?, ?>, Boolean> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return this.controller.u(dataType, filter);
    }

    public abstract int O();

    @NotNull
    public Rect P() {
        return new Rect();
    }

    public final void Q() {
        boolean z = this instanceof trg;
        f2b.c(getMTag(), "notifyView enforceRefresh:" + z + " controller:" + this.controller);
        if (z) {
            if (C(r()) == -1) {
                i();
            }
            this.controller.f(this, false);
        } else {
            if (this.controller.m(r())) {
                return;
            }
            i();
            this.controller.f(this, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(@NotNull View itemView) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objValueOf = this.data;
            if (objValueOf != null) {
                if (this.itemView == null) {
                    f2b.c(getMTag(), "re onCreateView type " + r() + " itemView:" + itemView);
                    U(itemView);
                }
                f2b.c(getMTag(), "onBindView type " + r());
                if (this instanceof rb1) {
                    ((rb1) this).x0(itemView, ((rb1) this).H0(), ((rb1) this).G0());
                }
                I(objValueOf);
            } else {
                f2b.g(getMTag(), "onBindView type " + r() + " data is null");
                objValueOf = Boolean.valueOf(itemView.post(new Runnable() { // from class: com.oplus.aiunit.vision.mw7
                    @Override // java.lang.Runnable
                    public final void run() {
                        ow7.S(this.i);
                    }
                }));
            }
            objM4889constructorimpl = Result.m4889constructorimpl(objValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g(getMTag(), "onBindView type " + r() + " fail " + thM4892exceptionOrNullimpl.getMessage());
            itemView.post(new Runnable() { // from class: com.oplus.aiunit.vision.nw7
                @Override // java.lang.Runnable
                public final void run() {
                    ow7.T(this.i);
                }
            });
        }
    }

    public final void U(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        f2b.c(getMTag(), "onCreateView");
        a0(itemView);
        J(itemView);
    }

    @NotNull
    public frg V(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return frg.b.a;
    }

    @CallSuper
    public void W() {
        f2b.c(getMTag(), "flex onPause");
    }

    @CallSuper
    public void X() {
        f2b.c(getMTag(), "flex onResume");
    }

    public final void Y(int position) {
        this.controller.o(position);
    }

    public final void Z(@Nullable D d) {
        this.data = d;
    }

    public final void a0(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.itemView = view;
    }

    public final void b0(@Nullable FlexItemMetadata flexItemMetadata) {
        this.metadata = flexItemMetadata;
    }

    @CallSuper
    public void i() {
        this.activate = true;
        f2b.c(getMTag(), "flex activate");
    }

    @CallSuper
    public void j() {
        this.activate = false;
        f2b.c(getMTag(), "flex deactivate");
    }

    public final void k() {
        f2b.c(getMTag(), "deactivateItem");
        this.controller.f(this, true);
        if (this.activate) {
            j();
        }
    }

    public final void l(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (K(type)) {
            k();
            return;
        }
        frg frgVarV = V(type);
        if (Intrinsics.areEqual(frgVarV, frg.a.a)) {
            f2b.c(getMTag(), "NothingOrDealy");
        } else if (Intrinsics.areEqual(frgVarV, frg.b.a)) {
            Q();
        } else {
            if (!Intrinsics.areEqual(frgVarV, frg.c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            k();
        }
    }

    @NotNull
    public final FragmentActivity n() {
        return this.controller.getActivity();
    }

    @NotNull
    public final Context o() {
        return this.controller.getContext();
    }

    @NotNull
    public final A p() {
        return this.controller;
    }

    @Nullable
    public final D q() {
        return this.data;
    }

    public abstract int r();

    @NotNull
    public String toString() {
        String mTag = getMTag();
        int iR = r();
        FlexItemMetadata flexItemMetadata = this.metadata;
        return "{" + mTag + " type:" + iR + " group:" + (flexItemMetadata != null ? flexItemMetadata.getGroup() : null) + " dataNull:" + (this.data == null) + "}";
    }

    @NotNull
    public final View u() {
        View view = this.itemView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemView");
        return null;
    }
}
