package com.oplus.aiunit.vision;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.heytap.sports.realtimeui.RealtimeControlPanelKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010!\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010&R\u0016\u00104\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010&R\u0018\u00106\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010,R\u0016\u00108\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010&R\u0016\u0010:\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010&R\u0016\u0010<\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010&¨\u0006="}, d2 = {"Lcom/oplus/aiunit/vision/tof;", "Lcom/coui/appcompat/button/COUIButton;", "Landroid/content/Context;", "context", "", "defStyleAttr", "<init>", "(Landroid/content/Context;I)V", "extraSpace", "", "onCreateDrawableState", "(I)[I", "", "enabled", "", "z", "(Z)V", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "", "label", "Landroid/graphics/drawable/Drawable;", "icon", "glyphSize", "x", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;I)V", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()V", "n0", "Z", "accessibilityEnabled", "o0", "Ljava/lang/String;", "labelText", "p0", "Landroid/graphics/drawable/Drawable;", "labelIcon", "q0", "I", "glyphSizePx", "r0", "labelChanged", "s0", "inlineLabelMode", "t0", "appliedIcon", "u0", "layoutListenerBound", "v0", "marqueeRestartPending", "w0", "restartingMarquee", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealtimeControlPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeControlPanel.kt\ncom/heytap/sports/realtimeui/RealtimeMarqueeCOUIButton\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,954:1\n3856#2:955\n4374#2,2:956\n*S KotlinDebug\n*F\n+ 1 RealtimeControlPanel.kt\ncom/heytap/sports/realtimeui/RealtimeMarqueeCOUIButton\n*L\n589#1:955\n589#1:956,2\n*E\n"})
/* loaded from: classes7.dex */
public final class tof extends COUIButton {

    /* renamed from: n0, reason: from kotlin metadata */
    public boolean accessibilityEnabled;

    /* renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public String labelText;

    /* renamed from: p0, reason: from kotlin metadata */
    @Nullable
    public Drawable labelIcon;

    /* renamed from: q0, reason: from kotlin metadata */
    public int glyphSizePx;

    /* renamed from: r0, reason: collision with root package name and from kotlin metadata */
    public boolean labelChanged;

    /* renamed from: s0, reason: from kotlin metadata */
    public boolean inlineLabelMode;

    /* renamed from: t0, reason: from kotlin metadata */
    @Nullable
    public Drawable appliedIcon;

    /* renamed from: u0, reason: from kotlin metadata */
    public boolean layoutListenerBound;

    /* renamed from: v0, reason: from kotlin metadata */
    public boolean marqueeRestartPending;

    /* renamed from: w0, reason: from kotlin metadata */
    public boolean restartingMarquee;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tof(@NotNull Context context, int i) {
        super(context, null, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.accessibilityEnabled = true;
        this.labelText = "";
    }

    public static final void y(tof tofVar, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        tofVar.A();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A() {
        Drawable drawable = this.labelIcon;
        if (drawable == null) {
            return;
        }
        boolean zG1 = RealtimeControlPanelKt.g1((getWidth() - getPaddingLeft()) - getPaddingRight(), this.glyphSizePx, getCompoundDrawablePadding(), getPaint().measureText(this.labelText));
        boolean z = zG1 != this.inlineLabelMode;
        boolean z2 = this.appliedIcon != drawable;
        boolean z3 = z || this.labelChanged || z2;
        this.labelChanged = false;
        this.inlineLabelMode = zG1;
        this.appliedIcon = drawable;
        if (z3) {
            if (zG1) {
                this.marqueeRestartPending = false;
                setSelected(false);
                setEllipsize(null);
                setCompoundDrawablesRelative(null, null, null, null);
                setGravity(17);
                setText(RealtimeControlPanelKt.b1(drawable, this.labelText, this.glyphSizePx, getTextSize()));
                return;
            }
            setCompoundDrawablesRelative(drawable, null, null, null);
            setEllipsize(TextUtils.TruncateAt.MARQUEE);
            setGravity(8388627);
            if (z || z2) {
                setText(this.labelText);
            } else {
                CharSequence text = getText();
                if (!Intrinsics.areEqual(text != null ? text.toString() : null, this.labelText)) {
                }
            }
            setSelected(true);
            this.marqueeRestartPending = true;
        }
    }

    @Override // android.widget.TextView, android.view.View
    @NotNull
    public int[] onCreateDrawableState(int extraSpace) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(extraSpace);
        Intrinsics.checkNotNull(iArrOnCreateDrawableState);
        if (!ArraysKt.contains(iArrOnCreateDrawableState, R.attr.state_selected)) {
            return iArrOnCreateDrawableState;
        }
        ArrayList arrayList = new ArrayList();
        for (int i : iArrOnCreateDrawableState) {
            if (i != 16842913) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(@NotNull AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        info.setSelected(false);
        info.setEnabled(this.accessibilityEnabled);
    }

    @Override // com.coui.appcompat.button.COUIButton, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (this.restartingMarquee) {
            return;
        }
        if ((changed || this.marqueeRestartPending) && getEllipsize() == TextUtils.TruncateAt.MARQUEE && isSelected()) {
            this.marqueeRestartPending = false;
            this.restartingMarquee = true;
            setSelected(false);
            setSelected(true);
            this.restartingMarquee = false;
        }
    }

    public final void x(@NotNull String label, @NotNull Drawable icon, int glyphSize) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        if (!Intrinsics.areEqual(this.labelText, label)) {
            this.labelText = label;
            this.labelChanged = true;
            this.marqueeRestartPending = true;
        }
        this.labelIcon = icon;
        this.glyphSizePx = glyphSize;
        if (!this.layoutListenerBound) {
            this.layoutListenerBound = true;
            addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.sof
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    tof.y(this.i, view, i, i2, i3, i4, i5, i6, i7, i8);
                }
            });
        }
        A();
    }

    public final void z(boolean enabled) {
        if (this.accessibilityEnabled == enabled) {
            return;
        }
        this.accessibilityEnabled = enabled;
        sendAccessibilityEvent(2048);
    }
}
