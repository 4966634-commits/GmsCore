package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.BooleanStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.BooleanUserStyleSetting;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleBooleanView;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.iin;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u0010/\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R7\u0010?\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020:09j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020:`;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010)\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleBooleanView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "editor", "", "setEditor", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "activity", "setActivity", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;)V", "", "name", "setName", "(Ljava/lang/String;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/BooleanUserStyleSetting;", "styleSetting", "setupData", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/BooleanUserStyleSetting;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/BooleanUserStyleSetting;", "mBooleanStyleSetting", "j", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "mEditor", "k", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "mActivity", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "mName", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/Lazy;", "getMTitleTv", "()Landroid/widget/TextView;", "mTitleTv", "n", "getMDescriptionTv", "mDescriptionTv", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "o", "getMSwitcher", "()Lcom/coui/appcompat/couiswitch/COUISwitch;", "mSwitcher", "", TtmlNode.TAG_P, "Z", "mEditing", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "q", "getMMap", "()Ljava/util/HashMap;", "mMap", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class StyleBooleanView extends LinearLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public BooleanUserStyleSetting mBooleanStyleSetting;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public LiveWatchFaceEditor mEditor;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public WidgetsEditActivity mActivity;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public String mName;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mTitleTv;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDescriptionTv;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy mSwitcher;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean mEditing;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy mMap;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StyleBooleanView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final TextView f(StyleBooleanView styleBooleanView) {
        return (TextView) styleBooleanView.findViewById(R$id.tv_description);
    }

    public static final HashMap g(StyleBooleanView styleBooleanView) {
        String displayName;
        HashMap map = new HashMap();
        String str = styleBooleanView.mName;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("module_item", str);
        BooleanUserStyleSetting booleanUserStyleSetting = styleBooleanView.mBooleanStyleSetting;
        if (booleanUserStyleSetting != null && (displayName = booleanUserStyleSetting.getDisplayName()) != null) {
            str2 = displayName;
        }
        map.put("module_name", str2);
        return map;
    }

    private final TextView getMDescriptionTv() {
        Object value = this.mDescriptionTv.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final HashMap<String, Object> getMMap() {
        return (HashMap) this.mMap.getValue();
    }

    private final COUISwitch getMSwitcher() {
        Object value = this.mSwitcher.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUISwitch) value;
    }

    private final TextView getMTitleTv() {
        Object value = this.mTitleTv.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public static final COUISwitch h(StyleBooleanView styleBooleanView) {
        return (COUISwitch) styleBooleanView.findViewById(R$id.switcher);
    }

    public static final TextView i(StyleBooleanView styleBooleanView) {
        return (TextView) styleBooleanView.findViewById(R$id.tv_title);
    }

    public static final void j(StyleBooleanView styleBooleanView, CompoundButton compoundButton, boolean z) {
        Object next;
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        BooleanUserStyleSetting booleanUserStyleSetting = styleBooleanView.mBooleanStyleSetting;
        if (booleanUserStyleSetting != null) {
            Iterator<T> it = booleanUserStyleSetting.getOptions().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((BooleanStyleOption) next).getValue() == z) {
                        break;
                    }
                }
            }
            BooleanStyleOption booleanStyleOption = (BooleanStyleOption) next;
            if (booleanStyleOption == null) {
                return;
            }
            try {
                LiveWatchFaceEditor liveWatchFaceEditor = styleBooleanView.mEditor;
                if (liveWatchFaceEditor != null) {
                    liveWatchFaceEditor.setStyle(booleanUserStyleSetting, booleanStyleOption);
                }
                styleBooleanView.mEditing = true;
                WidgetsEditActivity widgetsEditActivity = styleBooleanView.mActivity;
                if (widgetsEditActivity != null) {
                    widgetsEditActivity.l();
                }
                styleBooleanView.getMMap().put("switch_status", Boolean.valueOf(z));
                dxg.g("2002", styleBooleanView.getMMap());
            } catch (IllegalStateException unused) {
                iin.e(styleBooleanView.getContext().getString(R$string.watch_face_widgets_edit_error_tips));
                WidgetsEditActivity widgetsEditActivity2 = styleBooleanView.mActivity;
                if (widgetsEditActivity2 != null) {
                    widgetsEditActivity2.Qa();
                }
            }
        }
    }

    public final void setActivity(@NotNull WidgetsEditActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mActivity = activity;
    }

    public final void setEditor(@NotNull LiveWatchFaceEditor editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.mEditor = editor;
    }

    public final void setName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.mName = name;
    }

    public final void setupData(@NotNull BooleanUserStyleSetting styleSetting) {
        Intrinsics.checkNotNullParameter(styleSetting, "styleSetting");
        this.mBooleanStyleSetting = styleSetting;
        getMTitleTv().setText(styleSetting.getDisplayName());
        getMDescriptionTv().setText(styleSetting.getDescription());
        getMSwitcher().C(styleSetting.getCurrentOption().getValue(), false);
        getMSwitcher().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.drl
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                StyleBooleanView.j(this.i, compoundButton, z);
            }
        });
        if (this.mEditing) {
            this.mEditing = false;
            WidgetsEditActivity widgetsEditActivity = this.mActivity;
            if (widgetsEditActivity != null) {
                widgetsEditActivity.h();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StyleBooleanView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ StyleBooleanView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StyleBooleanView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTitleTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.erl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StyleBooleanView.i(this.i);
            }
        });
        this.mDescriptionTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.frl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StyleBooleanView.f(this.i);
            }
        });
        this.mSwitcher = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.grl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StyleBooleanView.h(this.i);
            }
        });
        this.mMap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hrl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StyleBooleanView.g(this.i);
            }
        });
        LayoutInflater.from(context).inflate(R$layout.watch_face_item_style_boolean, (ViewGroup) this, true);
    }
}
